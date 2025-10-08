package com.tencent.thumbplayer.adapter;

import com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener;
import com.tencent.thumbplayer.api.TPCommonEnum;
import com.tencent.thumbplayer.api.TPDrmInfo;
import com.tencent.thumbplayer.core.player.TPDynamicStatisticParams;
import com.tencent.thumbplayer.core.player.TPGeneralPlayFlowParams;
import com.tencent.thumbplayer.event.TPPlayerEventInfo;
import com.tencent.thumbplayer.tplayer.TPContext;
import com.tencent.thumbplayer.utils.TPLogUtil;
import com.tencent.tmassistantsdk.downloadservice.DownloadSetting;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes14.dex */
public class TPPlayerAdapterProxy implements InvocationHandler {
    private static final String METHOD_NAME_PAUSE = "pause";
    private static final String METHOD_NAME_PREPARE = "prepareAsync";
    private static final String METHOD_NAME_RELEASE = "release";
    private static final String METHOD_NAME_RESET = "reset";
    private static final String METHOD_NAME_SEEK_TO = "seekTo";
    private static final String METHOD_NAME_SELECT_TRACK = "selectTrack";
    private static final String METHOD_NAME_SET_ON_ERROR_LISTENER = "setOnErrorListener";
    private static final String METHOD_NAME_SET_ON_INFO_LISTENER = "setOnInfoListener";
    private static final String METHOD_NAME_SET_ON_PREPARED_LISTENER = "setOnPreparedListener";
    private static final String METHOD_NAME_SET_ON_SEEK_COMPLETION_LISTENER = "setOnSeekCompleteListener";
    private static final String METHOD_NAME_SET_PLAY_SPEED = "setPlaySpeedRatio";
    private static final String METHOD_NAME_START = "start";
    private static final String METHOD_NAME_STOP = "stop";
    private static final Map<String, Class> REPORT_LISTENER_CLASS_MAP;
    private static final String TAG = "TPPlayerAdapterProxy";
    private TPPlayerAdapter mPlayerAdapter;
    private Object mPlayerAdapterInterfaceProxy;
    private TPPlayerAdapterProxyListeners mPlayerAdapterProxyListeners;
    private TPPlayerBaseListeners mPlayerBaseListeners = new TPPlayerBaseListeners(TAG);
    private TPContext mPlayerContext;

    public class TPPlayerAdapterProxyListeners implements ITPPlayerBaseListener.IOnPreparedListener, ITPPlayerBaseListener.IOnInfoListener, ITPPlayerBaseListener.IOnErrorListener, ITPPlayerBaseListener.IOnSeekCompleteListener, ITPPlayerBaseListener.IOnEventRecordListener {
        private TPPlayerAdapterProxyListeners() {
        }

        private void publishBufferingEndEvent(long j16, long j17, Object obj) {
            TPPlayerAdapterProxy.this.mPlayerContext.getPlayerEventPublisher().publishEvent(new TPPlayerEventInfo.BufferingEndEventInfo());
        }

        private void publishBufferingStartEvent(long j16, long j17, Object obj) {
            TPPlayerAdapterProxy.this.mPlayerContext.getPlayerEventPublisher().publishEvent(new TPPlayerEventInfo.BufferingStartEventInfo());
        }

        private void publishSelectTrackEndEvent(long j16, long j17, Object obj) {
            TPPlayerEventInfo.SelectTrackEndEventInfo selectTrackEndEventInfo = new TPPlayerEventInfo.SelectTrackEndEventInfo();
            selectTrackEndEventInfo.setOpaque(((Long) obj).longValue());
            selectTrackEndEventInfo.setErrorCode((int) j17);
            TPPlayerAdapterProxy.this.mPlayerContext.getPlayerEventPublisher().publishEvent(selectTrackEndEventInfo);
        }

        @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener.IOnEventRecordListener
        public void onDrmInfo(TPDrmInfo tPDrmInfo) {
            TPPlayerEventInfo.DrmEventInfo drmEventInfo = new TPPlayerEventInfo.DrmEventInfo();
            drmEventInfo.setDrmInfo(tPDrmInfo);
            TPPlayerAdapterProxy.this.mPlayerContext.getPlayerEventPublisher().publishEvent(drmEventInfo);
            TPPlayerAdapterProxy.this.mPlayerBaseListeners.onDrmInfo(tPDrmInfo);
        }

        @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener.IOnErrorListener
        public void onError(@TPCommonEnum.TPErrorType int i16, int i17, long j16, long j17) {
            TPPlayerEventInfo.PlayErrorEventInfo playErrorEventInfo = new TPPlayerEventInfo.PlayErrorEventInfo();
            playErrorEventInfo.setErrorCode(i17);
            playErrorEventInfo.setErrorType(i16);
            TPGeneralPlayFlowParams generalPlayFlowParams = TPPlayerAdapterProxy.this.mPlayerAdapter.getGeneralPlayFlowParams();
            if (generalPlayFlowParams == null) {
                generalPlayFlowParams = new TPGeneralPlayFlowParams();
            }
            playErrorEventInfo.setGeneralPlayFlowParams(generalPlayFlowParams);
            TPDynamicStatisticParams dynamicStatisticParams = TPPlayerAdapterProxy.this.mPlayerAdapter.getDynamicStatisticParams(false);
            if (dynamicStatisticParams == null) {
                dynamicStatisticParams = new TPDynamicStatisticParams();
            }
            playErrorEventInfo.setDynamicStatisticParams(dynamicStatisticParams);
            TPPlayerAdapterProxy.this.mPlayerContext.getPlayerEventPublisher().publishEvent(playErrorEventInfo);
            TPPlayerAdapterProxy.this.mPlayerBaseListeners.onError(i16, i17, j16, j17);
        }

        @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener.IOnInfoListener
        public void onInfo(int i16, long j16, long j17, Object obj) {
            if (i16 == 4) {
                publishSelectTrackEndEvent(j16, j17, obj);
            } else if (i16 == 200) {
                publishBufferingStartEvent(j16, j17, obj);
            } else if (i16 == 201) {
                publishBufferingEndEvent(j16, j17, obj);
            }
            TPPlayerAdapterProxy.this.mPlayerBaseListeners.onInfo(i16, j16, j17, obj);
        }

        @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener.IOnPreparedListener
        public void onPrepared() {
            TPPlayerEventInfo.PrepareEndEventInfo prepareEndEventInfo = new TPPlayerEventInfo.PrepareEndEventInfo();
            prepareEndEventInfo.setPlayerType(TPPlayerAdapterProxy.this.mPlayerAdapter.getPlayerType());
            prepareEndEventInfo.setDurationMs(TPPlayerAdapterProxy.this.mPlayerAdapter.getDurationMs());
            TPPlayerAdapterProxy.this.mPlayerContext.getPlayerEventPublisher().publishEvent(prepareEndEventInfo);
            TPPlayerAdapterProxy.this.mPlayerBaseListeners.onPrepared();
        }

        @Override // com.tencent.thumbplayer.adapter.player.ITPPlayerBaseListener.IOnSeekCompleteListener
        public void onSeekComplete() {
            TPPlayerAdapterProxy.this.mPlayerContext.getPlayerEventPublisher().publishEvent(new TPPlayerEventInfo.SeekEndEventInfo());
            TPPlayerAdapterProxy.this.mPlayerBaseListeners.onSeekComplete();
        }
    }

    static {
        HashMap map = new HashMap();
        REPORT_LISTENER_CLASS_MAP = map;
        map.put(METHOD_NAME_SET_ON_PREPARED_LISTENER, ITPPlayerBaseListener.IOnPreparedListener.class);
        map.put(METHOD_NAME_SET_ON_INFO_LISTENER, ITPPlayerBaseListener.IOnInfoListener.class);
        map.put(METHOD_NAME_SET_ON_ERROR_LISTENER, ITPPlayerBaseListener.IOnErrorListener.class);
        map.put(METHOD_NAME_SET_ON_SEEK_COMPLETION_LISTENER, ITPPlayerBaseListener.IOnSeekCompleteListener.class);
    }

    public TPPlayerAdapterProxy(TPPlayerAdapter tPPlayerAdapter, TPContext tPContext) {
        TPPlayerAdapterProxyListeners tPPlayerAdapterProxyListeners = new TPPlayerAdapterProxyListeners();
        this.mPlayerAdapterProxyListeners = tPPlayerAdapterProxyListeners;
        this.mPlayerAdapter = tPPlayerAdapter;
        this.mPlayerContext = tPContext;
        tPPlayerAdapter.setOnEventRecordListener(tPPlayerAdapterProxyListeners);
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

    private void doHookListener(Method method, Object[] objArr) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Map<String, Class> map = REPORT_LISTENER_CLASS_MAP;
        if (map.containsKey(method.getName())) {
            try {
                this.mPlayerBaseListeners.getClass().getMethod(method.getName(), map.get(method.getName())).invoke(this.mPlayerBaseListeners, objArr[0]);
                objArr[0] = this.mPlayerAdapterProxyListeners;
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
        }
    }

    private void doPublishEventIfNeed(Method method, Object[] objArr) {
        String name = method.getName();
        name.getClass();
        switch (name) {
            case "prepareAsync":
                publishPrepareEvent(objArr);
                break;
            case "seekTo":
                publishSeekToEvent(objArr);
                break;
            case "stop":
                publishStopEvent(objArr);
                break;
            case "pause":
                publishPauseEvent(objArr);
                break;
            case "reset":
                publishResetEvent(objArr);
                break;
            case "start":
                publishStartEvent(objArr);
                break;
            case "selectTrack":
                publishSelectTrackEvent(objArr);
                break;
            case "setPlaySpeedRatio":
                publishSetPlaySpeedRatioEvent(objArr);
                break;
            case "release":
                publishReleaseEvent(objArr);
                break;
        }
    }

    private void publishPauseEvent(Object[] objArr) {
        this.mPlayerContext.getPlayerEventPublisher().publishEvent(new TPPlayerEventInfo.PlayPauseEventInfo());
    }

    private void publishPrepareEvent(Object[] objArr) {
    }

    private void publishReleaseEvent(Object[] objArr) {
        this.mPlayerContext.getPlayerEventPublisher().publishEvent(new TPPlayerEventInfo.PlayReleaseEventInfo());
    }

    private void publishResetEvent(Object[] objArr) {
        TPPlayerEventInfo.PlayResetEventInfo playResetEventInfo = new TPPlayerEventInfo.PlayResetEventInfo();
        TPGeneralPlayFlowParams generalPlayFlowParams = this.mPlayerAdapter.getGeneralPlayFlowParams();
        if (generalPlayFlowParams == null) {
            generalPlayFlowParams = new TPGeneralPlayFlowParams();
        }
        playResetEventInfo.setGeneralPlayFlowParams(generalPlayFlowParams);
        TPDynamicStatisticParams dynamicStatisticParams = this.mPlayerAdapter.getDynamicStatisticParams(false);
        if (dynamicStatisticParams == null) {
            dynamicStatisticParams = new TPDynamicStatisticParams();
        }
        playResetEventInfo.setDynamicStatisticParams(dynamicStatisticParams);
        this.mPlayerContext.getPlayerEventPublisher().publishEvent(playResetEventInfo);
    }

    private void publishSeekToEvent(Object[] objArr) {
        this.mPlayerContext.getPlayerEventPublisher().publishEvent(new TPPlayerEventInfo.SeekStartEventInfo());
    }

    private void publishSelectTrackEvent(Object[] objArr) {
        TPPlayerEventInfo.SelectTrackStartEventInfo selectTrackStartEventInfo = new TPPlayerEventInfo.SelectTrackStartEventInfo();
        selectTrackStartEventInfo.setTrackIndex(((Integer) objArr[0]).intValue());
        selectTrackStartEventInfo.setOpaque(((Long) objArr[1]).longValue());
        selectTrackStartEventInfo.setTrackInfo(this.mPlayerAdapter.getTrackInfo()[((Integer) objArr[0]).intValue()]);
        this.mPlayerContext.getPlayerEventPublisher().publishEvent(selectTrackStartEventInfo);
    }

    private void publishSetPlaySpeedRatioEvent(Object[] objArr) {
        TPPlayerEventInfo.SetPlaySpeedEventInfo setPlaySpeedEventInfo = new TPPlayerEventInfo.SetPlaySpeedEventInfo();
        setPlaySpeedEventInfo.setPlaySpeedRatio(((Float) objArr[0]).floatValue());
        this.mPlayerContext.getPlayerEventPublisher().publishEvent(setPlaySpeedEventInfo);
    }

    private void publishStartEvent(Object[] objArr) {
        this.mPlayerContext.getPlayerEventPublisher().publishEvent(new TPPlayerEventInfo.PlayStartEventInfo());
    }

    private void publishStopEvent(Object[] objArr) {
        TPPlayerEventInfo.PlayStopEventInfo playStopEventInfo = new TPPlayerEventInfo.PlayStopEventInfo();
        TPGeneralPlayFlowParams generalPlayFlowParams = this.mPlayerAdapter.getGeneralPlayFlowParams();
        if (generalPlayFlowParams == null) {
            generalPlayFlowParams = new TPGeneralPlayFlowParams();
        }
        playStopEventInfo.setGeneralPlayFlowParams(generalPlayFlowParams);
        TPDynamicStatisticParams dynamicStatisticParams = this.mPlayerAdapter.getDynamicStatisticParams(false);
        if (dynamicStatisticParams == null) {
            dynamicStatisticParams = new TPDynamicStatisticParams();
        }
        playStopEventInfo.setDynamicStatisticParams(dynamicStatisticParams);
        this.mPlayerContext.getPlayerEventPublisher().publishEvent(playStopEventInfo);
    }

    public synchronized Object getProxyInstance() {
        if (this.mPlayerAdapterInterfaceProxy == null) {
            this.mPlayerAdapterInterfaceProxy = Proxy.newProxyInstance(this.mPlayerAdapter.getClass().getClassLoader(), this.mPlayerAdapter.getClass().getInterfaces(), this);
        }
        return this.mPlayerAdapterInterfaceProxy;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        try {
            doPublishEventIfNeed(method, objArr);
            doHookListener(method, objArr);
            return method.invoke(this.mPlayerAdapter, objArr);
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
