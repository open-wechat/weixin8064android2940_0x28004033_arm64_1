package com.tencent.thumbplayer.datatransport;

import com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener;
import com.tencent.thumbplayer.event.TPPlayerEventInfo;
import com.tencent.thumbplayer.tplayer.TPContext;
import com.tencent.thumbplayer.utils.TPLogUtil;
import com.tencent.tmassistantsdk.downloadservice.DownloadSetting;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Map;

/* loaded from: classes14.dex */
public class TPDataTransportManagerProxy implements InvocationHandler {
    private static final String METHOD_NAME_SET_PLAYER_LISTENER = "setPlayListener";
    private static final String METHOD_NAME_START_DOWNLOAD_PLAY = "startDownloadPlay";
    private static final String METHOD_NAME_START_DOWNLOAD_PLAY_BY_ASSET = "startDownloadPlayByAsset";
    private static final String TAG = "TPDataTransportManagerProxy";
    private TPPlayManagerImpl mPlayManagerImpl;
    private Object mPlayManagerImplInterfaceProxy;
    private ITPPlayListener mPlayManagerImplListener;
    private TPPlayManagerImplProxyListener mPlayManagerImplProxyListener = new TPPlayManagerImplProxyListener();
    private TPContext mPlayerContext;

    public class TPPlayManagerImplProxyListener implements ITPPlayListener {
        private TPPlayManagerImplProxyListener() {
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public long getAdvRemainTime() {
            return TPDataTransportManagerProxy.this.mPlayManagerImplListener.getAdvRemainTime();
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public String getContentType(int i16, String str, String str2) {
            return TPDataTransportManagerProxy.this.mPlayManagerImplListener.getContentType(i16, str, str2);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public int getCurrentPlayClipNo() {
            return TPDataTransportManagerProxy.this.mPlayManagerImplListener.getCurrentPlayClipNo();
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public long getCurrentPlayOffset() {
            return TPDataTransportManagerProxy.this.mPlayManagerImplListener.getCurrentPlayOffset();
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public long getCurrentPosition() {
            return TPDataTransportManagerProxy.this.mPlayManagerImplListener.getCurrentPosition();
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public String getDataFilePath(int i16, String str, String str2) {
            return TPDataTransportManagerProxy.this.mPlayManagerImplListener.getDataFilePath(i16, str, str2);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public long getDataTotalSize(int i16, String str, String str2) {
            return TPDataTransportManagerProxy.this.mPlayManagerImplListener.getDataTotalSize(i16, str, str2);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public String getM3U8Content(int i16, String str, String str2) {
            return TPDataTransportManagerProxy.this.mPlayManagerImplListener.getContentType(i16, str, str2);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public Object getPlayInfo(long j16) {
            return TPDataTransportManagerProxy.this.mPlayManagerImplListener.getPlayInfo(j16);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public long getPlayerBufferLength() {
            return TPDataTransportManagerProxy.this.mPlayManagerImplListener.getPlayerBufferLength();
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public void onDownloadCdnUrlExpired(Map<String, String> map) {
            TPDataTransportManagerProxy.this.mPlayManagerImplListener.onDownloadCdnUrlExpired(map);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public void onDownloadCdnUrlInfoUpdate(String str, String str2, String str3, String str4) {
            TPPlayerEventInfo.DTCdnUrlUpdataEventInfo dTCdnUrlUpdataEventInfo = new TPPlayerEventInfo.DTCdnUrlUpdataEventInfo();
            dTCdnUrlUpdataEventInfo.setCdnIp(str2);
            dTCdnUrlUpdataEventInfo.setUserIp(str3);
            TPDataTransportManagerProxy.this.mPlayerContext.getPlayerEventPublisher().publishEvent(dTCdnUrlUpdataEventInfo);
            TPDataTransportManagerProxy.this.mPlayManagerImplListener.onDownloadCdnUrlInfoUpdate(str, str2, str3, str4);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public void onDownloadCdnUrlUpdate(String str) {
            TPDataTransportManagerProxy.this.mPlayManagerImplListener.onDownloadCdnUrlUpdate(str);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public void onDownloadError(int i16, int i17, String str) {
            TPDataTransportManagerProxy.this.mPlayManagerImplListener.onDownloadError(i16, i17, str);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public void onDownloadFinish() {
            TPDataTransportManagerProxy.this.mPlayManagerImplListener.onDownloadFinish();
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public void onDownloadProgressUpdate(int i16, int i17, long j16, long j17, String str) {
            TPPlayerEventInfo.DTDownloadProgressUpdataEventInfo dTDownloadProgressUpdataEventInfo = new TPPlayerEventInfo.DTDownloadProgressUpdataEventInfo();
            dTDownloadProgressUpdataEventInfo.setDownloadSpeedKbps(i17 * 8);
            TPDataTransportManagerProxy.this.mPlayerContext.getPlayerEventPublisher().publishEvent(dTDownloadProgressUpdataEventInfo);
            TPDataTransportManagerProxy.this.mPlayManagerImplListener.onDownloadProgressUpdate(i16, i17, j16, j17, str);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public void onDownloadProtocolUpdate(String str, String str2) {
            TPPlayerEventInfo.DTProtocalUpdateEventInfo dTProtocalUpdateEventInfo = new TPPlayerEventInfo.DTProtocalUpdateEventInfo();
            dTProtocalUpdateEventInfo.setProtocol(str);
            dTProtocalUpdateEventInfo.setProtocolVer(str2);
            TPDataTransportManagerProxy.this.mPlayerContext.getPlayerEventPublisher().publishEvent(dTProtocalUpdateEventInfo);
            TPDataTransportManagerProxy.this.mPlayManagerImplListener.onDownloadProtocolUpdate(str, str2);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public void onDownloadStatusUpdate(int i16) {
            TPDataTransportManagerProxy.this.mPlayManagerImplListener.onDownloadStatusUpdate(i16);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public Object onPlayCallback(int i16, Object obj, Object obj2, Object obj3, Object obj4) {
            return TPDataTransportManagerProxy.this.mPlayManagerImplListener.onPlayCallback(i16, obj, obj2, obj3, obj4);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public int onReadData(int i16, String str, String str2, long j16, long j17) {
            return TPDataTransportManagerProxy.this.mPlayManagerImplListener.onReadData(i16, str, str2, j16, j17);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public int onStartReadData(int i16, String str, String str2, long j16, long j17) {
            return TPDataTransportManagerProxy.this.mPlayManagerImplListener.onStartReadData(i16, str, str2, j16, j17);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public int onStopReadData(int i16, String str, String str2, int i17) {
            return TPDataTransportManagerProxy.this.mPlayManagerImplListener.onStopReadData(i16, str, str2, i17);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
        public Object getPlayInfo(String str) {
            return TPDataTransportManagerProxy.this.mPlayManagerImplListener.getPlayInfo(str);
        }
    }

    public TPDataTransportManagerProxy(TPPlayManagerImpl tPPlayManagerImpl, TPContext tPContext) {
        this.mPlayManagerImpl = tPPlayManagerImpl;
        this.mPlayerContext = tPContext;
    }

    private static Object dealReturn(Method method) {
        String name = method.getReturnType().getName();
        if (name.equals(DownloadSetting.TYPE_BOOLEAN)) {
            return Boolean.FALSE;
        }
        if (name.equals("int")) {
            return 0;
        }
        if (name.equals("long")) {
            return 0L;
        }
        if (name.equals("float")) {
            return Float.valueOf(0.0f);
        }
        return null;
    }

    private void hookListenerIfNeed(Method method, Object[] objArr) {
        if (method.getName().equals(METHOD_NAME_SET_PLAYER_LISTENER)) {
            this.mPlayManagerImplListener = (ITPPlayListener) objArr[0];
            objArr[0] = this.mPlayManagerImplProxyListener;
        }
    }

    private void publishEventAfterMethodInvokeIfNeed(Method method, Object[] objArr) {
        String name = method.getName();
        name.getClass();
        if (name.equals(METHOD_NAME_START_DOWNLOAD_PLAY_BY_ASSET) || name.equals(METHOD_NAME_START_DOWNLOAD_PLAY)) {
            publishReturnConvertedUrlEvent(objArr);
        }
    }

    private void publishReturnConvertedUrlEvent(Object[] objArr) {
        this.mPlayerContext.getPlayerEventPublisher().publishEvent(new TPPlayerEventInfo.DTReturnConvertedUrlEventInfo());
    }

    public synchronized Object getProxyInstance() {
        if (this.mPlayManagerImplInterfaceProxy == null) {
            this.mPlayManagerImplInterfaceProxy = Proxy.newProxyInstance(this.mPlayManagerImpl.getClass().getClassLoader(), this.mPlayManagerImpl.getClass().getInterfaces(), this);
        }
        return this.mPlayManagerImplInterfaceProxy;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        hookListenerIfNeed(method, objArr);
        try {
            Object objInvoke = method.invoke(this.mPlayManagerImpl, objArr);
            publishEventAfterMethodInvokeIfNeed(method, objArr);
            return objInvoke;
        } catch (InvocationTargetException e16) {
            if (e16.getTargetException() != null) {
                throw e16.getTargetException();
            }
            TPLogUtil.e(TAG, "invokeMethod " + method.getName() + " has excecption: " + e16.toString());
            return dealReturn(method);
        } catch (Throwable th6) {
            TPLogUtil.e(TAG, "invokeMethod " + method.getName() + " has excecption: " + th6.toString());
            return dealReturn(method);
        }
    }
}
