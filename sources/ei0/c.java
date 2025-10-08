package ei0;

import com.tencent.trtc.TRTCCloudDef;
import com.tencent.trtc.TRTCCloudListener;
import java.util.Iterator;

/* loaded from: classes14.dex */
public final class c implements TRTCCloudListener.TRTCAudioFrameListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v0 f221386a;

    public c(v0 v0Var) {
        this.f221386a = v0Var;
    }

    @Override // com.tencent.trtc.TRTCCloudListener.TRTCAudioFrameListener
    public void onCapturedAudioFrame(TRTCCloudDef.TRTCAudioFrame tRTCAudioFrame) {
        Iterator it = this.f221386a.f221496p1.iterator();
        while (it.hasNext()) {
            ((r82.g0) ((l1) it.next())).onCapturedAudioFrame(tRTCAudioFrame);
        }
    }

    @Override // com.tencent.trtc.TRTCCloudListener.TRTCAudioFrameListener
    public void onLocalProcessedAudioFrame(TRTCCloudDef.TRTCAudioFrame tRTCAudioFrame) {
        Iterator it = this.f221386a.f221496p1.iterator();
        while (it.hasNext()) {
            ((r82.g0) ((l1) it.next())).onLocalProcessedAudioFrame(tRTCAudioFrame);
        }
    }

    @Override // com.tencent.trtc.TRTCCloudListener.TRTCAudioFrameListener
    public void onMixedAllAudioFrame(TRTCCloudDef.TRTCAudioFrame tRTCAudioFrame) {
        Iterator it = this.f221386a.f221496p1.iterator();
        while (it.hasNext()) {
            ((l1) it.next()).getClass();
        }
    }

    @Override // com.tencent.trtc.TRTCCloudListener.TRTCAudioFrameListener
    public void onMixedPlayAudioFrame(TRTCCloudDef.TRTCAudioFrame tRTCAudioFrame) {
        Iterator it = this.f221386a.f221496p1.iterator();
        while (it.hasNext()) {
            ((l1) it.next()).getClass();
        }
    }

    @Override // com.tencent.trtc.TRTCCloudListener.TRTCAudioFrameListener
    public void onRemoteUserAudioFrame(TRTCCloudDef.TRTCAudioFrame tRTCAudioFrame, String str) {
        Iterator it = this.f221386a.f221496p1.iterator();
        while (it.hasNext()) {
            ((r82.g0) ((l1) it.next())).onRemoteUserAudioFrame(tRTCAudioFrame, str);
        }
    }

    @Override // com.tencent.trtc.TRTCCloudListener.TRTCAudioFrameListener
    public void onVoiceEarMonitorAudioFrame(TRTCCloudDef.TRTCAudioFrame tRTCAudioFrame) {
        Iterator it = this.f221386a.f221496p1.iterator();
        while (it.hasNext()) {
            ((r82.g0) ((l1) it.next())).onVoiceEarMonitorAudioFrame(tRTCAudioFrame);
        }
    }
}
