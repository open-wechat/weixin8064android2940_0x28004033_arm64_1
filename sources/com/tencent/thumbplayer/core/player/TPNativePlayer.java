package com.tencent.thumbplayer.core.player;

import android.content.Context;
import android.view.Surface;
import com.tencent.thumbplayer.core.common.TPAudioPassThroughPluginDetector;
import com.tencent.thumbplayer.core.common.TPGeneralError;
import com.tencent.thumbplayer.core.common.TPHeadsetPluginDetector;
import com.tencent.thumbplayer.core.common.TPMediaTrackDashFormat;
import com.tencent.thumbplayer.core.common.TPMediaTrackHlsTag;
import com.tencent.thumbplayer.core.common.TPMediaTrackInfo;
import com.tencent.thumbplayer.core.common.TPNativeLibraryLoader;
import com.tencent.thumbplayer.core.common.TPNativeLog;
import com.tencent.thumbplayer.core.common.TPScreenRefreshRateDetector;
import com.tencent.thumbplayer.core.common.TPSystemInfo;
import com.tencent.thumbplayer.core.demuxer.ITPNativeDemuxerCallback;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Vector;

/* loaded from: classes15.dex */
public class TPNativePlayer {
    private Context mContext;
    private long mNativeContext;
    private int m_playerID;

    public TPNativePlayer(Context context) {
        this.m_playerID = -1;
        this.mContext = null;
        this.mContext = context.getApplicationContext();
        TPNativeLibraryLoader.loadLibIfNeeded(context);
        try {
            this.m_playerID = _createPlayer();
            TPHeadsetPluginDetector.init(this.mContext);
            TPAudioPassThroughPluginDetector.init(this.mContext);
            TPScreenRefreshRateDetector.init(this.mContext);
            TPSystemInfo.initAudioBestSettings(this.mContext);
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, "Failed to create native player:" + th6.getMessage());
            throw new UnsupportedOperationException("Failed to create native player");
        }
    }

    private native int _addAudioTrackSource(String str, String str2);

    private native int _addAudioTrackSourceWithHttpHeader(String str, String str2, Object[] objArr);

    private native int _addInitConfigQueueInt(int i16, int i17);

    private native int _addInitConfigQueueString(int i16, String str);

    private native int _addSubtitleTrackSource(String str, String str2);

    private native int _addSubtitleTrackSourceWithHttpHeader(String str, String str2, Object[] objArr);

    private native int _applyInitConfig();

    private native int _configBufferDurationAsync(int i16, long j16, long j17, long j18);

    private native int _createPlayer();

    private native int _deselectTrackAsync(int i16, long j16);

    private native int _getAutoExpendBufferCount();

    private native long _getBufferIOMaxReadDurationPosMs();

    private native long _getBufferIOMaxReadFileOffset();

    private native long _getBufferIOMaxWriteDurationPosMs();

    private native long _getBufferIOMaxWriteFileOffset();

    private native long _getBufferedDurationMs();

    private native long _getBufferedSize();

    private native int _getContainerType(int i16);

    private native long _getCurrentPositionMs();

    private native long _getDemuxerOffsetInFile();

    private native long _getDurationMs();

    private native TPDynamicStatisticParams _getDynamicStatisticParams(boolean z16);

    private native TPGeneralPlayFlowParams _getGeneralPlayFlowParams();

    private static native Object _getPlayerCoreParams(int i16);

    private native int _getPlayerID();

    private native int _getProgramCount();

    private native TPNativePlayerProgramInfo _getProgramInfo(int i16);

    private native long _getPropertyLong(int i16);

    private native String _getPropertyString(int i16);

    private native int _getTrackCount();

    private native TPMediaTrackDashFormat _getTrackDashFormat(int i16);

    private native TPNativePlayerHlsTag _getTrackHlsTag(int i16);

    private native boolean _getTrackIsExclusive(int i16);

    private native boolean _getTrackIsInternal(int i16);

    private native boolean _getTrackIsSelected(int i16);

    private native String _getTrackName(int i16);

    private native int _getTrackType(int i16);

    private native int _getVideoHeight();

    private native int _getVideoWidth();

    private native int _pause();

    private native int _prepare();

    private native int _prepareAsync();

    private native int _release();

    private native int _reset();

    private native int _resetInitConfig();

    private native int _resume();

    private native int _seekToAsync(int i16, int i17, long j16);

    private native int _selectProgramAsync(int i16, long j16);

    private native int _selectTrackAsync(int i16, long j16);

    private native int _setAudioFrameCallback(Object obj);

    private native int _setAudioMute(boolean z16);

    private native int _setAudioNormalizeVolumeParams(String str);

    private native int _setAudioVolume(float f16);

    private native int _setDataSource(String str);

    private native int _setDataSourceFd(int i16, long j16, long j17);

    private native int _setDataSourceWithHttpHeader(String str, Object[] objArr);

    private native int _setDemuxerCallback(Object obj);

    private native int _setEventRecordCallback(Object obj);

    private native int _setInitConfigBool(int i16, boolean z16);

    private native int _setInitConfigFloat(int i16, float f16);

    private native int _setInitConfigInt(int i16, int i17);

    private native int _setInitConfigLong(int i16, long j16);

    private native int _setInitConfigObject(int i16, Object obj);

    private native int _setInitConfigString(int i16, String str);

    private native int _setLoopback(boolean z16, long j16, long j17);

    private native int _setMessageCallback(Object obj);

    private native int _setOptionLong(int i16, long j16, long j17);

    private native int _setOptionObject(int i16, Object obj);

    private native int _setPlaySharpenSwitch();

    private native int _setPlaybackRate(float f16);

    private native int _setPostProcessFrameCallback(Object obj);

    private native int _setSubtitleFrameCallback(Object obj);

    private native int _setVideoFrameCallback(Object obj);

    private native int _setVideoSurface(Surface surface);

    private native int _setVideoSurfaceWithType(Surface surface, int i16);

    private native int _start();

    private native int _stop();

    private native int _switchDefinitionAsync(String str, int i16, long j16);

    private native int _switchDefinitionAsyncWithHttpHeader(String str, Object[] objArr, int i16, long j16);

    private native int _switchHdrModeWithSurface(Surface surface, int i16, int i17);

    public int addAudioTrackSource(String str, String str2) {
        try {
            return _addAudioTrackSource(str, str2);
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return TPGeneralError.FAILED;
        }
    }

    public int addSubtitleTrackSource(String str, String str2) {
        try {
            return _addSubtitleTrackSource(str, str2);
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return TPGeneralError.FAILED;
        }
    }

    public int configBufferDurationAsync(int i16, long j16, long j17, long j18) {
        try {
            return _configBufferDurationAsync(i16, j16, j17, j18);
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return TPGeneralError.FAILED;
        }
    }

    public int deselectTrackAsync(int i16, long j16) {
        try {
            return _deselectTrackAsync(i16, j16);
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return TPGeneralError.FAILED;
        }
    }

    public int getAutoExpendBufferCount() {
        try {
            return _getAutoExpendBufferCount();
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return 0;
        }
    }

    public long getBufferIOMaxReadDurationPosMs() {
        try {
            return _getBufferIOMaxReadDurationPosMs();
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return 0L;
        }
    }

    public long getBufferIOMaxReadFileOffset() {
        try {
            return _getBufferIOMaxReadFileOffset();
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return 0L;
        }
    }

    public long getBufferIOMaxWriteDurationPosMs() {
        try {
            return _getBufferIOMaxWriteDurationPosMs();
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return 0L;
        }
    }

    public long getBufferIOMaxWriteFileOffset() {
        try {
            return _getBufferIOMaxWriteFileOffset();
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return 0L;
        }
    }

    public long getBufferedDurationMs() {
        try {
            return _getBufferedDurationMs();
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return 0L;
        }
    }

    public long getBufferedSize() {
        try {
            return _getBufferedSize();
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return 0L;
        }
    }

    public long getCurrentPositionMs() {
        try {
            return _getCurrentPositionMs();
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return 0L;
        }
    }

    public long getDemuxerOffsetInFile() {
        try {
            return _getDemuxerOffsetInFile();
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return -1L;
        }
    }

    public long getDurationMs() {
        try {
            return _getDurationMs();
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return 0L;
        }
    }

    public TPDynamicStatisticParams getDynamicStatisticParams(boolean z16) {
        try {
            return _getDynamicStatisticParams(z16);
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return null;
        }
    }

    public TPGeneralPlayFlowParams getGeneralPlayFlowParams() {
        try {
            return _getGeneralPlayFlowParams();
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return null;
        }
    }

    public Object getPlayerCoreParams(int i16) {
        return null;
    }

    public int getPlayerID() {
        try {
            return _getPlayerID();
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return 0;
        }
    }

    public int getProgramCount() {
        try {
            return _getProgramCount();
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return TPGeneralError.FAILED;
        }
    }

    public TPNativePlayerProgramInfo[] getProgramInfo() {
        try {
            int i_getProgramCount = _getProgramCount();
            TPNativePlayerProgramInfo[] tPNativePlayerProgramInfoArr = new TPNativePlayerProgramInfo[i_getProgramCount];
            for (int i16 = 0; i16 < i_getProgramCount; i16++) {
                tPNativePlayerProgramInfoArr[i16] = _getProgramInfo(i16);
            }
            return tPNativePlayerProgramInfoArr;
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return null;
        }
    }

    public long getPropertyLong(int i16) {
        try {
            return _getPropertyLong(i16);
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return 0L;
        }
    }

    public String getPropertyString(int i16) {
        try {
            return _getPropertyString(i16);
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return "";
        }
    }

    public TPMediaTrackInfo[] getTrackInfo() {
        try {
            int i_getTrackCount = _getTrackCount();
            if (i_getTrackCount <= 0) {
                return null;
            }
            TPMediaTrackInfo[] tPMediaTrackInfoArr = new TPMediaTrackInfo[i_getTrackCount];
            for (int i16 = 0; i16 < i_getTrackCount; i16++) {
                TPMediaTrackInfo tPMediaTrackInfo = new TPMediaTrackInfo();
                tPMediaTrackInfoArr[i16] = tPMediaTrackInfo;
                tPMediaTrackInfo.trackType = _getTrackType(i16);
                tPMediaTrackInfoArr[i16].contianerType = _getContainerType(i16);
                tPMediaTrackInfoArr[i16].trackName = _getTrackName(i16);
                tPMediaTrackInfoArr[i16].isSelected = _getTrackIsSelected(i16);
                tPMediaTrackInfoArr[i16].isExclusive = _getTrackIsExclusive(i16);
                tPMediaTrackInfoArr[i16].isInternal = _getTrackIsInternal(i16);
                TPMediaTrackInfo tPMediaTrackInfo2 = tPMediaTrackInfoArr[i16];
                int i17 = tPMediaTrackInfo2.contianerType;
                if (i17 == 1) {
                    TPNativePlayerHlsTag tPNativePlayerHlsTag_getTrackHlsTag = _getTrackHlsTag(i16);
                    TPMediaTrackHlsTag tPMediaTrackHlsTag = tPMediaTrackInfoArr[i16].hlsTag;
                    tPMediaTrackHlsTag.name = tPNativePlayerHlsTag_getTrackHlsTag.name;
                    tPMediaTrackHlsTag.language = tPNativePlayerHlsTag_getTrackHlsTag.language;
                    tPMediaTrackHlsTag.groupId = tPNativePlayerHlsTag_getTrackHlsTag.groupId;
                    tPMediaTrackHlsTag.resolution = tPNativePlayerHlsTag_getTrackHlsTag.resolution;
                    tPMediaTrackHlsTag.codecs = tPNativePlayerHlsTag_getTrackHlsTag.codecs;
                    tPMediaTrackHlsTag.framerate = tPNativePlayerHlsTag_getTrackHlsTag.framerate;
                    tPMediaTrackHlsTag.bandwidth = tPNativePlayerHlsTag_getTrackHlsTag.bandwidth;
                } else if (i17 == 2) {
                    tPMediaTrackInfo2.dashFormat = _getTrackDashFormat(i16);
                }
            }
            return tPMediaTrackInfoArr;
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return null;
        }
    }

    public int getVideoHeight() {
        try {
            return _getVideoHeight();
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return 0;
        }
    }

    public int getVideoWidth() {
        try {
            return _getVideoWidth();
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return 0;
        }
    }

    public int pause() {
        try {
            return _pause();
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return TPGeneralError.FAILED;
        }
    }

    public int prepare() {
        try {
            return _prepare();
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return TPGeneralError.FAILED;
        }
    }

    public int prepareAsync() {
        try {
            return _prepareAsync();
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return TPGeneralError.FAILED;
        }
    }

    public void release() {
        try {
            _release();
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
        }
    }

    public void reset() {
        try {
            _reset();
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
        }
    }

    public int seekToAsync(int i16, int i17, long j16) {
        try {
            return _seekToAsync(i16, i17, j16);
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return TPGeneralError.FAILED;
        }
    }

    public int selectProgramAsync(int i16, long j16) {
        try {
            return _selectProgramAsync(i16, j16);
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return TPGeneralError.FAILED;
        }
    }

    public int selectTrackAsync(int i16, long j16) {
        try {
            return _selectTrackAsync(i16, j16);
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return TPGeneralError.FAILED;
        }
    }

    public int setAudioFrameCallback(ITPNativePlayerAudioFrameCallback iTPNativePlayerAudioFrameCallback) {
        try {
            return _setAudioFrameCallback(iTPNativePlayerAudioFrameCallback);
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return TPGeneralError.FAILED;
        }
    }

    public int setAudioMute(boolean z16) {
        try {
            return _setAudioMute(z16);
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return TPGeneralError.FAILED;
        }
    }

    public int setAudioNormalizeVolumeParams(String str) {
        try {
            return _setAudioNormalizeVolumeParams(str);
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return TPGeneralError.FAILED;
        }
    }

    public int setAudioVolume(float f16) {
        try {
            return _setAudioVolume(f16);
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return TPGeneralError.FAILED;
        }
    }

    public int setDataSource(String str) {
        try {
            return _setDataSource(str);
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return TPGeneralError.FAILED;
        }
    }

    public int setDemuxerCallback(ITPNativeDemuxerCallback iTPNativeDemuxerCallback) {
        try {
            return _setDemuxerCallback(iTPNativeDemuxerCallback);
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return TPGeneralError.FAILED;
        }
    }

    public int setEventRecordCallback(ITPNativePlayerEventRecordCallback iTPNativePlayerEventRecordCallback) {
        try {
            return _setEventRecordCallback(iTPNativePlayerEventRecordCallback);
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return TPGeneralError.FAILED;
        }
    }

    public void setInitConfig(TPNativePlayerInitConfig tPNativePlayerInitConfig) {
        try {
            _resetInitConfig();
            HashMap<Integer, Integer> intMap = tPNativePlayerInitConfig.getIntMap();
            HashMap<Integer, String> stringMap = tPNativePlayerInitConfig.getStringMap();
            HashMap<Integer, Long> longMap = tPNativePlayerInitConfig.getLongMap();
            HashMap<Integer, Float> floatMap = tPNativePlayerInitConfig.getFloatMap();
            HashMap<Integer, Boolean> boolMap = tPNativePlayerInitConfig.getBoolMap();
            HashMap<Integer, Vector<Integer>> queueIntMap = tPNativePlayerInitConfig.getQueueIntMap();
            HashMap<Integer, Object> objectMap = tPNativePlayerInitConfig.getObjectMap();
            for (Map.Entry<Integer, Integer> entry : intMap.entrySet()) {
                _setInitConfigInt(entry.getKey().intValue(), entry.getValue().intValue());
            }
            for (Map.Entry<Integer, String> entry2 : stringMap.entrySet()) {
                _setInitConfigString(entry2.getKey().intValue(), entry2.getValue());
            }
            for (Map.Entry<Integer, Long> entry3 : longMap.entrySet()) {
                _setInitConfigLong(entry3.getKey().intValue(), entry3.getValue().longValue());
            }
            for (Map.Entry<Integer, Float> entry4 : floatMap.entrySet()) {
                _setInitConfigFloat(entry4.getKey().intValue(), entry4.getValue().floatValue());
            }
            for (Map.Entry<Integer, Boolean> entry5 : boolMap.entrySet()) {
                _setInitConfigBool(entry5.getKey().intValue(), entry5.getValue().booleanValue());
            }
            for (Map.Entry<Integer, Object> entry6 : objectMap.entrySet()) {
                _setInitConfigObject(entry6.getKey().intValue(), entry6.getValue());
            }
            for (Map.Entry<Integer, Vector<Integer>> entry7 : queueIntMap.entrySet()) {
                Vector<Integer> value = entry7.getValue();
                if (value != null) {
                    Iterator<Integer> it = value.iterator();
                    while (it.hasNext()) {
                        _addInitConfigQueueInt(entry7.getKey().intValue(), it.next().intValue());
                    }
                }
            }
            for (Map.Entry<Integer, Vector<String>> entry8 : tPNativePlayerInitConfig.getQueueStringMap().entrySet()) {
                Vector<String> value2 = entry8.getValue();
                if (value2 != null) {
                    Iterator<String> it5 = value2.iterator();
                    while (it5.hasNext()) {
                        _addInitConfigQueueString(entry8.getKey().intValue(), it5.next());
                    }
                }
            }
            _applyInitConfig();
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
        }
    }

    public int setLoopback(boolean z16, long j16, long j17) {
        try {
            return _setLoopback(z16, j16, j17);
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return TPGeneralError.FAILED;
        }
    }

    public int setMessageCallback(ITPNativePlayerMessageCallback iTPNativePlayerMessageCallback) {
        try {
            return _setMessageCallback(iTPNativePlayerMessageCallback);
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return TPGeneralError.FAILED;
        }
    }

    public int setOptionLong(int i16, long j16, long j17) {
        try {
            return _setOptionLong(i16, j16, j17);
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return TPGeneralError.FAILED;
        }
    }

    public int setOptionObject(int i16, Object obj) {
        try {
            return _setOptionObject(i16, obj);
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return TPGeneralError.FAILED;
        }
    }

    public int setPlaySharpenSwitch() {
        try {
            return _setPlaySharpenSwitch();
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return TPGeneralError.FAILED;
        }
    }

    public int setPlaybackRate(float f16) {
        try {
            return _setPlaybackRate(f16);
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return TPGeneralError.FAILED;
        }
    }

    public int setPostProcessFrameCallback(ITPNativePlayerPostProcessFrameCallback iTPNativePlayerPostProcessFrameCallback) {
        try {
            return _setPostProcessFrameCallback(iTPNativePlayerPostProcessFrameCallback);
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return TPGeneralError.FAILED;
        }
    }

    public int setSubtitleFrameCallback(ITPNativePlayerSubtitleFrameCallback iTPNativePlayerSubtitleFrameCallback) {
        try {
            return _setSubtitleFrameCallback(iTPNativePlayerSubtitleFrameCallback);
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return TPGeneralError.FAILED;
        }
    }

    public int setVideoFrameCallback(ITPNativePlayerVideoFrameCallback iTPNativePlayerVideoFrameCallback) {
        try {
            return _setVideoFrameCallback(iTPNativePlayerVideoFrameCallback);
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return TPGeneralError.FAILED;
        }
    }

    public int setVideoSurface(Surface surface) {
        try {
            return _setVideoSurface(surface);
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return TPGeneralError.FAILED;
        }
    }

    public int setVideoSurfaceWithType(Surface surface, int i16) {
        try {
            return _setVideoSurfaceWithType(surface, i16);
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return TPGeneralError.FAILED;
        }
    }

    public int start() {
        try {
            return _start();
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return TPGeneralError.FAILED;
        }
    }

    public int stop() {
        try {
            return _stop();
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return TPGeneralError.FAILED;
        }
    }

    @Deprecated
    public int switchDefinitionAsync(String str, long j16) {
        return switchDefinitionAsync(str, 0, j16);
    }

    public int switchHdrModeWithSurface(Surface surface, int i16, int i17) {
        try {
            return _switchHdrModeWithSurface(surface, i16, i17);
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return TPGeneralError.FAILED;
        }
    }

    public int switchDefinitionAsync(String str, int i16, long j16) {
        try {
            return _switchDefinitionAsync(str, i16, j16);
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return TPGeneralError.FAILED;
        }
    }

    public int addAudioTrackSource(String str, String str2, Map<String, String> map) {
        try {
            return _addAudioTrackSourceWithHttpHeader(str, str2, TPNativePlayerUtils.tpMapStringToStringArray(map));
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return TPGeneralError.FAILED;
        }
    }

    public int addSubtitleTrackSource(String str, String str2, Map<String, String> map) {
        try {
            return _addSubtitleTrackSourceWithHttpHeader(str, str2, TPNativePlayerUtils.tpMapStringToStringArray(map));
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return TPGeneralError.FAILED;
        }
    }

    public int setDataSource(String str, Map<String, String> map) {
        try {
            return _setDataSourceWithHttpHeader(str, TPNativePlayerUtils.tpMapStringToStringArray(map));
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return TPGeneralError.FAILED;
        }
    }

    public int switchDefinitionAsync(String str, Map<String, String> map, int i16, long j16) {
        try {
            return _switchDefinitionAsyncWithHttpHeader(str, TPNativePlayerUtils.tpMapStringToStringArray(map), i16, j16);
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return TPGeneralError.FAILED;
        }
    }

    public int setDataSource(int i16, long j16, long j17) {
        try {
            return _setDataSourceFd(i16, j16, j17);
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return TPGeneralError.FAILED;
        }
    }
}
