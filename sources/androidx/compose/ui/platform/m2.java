package androidx.compose.ui.platform;

/* loaded from: classes12.dex */
public abstract class m2 {

    /* renamed from: a */
    public static final j1.g3 f6316a = j1.n1.c(u1.f6428d);

    /* renamed from: b */
    public static final j1.g3 f6317b = j1.n1.c(v1.f6438d);

    /* renamed from: c */
    public static final j1.g3 f6318c = j1.n1.c(w1.f6476d);

    /* renamed from: d */
    public static final j1.g3 f6319d = j1.n1.c(x1.f6502d);

    /* renamed from: e */
    public static final j1.g3 f6320e = j1.n1.c(y1.f6513d);

    /* renamed from: f */
    public static final j1.g3 f6321f = j1.n1.c(z1.f6524d);

    /* renamed from: g */
    public static final j1.g3 f6322g = j1.n1.c(b2.f6198d);

    /* renamed from: h */
    public static final j1.g3 f6323h = j1.n1.c(a2.f6192d);

    /* renamed from: i */
    public static final j1.g3 f6324i = j1.n1.c(c2.f6213d);

    /* renamed from: j */
    public static final j1.g3 f6325j = j1.n1.c(d2.f6219d);

    /* renamed from: k */
    public static final j1.g3 f6326k = j1.n1.c(e2.f6233d);

    /* renamed from: l */
    public static final j1.g3 f6327l = j1.n1.c(g2.f6246d);

    /* renamed from: m */
    public static final j1.g3 f6328m = j1.n1.c(h2.f6257d);

    /* renamed from: n */
    public static final j1.g3 f6329n = j1.n1.c(i2.f6274d);

    /* renamed from: o */
    public static final j1.g3 f6330o = j1.n1.c(j2.f6282d);

    /* renamed from: p */
    public static final j1.g3 f6331p = j1.n1.c(k2.f6289d);

    /* renamed from: q */
    public static final j1.g3 f6332q = j1.n1.c(f2.f6242d);

    public static final void a(q2.r1 owner, f4 uriHandler, di5.p content, j1.o oVar, int i16) {
        int i17;
        kotlin.jvm.internal.o.g(owner, "owner");
        kotlin.jvm.internal.o.g(uriHandler, "uriHandler");
        kotlin.jvm.internal.o.g(content, "content");
        Object obj = j1.e1.f275590a;
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(874662829);
        if ((i16 & 14) == 0) {
            i17 = (y0Var.e(owner) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i16 & 112) == 0) {
            i17 |= y0Var.e(uriHandler) ? 32 : 16;
        }
        if ((i16 & y61.h.CTRL_INDEX) == 0) {
            i17 |= y0Var.e(content) ? 256 : 128;
        }
        if ((i17 & 731) == 146 && y0Var.v()) {
            y0Var.O();
        } else {
            j1.h3 h3VarB = f6316a.b(owner.getAccessibilityManager());
            j1.h3 h3VarB2 = f6317b.b(owner.getAutofill());
            j1.h3 h3VarB3 = f6318c.b(owner.getAutofillTree());
            j1.h3 h3VarB4 = f6319d.b(owner.getClipboardManager());
            j1.h3 h3VarB5 = f6320e.b(owner.getCom.google.android.gms.common.internal.Constants.PARAM_DENSITY java.lang.String());
            j1.h3 h3VarB6 = f6321f.b(owner.getFocusManager());
            j1.g3 g3Var = f6322g;
            b3.f fontLoader = owner.getFontLoader();
            g3Var.getClass();
            j1.h3 h3Var = new j1.h3(g3Var, fontLoader, false);
            j1.g3 g3Var2 = f6323h;
            b3.g fontFamilyResolver = owner.getFontFamilyResolver();
            g3Var2.getClass();
            j1.n1.a(new j1.h3[]{h3VarB, h3VarB2, h3VarB3, h3VarB4, h3VarB5, h3VarB6, h3Var, new j1.h3(g3Var2, fontFamilyResolver, false), f6324i.b(owner.getHapticFeedBack()), f6325j.b(owner.getInputModeManager()), f6326k.b(owner.getLayoutDirection()), f6327l.b(owner.getTextInputService()), f6328m.b(owner.getTextToolbar()), f6329n.b(uriHandler), f6330o.b(owner.getViewConfiguration()), f6331p.b(owner.getWindowInfo()), f6332q.b(owner.getPointerIconService())}, content, y0Var, ((i17 >> 3) & 112) | 8);
        }
        j1.e4 e4VarQ = y0Var.q();
        if (e4VarQ == null) {
            return;
        }
        ((j1.k3) e4VarQ).f275697d = new l2(owner, uriHandler, content, i16);
    }

    public static final Void b(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }
}
