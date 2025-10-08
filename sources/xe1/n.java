package xe1;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.xweb.WebView;
import com.tencent.xweb.z2;
import iw1.d0;
import iw1.e0;

/* loaded from: classes6.dex */
public final class n {

    /* renamed from: b */
    public static Boolean f422850b;

    /* renamed from: c */
    public static Boolean f422851c;

    /* renamed from: d */
    public static Boolean f422852d;

    /* renamed from: k */
    public static Boolean f422859k;

    /* renamed from: l */
    public static Boolean f422860l;

    /* renamed from: a */
    public static final n f422849a = new n();

    /* renamed from: e */
    public static final oh5.g f422853e = oh5.h.a(h.f422843d);

    /* renamed from: f */
    public static final oh5.g f422854f = oh5.h.a(k.f422846d);

    /* renamed from: g */
    public static final oh5.g f422855g = oh5.h.a(g.f422842d);

    /* renamed from: h */
    public static final oh5.g f422856h = oh5.h.a(j.f422845d);

    /* renamed from: i */
    public static final oh5.g f422857i = oh5.h.a(f.f422841d);

    /* renamed from: j */
    public static final oh5.g f422858j = oh5.h.a(i.f422844d);

    /* renamed from: m */
    public static final boolean f422861m = true;

    /* renamed from: n */
    public static final oh5.g f422862n = oh5.h.a(m.f422848d);

    /* renamed from: o */
    public static final oh5.g f422863o = oh5.h.a(l.f422847d);

    public static final boolean d() {
        Boolean bool = f422852d;
        if (bool != null) {
            kotlin.jvm.internal.o.d(bool);
            return bool.booleanValue();
        }
        boolean zM = z2.m();
        boolean zK0 = WebView.K0();
        m2.j("MicroMsg.AppBrand.SameLayer.XWebABTests", "useXWebMap: " + zM + ", " + zK0, null);
        Boolean boolValueOf = Boolean.valueOf(zM && zK0);
        f422852d = boolValueOf;
        kotlin.jvm.internal.o.d(boolValueOf);
        return boolValueOf.booleanValue();
    }

    public static final boolean e() {
        Boolean bool = f422860l;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z16 = false;
        boolean z17 = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_android_wxa_use_xweb_voip, 0) == 1;
        boolean zM = z2.m();
        boolean zK0 = WebView.K0();
        m2.j("MicroMsg.AppBrand.SameLayer.XWebABTests", "useXWebVoipRoom: " + z17 + ", " + zM + ", " + zK0, null);
        if (z17 && zM && zK0) {
            z16 = true;
        }
        Boolean boolValueOf = Boolean.valueOf(z16);
        f422860l = boolValueOf;
        kotlin.jvm.internal.o.d(boolValueOf);
        return boolValueOf.booleanValue();
    }

    public static final boolean f() {
        Boolean bool = f422859k;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z16 = false;
        boolean z17 = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_android_wxa_use_xweb_webgl_canvas, 0) == 1;
        boolean zM = z2.m();
        boolean zK0 = WebView.K0();
        m2.j("MicroMsg.AppBrand.SameLayer.XWebABTests", "useXWebWebGLCanvas: " + z17 + ", " + zM + ", " + zK0, null);
        if (z17 && zM && zK0) {
            z16 = true;
        }
        Boolean boolValueOf = Boolean.valueOf(z16);
        f422859k = boolValueOf;
        kotlin.jvm.internal.o.d(boolValueOf);
        return boolValueOf.booleanValue();
    }

    public static final boolean g() {
        String str = z.f182616a;
        Boolean bool = f422851c;
        if (bool != null) {
            kotlin.jvm.internal.o.d(bool);
            return bool.booleanValue();
        }
        f422851c = Boolean.valueOf(((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_android_wxa_canvas_to_temp_file_path_use_new, 0) == 1);
        m2.j("MicroMsg.AppBrand.SameLayer.XWebABTests", "useNewXWebCanvasToTFP:" + f422851c, null);
        Boolean bool2 = f422851c;
        kotlin.jvm.internal.o.d(bool2);
        return bool2.booleanValue();
    }

    public static final boolean h() {
        String str = z.f182616a;
        Boolean bool = f422850b;
        if (bool != null) {
            kotlin.jvm.internal.o.d(bool);
            return bool.booleanValue();
        }
        f422850b = Boolean.TRUE;
        m2.j("MicroMsg.AppBrand.SameLayer.XWebABTests", "useXWebCanvasRaf:" + f422850b, null);
        Boolean bool2 = f422850b;
        kotlin.jvm.internal.o.d(bool2);
        return bool2.booleanValue();
    }

    public final boolean a() {
        return ((Boolean) ((oh5.n) f422857i).getValue()).booleanValue();
    }

    public final boolean b() {
        return ((Boolean) ((oh5.n) f422855g).getValue()).booleanValue();
    }

    public final boolean c() {
        return ((Boolean) ((oh5.n) f422853e).getValue()).booleanValue();
    }
}
