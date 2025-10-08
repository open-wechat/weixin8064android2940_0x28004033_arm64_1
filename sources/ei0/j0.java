package ei0;

import com.tencent.trtc.TRTCCloudDef;

/* loaded from: classes3.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f221442d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(v0 v0Var) {
        super(4);
        this.f221442d = v0Var;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        byte[] audioBuffer = (byte[]) obj;
        int iIntValue = ((Number) obj2).intValue();
        int iIntValue2 = ((Number) obj3).intValue();
        long jLongValue = ((Number) obj4).longValue();
        kotlin.jvm.internal.o.g(audioBuffer, "audioBuffer");
        v0 v0Var = this.f221442d;
        v0Var.getClass();
        TRTCCloudDef.TRTCAudioFrame tRTCAudioFrame = new TRTCCloudDef.TRTCAudioFrame();
        tRTCAudioFrame.data = audioBuffer;
        tRTCAudioFrame.sampleRate = iIntValue;
        tRTCAudioFrame.channel = iIntValue2;
        tRTCAudioFrame.timestamp = jLongValue;
        v0Var.R().mixExternalAudioFrame(tRTCAudioFrame);
        return oh5.f0.f319900a;
    }
}
