package t42;

/* loaded from: classes2.dex */
public final class d1 extends h42.d {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f1 f360846g;

    public d1(f1 f1Var) {
        this.f360846g = f1Var;
    }

    @Override // h42.d
    public void n0(h42.a ev5) {
        kotlin.jvm.internal.o.g(ev5, "ev");
        if (ev5 instanceof g42.f) {
            g42.f fVar = (g42.f) ev5;
            long j16 = fVar.f236022j;
            f1 f1Var = this.f360846g;
            if (j16 == f1Var.f12657f) {
                int i16 = fVar.f236016d;
                if (i16 == 11) {
                    com.tencent.mm.sdk.platformtools.m2.j(f1Var.f360899v, "pauseCountdown", null);
                    f1Var.C = true;
                } else if (i16 == 1) {
                    com.tencent.mm.sdk.platformtools.m2.j(f1Var.f360899v, "resumeCountdown", null);
                    f1Var.C = false;
                }
            }
        }
    }
}
