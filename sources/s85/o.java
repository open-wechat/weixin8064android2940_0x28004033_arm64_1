package s85;

import com.tencent.mm.autogen.mmdata.rpt.VoipButtonStatusStruct;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f353935d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(p0 p0Var) {
        super(0);
        this.f353935d = p0Var;
    }

    @Override // di5.a
    public Object invoke() {
        rd4.a aVar;
        m2.j("MicroMsg.VoIPMP.CoreV2", "flipCamera", null);
        p0 p0Var = this.f353935d;
        if (p0Var.A0()) {
            if (p0Var.D0()) {
                p0Var.y0();
            } else {
                b95.g0 g0Var = p0Var.f353948h.f1927f;
                int i16 = (g0Var == null || (aVar = g0Var.f13581f) == null) ? false : aVar.f344459a ? 9 : 10;
                long j16 = p0Var.f353964x;
                long j17 = p0Var.f353965y;
                long j18 = p0Var.f353942b.f210766d;
                boolean z16 = p0Var.f353966z;
                long j19 = p0Var.f353963w;
                VoipButtonStatusStruct voipButtonStatusStruct = new VoipButtonStatusStruct();
                voipButtonStatusStruct.f58780d = j16;
                voipButtonStatusStruct.f58781e = j17;
                voipButtonStatusStruct.f58782f = j18 == 0 ? 1L : 2L;
                voipButtonStatusStruct.p(String.valueOf(i16));
                voipButtonStatusStruct.f58783g = z16 ? 1L : 2L;
                voipButtonStatusStruct.f58786j = j19;
                voipButtonStatusStruct.f58785i = System.currentTimeMillis();
                voipButtonStatusStruct.q("");
                voipButtonStatusStruct.k();
            }
        }
        p0Var.F0();
        return oh5.f0.f319900a;
    }
}
