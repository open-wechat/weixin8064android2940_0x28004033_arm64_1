package com.tencent.thumbplayer.core.decoder;

import android.os.Build;
import android.util.SparseArray;
import android.view.Surface;
import com.tencent.thumbplayer.core.common.TPNativeLog;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes13.dex */
public class TPMediaCodecManager {
    private static final String TAG = "TPMediaCodecManager";
    private static SparseArray<ITPMediaCodecDecoder> mCodecList = new SparseArray<>();
    private static AtomicInteger codecNum = new AtomicInteger(0);

    private static native void _onMediaCodecException(int i16, String str);

    private static native void _onMediaCodecReady(int i16, String str);

    private static native void _onMediaCodecReportEvent(int i16, int i17);

    private static native void _onMediaDrmInfo(int i16, Object obj);

    private static void addCodecToList(int i16, ITPMediaCodecDecoder iTPMediaCodecDecoder) {
        synchronized (TPMediaCodecManager.class) {
            mCodecList.put(i16, iTPMediaCodecDecoder);
        }
    }

    public static int createMediaCodec(boolean z16) {
        if (codecNum.get() >= Integer.MAX_VALUE) {
            codecNum.set(0);
        }
        int andIncrement = codecNum.getAndIncrement();
        addCodecToList(andIncrement, z16 ? new TPMediaCodecAudioDecoder(andIncrement) : new TPMediaCodecVideoDecoder(andIncrement));
        return andIncrement;
    }

    public static int flushMediaCodec(int i16) {
        ITPMediaCodecDecoder codecById = getCodecById(i16);
        if (codecById != null) {
            return codecById.flush();
        }
        TPNativeLog.printLog(3, TAG, "flushMediaCodec failed!");
        return 3;
    }

    private static ITPMediaCodecDecoder getCodecById(int i16) {
        ITPMediaCodecDecoder iTPMediaCodecDecoder;
        synchronized (TPMediaCodecManager.class) {
            iTPMediaCodecDecoder = mCodecList.get(i16);
        }
        if (iTPMediaCodecDecoder != null) {
            return iTPMediaCodecDecoder;
        }
        TPNativeLog.printLog(3, TAG, "No such codec by id:" + i16);
        return null;
    }

    public static int getSDKVersion() {
        return Build.VERSION.SDK_INT;
    }

    public static boolean initAudioMediaCodec(int i16, String str, int i17, int i18, int i19, int i26) {
        ITPMediaCodecDecoder codecById = getCodecById(i16);
        if (codecById == null) {
            TPNativeLog.printLog(3, TAG, "initAudioMediaCodec failed!");
            return false;
        }
        if (codecById.initDecoder(str, i17, i18, i19, i26)) {
            return codecById.startDecoder();
        }
        return false;
    }

    public static boolean initVideoMediaCodec(int i16, String str, int i17, int i18, int i19, Surface surface, int i26, int i27, int i28) {
        ITPMediaCodecDecoder codecById = getCodecById(i16);
        if (codecById == null) {
            TPNativeLog.printLog(3, TAG, "initVideoMediaCodec failed!");
            return false;
        }
        if (codecById.initDecoder(str, i17, i18, i19, surface, i26, i27, i28)) {
            return codecById.startDecoder();
        }
        return false;
    }

    public static void onMediaCodecException(int i16, String str) {
        _onMediaCodecException(i16, str);
    }

    public static void onMediaCodecReady(int i16, String str) {
        _onMediaCodecReady(i16, str);
    }

    public static void onMediaCodecReportEvent(int i16, int i17) {
        _onMediaCodecReportEvent(i16, i17);
    }

    public static void onMediaDrmInfo(int i16, Object obj) {
        _onMediaDrmInfo(i16, obj);
    }

    public static TPFrameInfo receiveOneFrame(int i16) {
        ITPMediaCodecDecoder codecById = getCodecById(i16);
        if (codecById != null) {
            return codecById.dequeueOutputBuffer();
        }
        TPNativeLog.printLog(3, TAG, "receiveOneFrame failed!");
        return null;
    }

    public static int releaseMediaCodec(int i16) {
        ITPMediaCodecDecoder codecById = getCodecById(i16);
        if (codecById == null) {
            TPNativeLog.printLog(3, TAG, "releaseMediaCodec failed!");
            return 3;
        }
        removeCodecFromList(i16);
        return codecById.release();
    }

    public static int releaseVideoFrame(int i16, int i17, boolean z16, long j16) {
        ITPMediaCodecDecoder codecById = getCodecById(i16);
        if (codecById != null) {
            return codecById.releaseOutputBuffer(i17, z16, j16);
        }
        TPNativeLog.printLog(3, TAG, "releaseVideoFrame failed!");
        return 3;
    }

    private static void removeCodecFromList(int i16) {
        synchronized (TPMediaCodecManager.class) {
            mCodecList.remove(i16);
        }
    }

    public static int sendOnePacket(int i16, byte[] bArr, boolean z16, long j16, boolean z17) {
        ITPMediaCodecDecoder codecById = getCodecById(i16);
        if (codecById != null) {
            return codecById.decode(bArr, z16, j16, z17);
        }
        TPNativeLog.printLog(3, TAG, "sendOnePacket failed!");
        return 3;
    }

    public static void setCryptoInfo(int i16, int i17, int[] iArr, int[] iArr2, byte[] bArr, byte[] bArr2, int i18, int i19, int i26) {
        ITPMediaCodecDecoder codecById = getCodecById(i16);
        if (codecById == null) {
            TPNativeLog.printLog(3, TAG, "setMediaCodecParamObject failed!");
        } else {
            codecById.setCryptoInfo(i17, iArr, iArr2, bArr, bArr2, i18, i19, i26);
        }
    }

    public static int setMediaCodecOperateRate(int i16, float f16) {
        ITPMediaCodecDecoder codecById = getCodecById(i16);
        if (codecById != null) {
            return codecById.setOperateRate(f16);
        }
        TPNativeLog.printLog(3, TAG, "setMediaCodecOperateRate failed!");
        return 3;
    }

    public static boolean setMediaCodecParamBool(int i16, int i17, boolean z16) {
        ITPMediaCodecDecoder codecById = getCodecById(i16);
        if (codecById != null) {
            return codecById.setParamBool(i17, z16);
        }
        TPNativeLog.printLog(3, TAG, "setMediaCodecParamBool failed!");
        return false;
    }

    public static boolean setMediaCodecParamBytes(int i16, int i17, byte[] bArr) {
        ITPMediaCodecDecoder codecById = getCodecById(i16);
        if (codecById != null) {
            return codecById.setParamBytes(i17, bArr);
        }
        TPNativeLog.printLog(3, TAG, "setMediaCodecParamBytes failed!");
        return false;
    }

    public static boolean setMediaCodecParamInt(int i16, int i17, int i18) {
        ITPMediaCodecDecoder codecById = getCodecById(i16);
        if (codecById != null) {
            return codecById.setParamInt(i17, i18);
        }
        TPNativeLog.printLog(3, TAG, "setMediaCodecParamInt failed!");
        return false;
    }

    public static boolean setMediaCodecParamLong(int i16, int i17, long j16) {
        ITPMediaCodecDecoder codecById = getCodecById(i16);
        if (codecById != null) {
            return codecById.setParamLong(i17, j16);
        }
        TPNativeLog.printLog(3, TAG, "setMediaCodecParamLong failed!");
        return false;
    }

    public static boolean setMediaCodecParamObject(int i16, int i17, Object obj) {
        ITPMediaCodecDecoder codecById = getCodecById(i16);
        if (codecById != null) {
            return codecById.setParamObject(i17, obj);
        }
        TPNativeLog.printLog(3, TAG, "setMediaCodecParamObject failed!");
        return false;
    }

    public static boolean setMediaCodecParamString(int i16, int i17, String str) {
        ITPMediaCodecDecoder codecById = getCodecById(i16);
        if (codecById != null) {
            return codecById.setParamString(i17, str);
        }
        TPNativeLog.printLog(3, TAG, "setMediaCodecParamString failed!");
        return false;
    }

    public static int setMediaCodecSharpenSwitch(int i16) {
        ITPMediaCodecDecoder codecById = getCodecById(i16);
        if (codecById != null) {
            return codecById.setSharpenSwitch();
        }
        TPNativeLog.printLog(3, TAG, "setMediaCodecSharpenSwitch failed!");
        return 3;
    }

    public static int setMediaCodecSurface(int i16, Surface surface) {
        ITPMediaCodecDecoder codecById = getCodecById(i16);
        if (codecById != null) {
            return codecById.setOutputSurface(surface);
        }
        TPNativeLog.printLog(3, TAG, "setMediaCodecSurface failed!");
        return 3;
    }

    public static int signalEndOfStream(int i16) {
        ITPMediaCodecDecoder codecById = getCodecById(i16);
        if (codecById != null) {
            return codecById.signalEndOfStream();
        }
        TPNativeLog.printLog(3, TAG, "signalEndOfStream failed!");
        return 3;
    }

    public static int switchHdrModeWithSurface(int i16, Surface surface, int i17) {
        ITPMediaCodecDecoder codecById = getCodecById(i16);
        if (codecById != null) {
            return codecById.switchHdrModeWithSurface(surface, i17);
        }
        TPNativeLog.printLog(3, TAG, "setMediaCodecSurface failed!");
        return 3;
    }
}
