package gu;

/* loaded from: classes4.dex */
public final class p1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g2 f255999d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(g2 g2Var) {
        super(0);
        this.f255999d = g2Var;
    }

    @Override // di5.a
    public Object invoke() {
        Boolean boolValueOf = Boolean.valueOf(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_flutter_check_surface_on_stop_or_pause, 1) == 1);
        boolean zBooleanValue = boolValueOf.booleanValue();
        com.tencent.mm.sdk.platformtools.m2.j(this.f255999d.f255918d, "checkSurfaceOnStopOrPause " + zBooleanValue, null);
        return boolValueOf;
    }
}
