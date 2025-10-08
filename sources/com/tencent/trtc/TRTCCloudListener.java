package com.tencent.trtc;

import android.graphics.Bitmap;
import android.os.Bundle;
import com.tencent.trtc.TRTCCloudDef;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public abstract class TRTCCloudListener {

    public interface TRTCAudioFrameListener {
        void onCapturedAudioFrame(TRTCCloudDef.TRTCAudioFrame tRTCAudioFrame);

        void onLocalProcessedAudioFrame(TRTCCloudDef.TRTCAudioFrame tRTCAudioFrame);

        void onMixedAllAudioFrame(TRTCCloudDef.TRTCAudioFrame tRTCAudioFrame);

        void onMixedPlayAudioFrame(TRTCCloudDef.TRTCAudioFrame tRTCAudioFrame);

        void onRemoteUserAudioFrame(TRTCCloudDef.TRTCAudioFrame tRTCAudioFrame, String str);

        void onVoiceEarMonitorAudioFrame(TRTCCloudDef.TRTCAudioFrame tRTCAudioFrame);
    }

    /* loaded from: classes3.dex */
    public static abstract class TRTCLogListener {
        public abstract void onLog(String str, int i16, String str2);
    }

    public interface TRTCSnapshotListener {
        void onSnapshotComplete(Bitmap bitmap);
    }

    public interface TRTCVideoFrameListener {
        void onGLContextCreated();

        void onGLContextDestory();

        int onProcessVideoFrame(TRTCCloudDef.TRTCVideoFrame tRTCVideoFrame, TRTCCloudDef.TRTCVideoFrame tRTCVideoFrame2);
    }

    public interface TRTCVideoRenderListener {
        void onRenderVideoFrame(String str, int i16, TRTCCloudDef.TRTCVideoFrame tRTCVideoFrame);
    }

    @Deprecated
    public void onAudioEffectFinished(int i16, int i17) {
    }

    public void onAudioRouteChanged(int i16, int i17) {
    }

    public void onCameraDidReady() {
    }

    public void onCdnStreamStateChanged(String str, int i16, int i17, String str2, Bundle bundle) {
    }

    public void onConnectOtherRoom(String str, int i16, String str2) {
    }

    public void onConnectionLost() {
    }

    public void onConnectionRecovery() {
    }

    public void onDisConnectOtherRoom(int i16, String str) {
    }

    public void onEnterRoom(long j16) {
    }

    public void onError(int i16, String str, Bundle bundle) {
    }

    public void onExitRoom(int i16) {
    }

    public void onFirstAudioFrame(String str) {
    }

    public void onFirstVideoFrame(String str, int i16, int i17, int i18) {
    }

    public void onLocalRecordBegin(int i16, String str) {
    }

    public void onLocalRecordComplete(int i16, String str) {
    }

    public void onLocalRecordFragment(String str) {
    }

    public void onLocalRecording(long j16, String str) {
    }

    public void onMicDidReady() {
    }

    public void onMissCustomCmdMsg(String str, int i16, int i17, int i18) {
    }

    public void onNetworkQuality(TRTCCloudDef.TRTCQuality tRTCQuality, ArrayList<TRTCCloudDef.TRTCQuality> arrayList) {
    }

    public void onRecvCustomCmdMsg(String str, int i16, int i17, byte[] bArr) {
    }

    public void onRecvSEIMsg(String str, byte[] bArr) {
    }

    public void onRemoteAudioStatusUpdated(String str, int i16, int i17, Bundle bundle) {
    }

    public void onRemoteUserEnterRoom(String str) {
    }

    public void onRemoteUserLeaveRoom(String str, int i16) {
    }

    public void onRemoteVideoStatusUpdated(String str, int i16, int i17, int i18, Bundle bundle) {
    }

    public void onScreenCapturePaused() {
    }

    public void onScreenCaptureResumed() {
    }

    public void onScreenCaptureStarted() {
    }

    public void onScreenCaptureStopped(int i16) {
    }

    public void onSendFirstLocalAudioFrame() {
    }

    public void onSendFirstLocalVideoFrame(int i16) {
    }

    public void onSetMixTranscodingConfig(int i16, String str) {
    }

    public void onSpeedTest(TRTCCloudDef.TRTCSpeedTestResult tRTCSpeedTestResult, int i16, int i17) {
    }

    public void onSpeedTestResult(TRTCCloudDef.TRTCSpeedTestResult tRTCSpeedTestResult) {
    }

    public void onStartPublishCDNStream(int i16, String str) {
    }

    public void onStartPublishMediaStream(String str, int i16, String str2, Bundle bundle) {
    }

    public void onStartPublishing(int i16, String str) {
    }

    public void onStatistics(TRTCStatistics tRTCStatistics) {
    }

    public void onStopPublishCDNStream(int i16, String str) {
    }

    public void onStopPublishMediaStream(String str, int i16, String str2, Bundle bundle) {
    }

    public void onStopPublishing(int i16, String str) {
    }

    public void onSwitchRole(int i16, String str) {
    }

    public void onSwitchRoom(int i16, String str) {
    }

    public void onTryToReconnect() {
    }

    public void onUpdateOtherRoomForwardMode(int i16, String str) {
    }

    public void onUpdatePublishMediaStream(String str, int i16, String str2, Bundle bundle) {
    }

    public void onUserAudioAvailable(String str, boolean z16) {
    }

    @Deprecated
    public void onUserEnter(String str) {
    }

    @Deprecated
    public void onUserExit(String str, int i16) {
    }

    public void onUserSubStreamAvailable(String str, boolean z16) {
    }

    public void onUserVideoAvailable(String str, boolean z16) {
    }

    public void onUserVideoSizeChanged(String str, int i16, int i17, int i18) {
    }

    public void onUserVoiceVolume(ArrayList<TRTCCloudDef.TRTCVolumeInfo> arrayList, int i16) {
    }

    public void onWarning(int i16, String str, Bundle bundle) {
    }
}
