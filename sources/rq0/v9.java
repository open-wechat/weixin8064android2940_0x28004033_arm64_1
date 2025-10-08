package rq0;

/* loaded from: classes6.dex */
public final class v9 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ ho0.o0 f348435d;

    /* renamed from: e */
    public final /* synthetic */ la f348436e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v9(ho0.o0 o0Var, la laVar) {
        super(1);
        this.f348435d = o0Var;
        this.f348436e = laVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("SubtitleRecommendedUseUIC", "asrAudioRemoteCheck: cancel ", null);
        ho0.o0 o0Var = this.f348435d;
        o0Var.c();
        kotlinx.coroutines.y0.e(o0Var.f263578j, null, 1, null);
        do0.m.a().m();
        this.f348436e.T3();
        return oh5.f0.f319900a;
    }
}
