package com.tencent.thumbplayer.core.drm;

import android.media.DeniedByServerException;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import android.media.NotProvisionedException;
import android.media.UnsupportedSchemeException;
import android.os.SystemClock;
import com.tencent.thumbplayer.core.common.TPNativeLog;
import com.tencent.thumbplayer.core.drm.ITPMediaDrm;
import com.tencent.thumbplayer.core.utils.TPThreadPool;
import java.util.UUID;

/* loaded from: classes15.dex */
public class TPMediaDrmProxy {
    private static final long CREATE_MEDIA_DRM_SLICE_WAIT_TIME_MS = 100;
    private static final long CREATE_MEDIA_DRM_TIMEOUT_MS = 5000;
    private static final int ERR_API_LOW_LEVEL = 2;
    private static final int ERR_CREATE_MEDIA_DRM_FAILED = 5;
    private static final int ERR_ILLEGAL_ARGUMENT = 1;
    private static final int ERR_INTERRUPT = 3;
    private static final int ERR_NONE = 0;
    private static final int ERR_UNSUPPORTED_SCHEME = 4;
    private static final String TAG = "[PlayerCore][TPMediaDrmProxy]";
    private ITPMediaDrm mMediaDrm;
    private long mNativeContext;
    private UUID mUUID;

    public static final class DrmSessionId {
        byte[] mSessionId;
        int mStatus;

        public DrmSessionId(int i16, byte[] bArr) {
            this.mStatus = i16;
            this.mSessionId = bArr;
        }
    }

    public static final class KeyRequest {
        byte[] mData;
        int mRequestType;
        int mStatus;

        public KeyRequest(int i16, byte[] bArr, int i17) {
            this.mRequestType = i16;
            this.mData = bArr;
            this.mStatus = i17;
        }
    }

    public static final class MediaDrmProxyCreateResult {
        int mErrorCode;
        TPMediaDrmProxy mMediaDrmProxy;

        public MediaDrmProxyCreateResult(TPMediaDrmProxy tPMediaDrmProxy, int i16) {
            this.mMediaDrmProxy = tPMediaDrmProxy;
            this.mErrorCode = i16;
        }
    }

    public static final class ProvisionRequest {
        byte[] mData;
        String mDefaultUrl;

        public ProvisionRequest(String str, byte[] bArr) {
            this.mDefaultUrl = str;
            this.mData = bArr;
        }
    }

    private static void checkInterrupt(ITPDrmInterruptCallback iTPDrmInterruptCallback) throws InterruptedException {
        if (iTPDrmInterruptCallback != null && iTPDrmInterruptCallback.isInterrupted()) {
            throw new InterruptedException();
        }
    }

    private static MediaDrmProxyCreateResult createMediaDrmProxyByUUID(String str, boolean z16, TPDrmInterruptCallbackProxy tPDrmInterruptCallbackProxy) {
        if (str == null) {
            TPNativeLog.printLog(4, "illegal argument.");
            return new MediaDrmProxyCreateResult(null, 1);
        }
        try {
            try {
                TPMediaDrmProxy tPMediaDrmProxyCreateMediaDrmProxyWithAsyncTimeout = createMediaDrmProxyWithAsyncTimeout(UUID.fromString(str), z16, tPDrmInterruptCallbackProxy);
                return new MediaDrmProxyCreateResult(tPMediaDrmProxyCreateMediaDrmProxyWithAsyncTimeout, tPMediaDrmProxyCreateMediaDrmProxyWithAsyncTimeout != null ? 0 : 5);
            } catch (UnsupportedSchemeException e16) {
                TPNativeLog.printLog(4, e16.getMessage());
                return new MediaDrmProxyCreateResult(null, 4);
            } catch (InterruptedException e17) {
                TPNativeLog.printLog(4, e17.getMessage());
                return new MediaDrmProxyCreateResult(null, 3);
            }
        } catch (IllegalArgumentException e18) {
            TPNativeLog.printLog(4, e18.getMessage());
            return new MediaDrmProxyCreateResult(null, 1);
        }
    }

    private static TPMediaDrmProxy createMediaDrmProxyWithAsyncTimeout(final UUID uuid, final boolean z16, ITPDrmInterruptCallback iTPDrmInterruptCallback) throws UnsupportedSchemeException {
        TPMediaDrmProxy tPMediaDrmProxy;
        final Object obj = new Object();
        final TPMediaDrmProxy[] tPMediaDrmProxyArr = {null};
        final UnsupportedSchemeException[] unsupportedSchemeExceptionArr = {null};
        final boolean[] zArr = {false};
        TPNativeLog.printLog(2, "async create mediaDrm proxy start.");
        TPThreadPool.getInstance().obtainThreadExecutor().execute(new Runnable() { // from class: com.tencent.thumbplayer.core.drm.TPMediaDrmProxy.2
            @Override // java.lang.Runnable
            public void run() {
                boolean z17;
                TPMediaDrmProxy tPMediaDrmProxy2;
                TPNativeLog.printLog(2, "create system mediaDrm proxy start.");
                try {
                    tPMediaDrmProxyArr[0] = new TPMediaDrmProxy(uuid, z16);
                } catch (UnsupportedSchemeException e16) {
                    unsupportedSchemeExceptionArr[0] = e16;
                }
                TPNativeLog.printLog(2, "create system mediaDrm proxy end.");
                synchronized (obj) {
                    z17 = zArr[0];
                    obj.notify();
                }
                if (!z17 || (tPMediaDrmProxy2 = tPMediaDrmProxyArr[0]) == null) {
                    return;
                }
                tPMediaDrmProxy2.release();
            }
        });
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        while (tPMediaDrmProxyArr[0] == null) {
            synchronized (obj) {
                try {
                    checkInterrupt(iTPDrmInterruptCallback);
                } catch (InterruptedException e16) {
                    zArr[0] = true;
                    throw e16;
                }
            }
            long jElapsedRealtime2 = CREATE_MEDIA_DRM_TIMEOUT_MS - (SystemClock.elapsedRealtime() - jElapsedRealtime);
            if (jElapsedRealtime2 <= 0) {
                break;
            }
            synchronized (obj) {
                try {
                    try {
                        obj.wait(Math.min(jElapsedRealtime2, 100L));
                    } catch (InterruptedException e17) {
                        zArr[0] = true;
                        throw e17;
                    }
                } finally {
                }
            }
        }
        UnsupportedSchemeException unsupportedSchemeException = unsupportedSchemeExceptionArr[0];
        if (unsupportedSchemeException != null) {
            throw unsupportedSchemeException;
        }
        synchronized (obj) {
            TPMediaDrmProxy tPMediaDrmProxy2 = tPMediaDrmProxyArr[0];
            if (tPMediaDrmProxy2 == null) {
                zArr[0] = true;
                tPMediaDrmProxy = null;
            } else {
                tPMediaDrmProxy = tPMediaDrmProxy2;
            }
        }
        TPNativeLog.printLog(2, "async create mediaDrm proxy end.");
        return tPMediaDrmProxy;
    }

    public static boolean isCryptoSchemeSupported(String str) {
        if (str == null) {
            TPNativeLog.printLog(2, "isCryptoSchemeSupported, illegal argument.");
            return false;
        }
        try {
            boolean zIsCryptoSchemeSupported = MediaDrm.isCryptoSchemeSupported(UUID.fromString(str));
            TPNativeLog.printLog(2, "isCryptoSchemeSupported, supported:" + zIsCryptoSchemeSupported);
            return zIsCryptoSchemeSupported;
        } catch (IllegalArgumentException e16) {
            TPNativeLog.printLog(4, e16.getMessage());
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public native void native_mediaDrmOnEvent(byte[] bArr, int i16, int i17, byte[] bArr2);

    public static void setMediaDrmReuseEnable(boolean z16) {
        TPMediaDrmPool.getInstance().setMediaDrmReuseEnable(z16);
        TPNativeLog.printLog(2, TAG, "setMediaDrmReuseEnable, reuse:".concat(z16 ? "true" : "false"));
    }

    public void closeSession(byte[] bArr) {
        if (bArr == null) {
            return;
        }
        this.mMediaDrm.closeSession(bArr);
    }

    public KeyRequest getKeyRequest(byte[] bArr, byte[] bArr2, String str, int i16) {
        try {
            MediaDrm.KeyRequest keyRequest = this.mMediaDrm.getKeyRequest(bArr, bArr2, str, i16, null);
            return new KeyRequest(keyRequest.getRequestType(), keyRequest.getData(), 0);
        } catch (NotProvisionedException | TPMediaDrmFatalException unused) {
            return new KeyRequest(-1, null, -1);
        }
    }

    public MediaCrypto getMediaCrypto(byte[] bArr) {
        try {
            return new MediaCrypto(this.mUUID, bArr);
        } catch (MediaCryptoException unused) {
            return null;
        }
    }

    public String getPropertyString(String str) {
        return this.mMediaDrm.getPropertyString(str);
    }

    public ProvisionRequest getProvisionRequest() {
        try {
            MediaDrm.ProvisionRequest provisionRequest = this.mMediaDrm.getProvisionRequest();
            return new ProvisionRequest(provisionRequest.getDefaultUrl(), provisionRequest.getData());
        } catch (TPMediaDrmFatalException unused) {
            return new ProvisionRequest("", new byte[0]);
        }
    }

    public DrmSessionId openSession() {
        int i16;
        byte[] bArrOpenSession = null;
        try {
            bArrOpenSession = this.mMediaDrm.openSession();
            i16 = 0;
        } catch (NotProvisionedException unused) {
            i16 = -1;
        } catch (Exception unused2) {
            i16 = -2;
        }
        return new DrmSessionId(i16, bArrOpenSession);
    }

    public int provideKeyResponse(byte[] bArr, byte[] bArr2) {
        try {
            this.mMediaDrm.provideKeyResponse(bArr, bArr2);
            return 0;
        } catch (DeniedByServerException | TPMediaDrmFatalException unused) {
            return -2;
        } catch (NotProvisionedException unused2) {
            return -1;
        }
    }

    public int provideProvisionResponse(byte[] bArr) {
        try {
            this.mMediaDrm.provideProvisionResponse(bArr);
            return 0;
        } catch (DeniedByServerException unused) {
            return -1;
        }
    }

    public void release() {
        this.mMediaDrm.close();
    }

    public void setPropertyString(String str, String str2) {
        this.mMediaDrm.setPropertyString(str, str2);
    }

    private TPMediaDrmProxy(UUID uuid, boolean z16) {
        ITPMediaDrm iTPMediaDrmCreateTPMediaDrm = z16 ? TPMediaDrmPool.getInstance().createTPMediaDrm(uuid) : TPMediaDrmPool.getInstance().createTPDirectMediaDrm(uuid);
        new ITPMediaDrm.OnEventListener() { // from class: com.tencent.thumbplayer.core.drm.TPMediaDrmProxy.1
            @Override // com.tencent.thumbplayer.core.drm.ITPMediaDrm.OnEventListener
            public void onEvent(ITPMediaDrm iTPMediaDrm, byte[] bArr, int i16, int i17, byte[] bArr2) {
                if (iTPMediaDrm == TPMediaDrmProxy.this.mMediaDrm) {
                    TPMediaDrmProxy.this.native_mediaDrmOnEvent(bArr, i16, i17, bArr2);
                }
            }
        };
        this.mMediaDrm = iTPMediaDrmCreateTPMediaDrm;
        this.mUUID = uuid;
    }
}
