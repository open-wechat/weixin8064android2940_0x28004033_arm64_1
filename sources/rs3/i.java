package rs3;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.d0;
import iw1.e0;
import rd5.t0;

/* loaded from: classes4.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    public static w65.d f349219a;

    /* renamed from: b, reason: collision with root package name */
    public static boolean f349220b;

    public static boolean a() {
        try {
            return ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_ad_landingpage_halfscreen_anim_notify, 1) > 0;
        } catch (Throwable th6) {
            m2.e("AdHalfScreenLandingPageState", "isNotifyHalfScreenHeightChange, exp=" + th6.toString(), null);
            return true;
        }
    }

    public static void b(boolean z16, boolean z17) {
        boolean zA = a();
        StringBuilder sb6 = new StringBuilder("onHalfScreenAnimationChange, isOpen=");
        sb6.append(z16);
        sb6.append(", isAnimBegin=");
        sb6.append(z17);
        sb6.append(", notify=");
        sb6.append(zA);
        sb6.append(", listener=");
        w65.d dVar = f349219a;
        sb6.append(dVar == null ? "null" : Integer.valueOf(dVar.hashCode()));
        m2.j("AdHalfScreenLandingPageState", sb6.toString(), null);
        if (!zA || f349219a == null) {
            return;
        }
        ((t0) t0.f344539d).B(new h(z16, z17));
    }

    public static void c(float f16) {
        boolean zA = a();
        StringBuilder sb6 = new StringBuilder("onHalfScreenHeightChange, percent=");
        sb6.append(f16);
        sb6.append(", notify=");
        sb6.append(zA);
        sb6.append(", listener=");
        w65.d dVar = f349219a;
        sb6.append(dVar == null ? "null" : Integer.valueOf(dVar.hashCode()));
        m2.j("AdHalfScreenLandingPageState", sb6.toString(), null);
        ((t0) t0.f344539d).B(new g(zA, f16));
    }

    public static void d(boolean z16) {
        m2.j("AdHalfScreenLandingPageState", "setHalfScreenLandingPageShowState:" + z16, null);
        f349220b = z16;
        if (z16) {
            return;
        }
        e(null);
    }

    public static void e(w65.d dVar) {
        StringBuilder sb6 = new StringBuilder("setHalfStateChangeListener:");
        sb6.append(dVar == null ? "null" : Integer.valueOf(dVar.hashCode()));
        m2.j("AdHalfScreenLandingPageState", sb6.toString(), null);
        f349219a = dVar;
    }
}
