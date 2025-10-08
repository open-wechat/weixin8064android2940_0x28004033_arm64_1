package y62;

import android.view.MotionEvent;

/* loaded from: classes9.dex */
public final class eq implements s65.l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ er f430549a;

    public eq(er erVar) {
        this.f430549a = erVar;
    }

    @Override // s65.l3
    public void a(MotionEvent ev5) {
        kotlin.jvm.internal.o.g(ev5, "ev");
    }

    @Override // s65.l3
    public boolean b(int i16, MotionEvent event, boolean z16) {
        kotlin.jvm.internal.o.g(event, "event");
        if (event.getAction() == 0) {
            String str = er.V;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePromoteBannerController", "bannerRv action down", null);
            kotlinx.coroutines.q2 q2Var = this.f430549a.B;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
        }
        return z16;
    }
}
