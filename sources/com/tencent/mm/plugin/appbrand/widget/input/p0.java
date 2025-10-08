package com.tencent.mm.plugin.appbrand.widget.input;

import android.app.Activity;
import android.os.Looper;
import android.text.Editable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.EditText;
import com.tencent.mm.plugin.appbrand.ui.ma;
import com.tencent.mm.pointers.PBool;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public abstract class p0 implements o4 {

    /* renamed from: e */
    public volatile n0 f86332e;

    /* renamed from: f */
    public volatile m0 f86333f;

    /* renamed from: n */
    public ge1.f f86338n;

    /* renamed from: o */
    public WeakReference f86339o;

    /* renamed from: p */
    public int f86340p;

    /* renamed from: q */
    public d4 f86341q;

    /* renamed from: r */
    public t3 f86342r;

    /* renamed from: s */
    public n2 f86343s;

    /* renamed from: t */
    public long f86344t;

    /* renamed from: w */
    public int f86347w;

    /* renamed from: x */
    public int f86348x;

    /* renamed from: d */
    public u4 f86331d = null;

    /* renamed from: g */
    public final View.OnFocusChangeListener f86334g = new e0(this);

    /* renamed from: h */
    public int f86335h = -1;

    /* renamed from: i */
    public int f86336i = -1;

    /* renamed from: m */
    public o0 f86337m = null;

    /* renamed from: u */
    public final a45.e f86345u = new f0(this);

    /* renamed from: v */
    public final Runnable f86346v = new g0(this);

    /* renamed from: y */
    public final de1.b f86349y = new de1.b();

    /* renamed from: z */
    public boolean f86350z = false;
    public final Runnable A = new h0(this);
    public final com.tencent.mm.sdk.platformtools.q3 B = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
    public final p3 C = new w(this);
    public final n3 D = new x(this);
    public final q3 E = new y(this);
    public final o3 F = new a0(this);

    public static void j(p0 p0Var) {
        boolean z16 = p0Var.f86337m == o0.CONFIRM_KEYBOARD_CLICKED && l5.c(p0Var.f86338n.A);
        if (!z16) {
            if (p0Var.n() != null) {
                p0Var.f86342r.m(p0Var.F);
                p0Var.f86342r.z();
            } else {
                WeakReference weakReference = p0Var.f86339o;
                if (weakReference != null) {
                    com.tencent.mm.plugin.appbrand.page.p5 p5Var = (com.tencent.mm.plugin.appbrand.page.p5) weakReference.get();
                    if (p5Var != null) {
                        w4 w4VarS0 = p5Var.S0();
                        if (w4VarS0 != null) {
                            w4VarS0.hideVKB();
                        }
                    }
                }
            }
            c1.b(p0Var.f86339o).c(p0Var.f86340p);
        }
        d4 d4Var = p0Var.f86341q;
        if (d4Var != null) {
            if (d4Var.hasFocus()) {
                p0Var.l(z16);
            }
            if (z16) {
                return;
            }
            d4 d4Var2 = p0Var.f86341q;
            View.OnFocusChangeListener onFocusChangeListener = p0Var.f86334g;
            if (onFocusChangeListener != null) {
                ((t0.n) d4Var2.f86140i).remove(onFocusChangeListener);
            } else {
                d4Var2.getClass();
            }
            t3 t3Var = p0Var.f86342r;
            if (t3Var != null && t3Var.f(p0Var.f86341q)) {
                p0Var.f86342r.m(p0Var.F);
                p0Var.f86342r.z();
            }
            p0Var.f86341q.setFocusable(false);
            p0Var.f86341q.setFocusableInTouchMode(false);
            if (p0Var.f86338n.T) {
                p0Var.f86342r.f(p0Var.f86341q);
                p0Var.z(p0Var.f86341q);
                p0Var.f86341q.n();
                p0Var.f86341q = null;
                ((HashSet) com.tencent.mm.plugin.appbrand.utils.s0.f85295a).remove(p0Var);
            }
        }
    }

    public final void A() {
        b.a(this.f86341q, this.f86338n);
        ge1.f fVar = this.f86338n;
        Integer num = fVar.f237713n;
        if (num == null) {
            fVar.f237713n = 140;
        } else if (num.intValue() <= 0) {
            this.f86338n.f237713n = Integer.MAX_VALUE;
        }
        u1 u1VarG = u1.g(this.f86341q);
        int iIntValue = this.f86338n.f237713n.intValue();
        u1VarG.f1004f = 0;
        u1VarG.f1003e = iIntValue;
        u1VarG.f999a = false;
        u1VarG.f1005g = com.tencent.mm.ui.tools.o3.MODE_CHINESE_AS_1;
        u1VarG.d(this.f86345u);
        this.f86341q.setPasswordMode(this.f86338n.S);
        if (l5.c(this.f86338n.f237718s)) {
            this.f86341q.setEnabled(false);
            this.f86341q.setFocusable(false);
            this.f86341q.setFocusableInTouchMode(false);
            this.f86341q.setClickable(false);
        } else {
            this.f86341q.setEnabled(true);
            this.f86341q.setClickable(true);
        }
        d4 d4Var = this.f86341q;
        if (d4Var instanceof z1) {
            if (this.f86338n.D != null) {
                ((z1) d4Var).setLineSpace(r1.intValue());
            }
            if (this.f86338n.E != null) {
                ((z1) this.f86341q).setLineHeight(r0.intValue());
            }
        }
    }

    public final void B() {
        d4 d4Var;
        if (this.f86338n.f237720u.booleanValue()) {
            n();
        }
        t3 t3Var = this.f86342r;
        if (t3Var == null || (d4Var = this.f86341q) == null) {
            return;
        }
        t3Var.f86419w = d4Var;
        t3Var.setComponentView(this.f86338n.G.booleanValue());
        this.f86342r.M();
        this.f86342r.setShowDoneButton(l5.c(this.f86338n.f237721v));
        t3 t3Var2 = this.f86342r;
        if (t3Var2 != null) {
            t3Var2.setOnSmileyChosenListener(this.C);
            this.f86342r.setOnDoneListener(this.D);
            this.f86342r.setOnVisibilityChangedListener(this.E);
        }
        if (ma.k(this.f86341q) && this.f86341q.hasFocus()) {
            this.f86342r.k(this.F);
            this.f86342r.I();
        }
    }

    public boolean C(d4 d4Var, ge1.f fVar) {
        WeakReference weakReference;
        o oVar;
        return (d4Var == null || (weakReference = this.f86339o) == null || weakReference.get() == null || (oVar = (o) ((com.tencent.mm.plugin.appbrand.page.p5) this.f86339o.get()).R0()) == null || !oVar.s(((com.tencent.mm.plugin.appbrand.page.p5) this.f86339o.get()).L, d4Var, fVar.f237701b.intValue(), fVar.f237702c.intValue(), fVar.f237704e.intValue(), fVar.f237703d.intValue())) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0056  */
    @Override // com.tencent.mm.plugin.appbrand.widget.input.o4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a() {
        /*
            r5 = this;
            com.tencent.mm.plugin.appbrand.widget.input.d4 r0 = r5.f86341q
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L56
            java.lang.ref.WeakReference r0 = r5.f86339o
            if (r0 == 0) goto L56
            java.lang.Object r0 = r0.get()
            if (r0 != 0) goto L11
            goto L56
        L11:
            com.tencent.mm.plugin.appbrand.widget.input.d4 r0 = r5.f86341q
            r0.n()
            java.lang.ref.WeakReference r0 = r5.f86339o
            java.lang.Object r0 = r0.get()
            com.tencent.mm.plugin.appbrand.page.p5 r0 = (com.tencent.mm.plugin.appbrand.page.p5) r0
            android.view.ViewGroup r0 = r0.R0()
            com.tencent.mm.plugin.appbrand.widget.input.o r0 = (com.tencent.mm.plugin.appbrand.widget.input.o) r0
            if (r0 != 0) goto L27
            goto L56
        L27:
            com.tencent.mm.plugin.appbrand.widget.input.d4 r3 = r5.f86341q
            boolean r3 = r3.hasFocus()
            if (r3 == 0) goto L42
            com.tencent.mm.plugin.appbrand.widget.input.n2 r3 = r5.f86343s
            r4 = 8
            if (r3 == 0) goto L38
            r3.setVisibility(r4)
        L38:
            r5.n()
            com.tencent.mm.plugin.appbrand.widget.input.t3 r3 = r5.f86342r
            if (r3 == 0) goto L42
            r3.setVisibility(r4)
        L42:
            com.tencent.mm.plugin.appbrand.widget.input.d4 r3 = r5.f86341q
            r0.p(r3)
            java.lang.ref.WeakReference r0 = r5.f86339o
            java.lang.Object r0 = r0.get()
            com.tencent.mm.plugin.appbrand.page.p5 r0 = (com.tencent.mm.plugin.appbrand.page.p5) r0
            com.tencent.mm.plugin.appbrand.widget.input.d4 r3 = r5.f86341q
            com.tencent.mm.plugin.appbrand.widget.input.q1.h(r0, r3)
            r0 = r1
            goto L57
        L56:
            r0 = r2
        L57:
            if (r0 == 0) goto L64
            r0 = 0
            r5.f86341q = r0
            java.util.Set r0 = com.tencent.mm.plugin.appbrand.utils.s0.f85295a
            java.util.HashSet r0 = (java.util.HashSet) r0
            r0.remove(r5)
            return r1
        L64:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.widget.input.p0.a():boolean");
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.o4
    public int b() {
        Integer num;
        ge1.f fVar = this.f86338n;
        if (fVar != null && (num = fVar.f237724y) != null) {
            return num.intValue();
        }
        d4 d4Var = this.f86341q;
        return (d4Var == null || !d4Var.e()) ? 0 : 5;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.o4
    public boolean c(int i16, int i17, boolean z16) {
        WeakReference weakReference;
        if (this.f86341q != null && (weakReference = this.f86339o) != null && weakReference.get() != null) {
            this.f86341q.performClick();
        }
        b.b(this.f86341q, i16, i17);
        t(false);
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.o4
    public Editable currentValue() {
        d4 d4Var = this.f86341q;
        if (d4Var == null) {
            return null;
        }
        return d4Var.getText();
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.o4
    public void d(String str, Integer num) {
        d4 d4Var = this.f86341q;
        if (d4Var == null) {
            return;
        }
        d4Var.u(str);
        Integer numValueOf = Integer.valueOf(num == null ? -1 : num.intValue());
        b.b(this.f86341q, numValueOf.intValue(), numValueOf.intValue());
        t(false);
        r();
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.o4
    public final int e() {
        return this.f86340p;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.o4
    public final void f(int i16) {
        m0 m0Var = this.f86333f;
        if (m0Var != null) {
            m51.r rVar = (m51.r) m0Var;
            rVar.getClass();
            try {
                com.tencent.mm.plugin.appbrand.page.p5 p5Var = (com.tencent.mm.plugin.appbrand.page.p5) rVar.f302653a.get();
                if (p5Var == null) {
                    return;
                }
                rVar.f302654b.J(e(), i16, p5Var);
                new com.tencent.mm.plugin.appbrand.jsapi.o1().x(i16, p5Var.c1(), p5Var, Integer.valueOf(e()));
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.o4
    public boolean g(com.tencent.mm.plugin.appbrand.page.p5 p5Var) {
        WeakReference weakReference;
        return (p5Var == null || (weakReference = this.f86339o) == null || p5Var != weakReference.get()) ? false : true;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.o4
    public View getInputPanel() {
        return this.f86342r;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.o4
    public EditText h() {
        return this.f86341q;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x004a  */
    @Override // com.tencent.mm.plugin.appbrand.widget.input.o4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean hideKeyboard() {
        /*
            r4 = this;
            com.tencent.mm.plugin.appbrand.widget.input.d4 r0 = r4.f86341q
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L20
            boolean r0 = r0.isFocused()
            if (r0 != 0) goto L1e
            com.tencent.mm.plugin.appbrand.widget.input.t3 r0 = r4.n()
            if (r0 == 0) goto L20
            com.tencent.mm.plugin.appbrand.widget.input.t3 r0 = r4.n()
            android.widget.EditText r0 = r0.getAttachedEditText()
            com.tencent.mm.plugin.appbrand.widget.input.d4 r3 = r4.f86341q
            if (r0 != r3) goto L20
        L1e:
            r0 = r1
            goto L21
        L20:
            r0 = r2
        L21:
            if (r0 != 0) goto L4a
            java.lang.ref.WeakReference r0 = r4.f86339o
            if (r0 == 0) goto L47
            java.lang.Object r0 = r0.get()
            if (r0 != 0) goto L2e
            goto L47
        L2e:
            java.lang.ref.WeakReference r0 = r4.f86339o
            java.lang.Object r0 = r0.get()
            com.tencent.mm.plugin.appbrand.page.p5 r0 = (com.tencent.mm.plugin.appbrand.page.p5) r0
            android.content.Context r0 = r0.getF139119d()
            boolean r3 = r0 instanceof android.app.Activity
            if (r3 == 0) goto L47
            android.app.Activity r0 = (android.app.Activity) r0
            android.view.View r0 = r0.getCurrentFocus()
            if (r0 == 0) goto L47
            r2 = r1
        L47:
            if (r2 == 0) goto L4a
            goto L55
        L4a:
            com.tencent.mm.plugin.appbrand.widget.input.t3 r0 = r4.n()
            if (r0 == 0) goto L55
            r2 = 8
            r0.setVisibility(r2)
        L55:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.widget.input.p0.hideKeyboard():boolean");
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.o4
    public boolean i() {
        ge1.f fVar = this.f86338n;
        return fVar != null && l5.c(fVar.B);
    }

    public boolean k(d4 d4Var, ge1.f fVar) {
        WeakReference weakReference;
        o oVar;
        return (d4Var == null || (weakReference = this.f86339o) == null || weakReference.get() == null || (oVar = (o) ((com.tencent.mm.plugin.appbrand.page.p5) this.f86339o.get()).R0()) == null || !oVar.m(((com.tencent.mm.plugin.appbrand.page.p5) this.f86339o.get()).L, d4Var, fVar.f237701b.intValue(), fVar.f237702c.intValue(), fVar.f237704e.intValue(), fVar.f237703d.intValue())) ? false : true;
    }

    public final void l(boolean z16) {
        String strB;
        String message;
        d4 d4Var = this.f86341q;
        if (d4Var == null) {
            return;
        }
        ge1.f fVar = this.f86338n;
        o0 o0Var = o0.CONFIRM_KEYBOARD_CLICKED;
        o0 o0Var2 = this.f86337m;
        boolean z17 = o0Var == o0Var2 || o0.CONFIRM_BAR_CLICKED == o0Var2;
        String string = d4Var.getText().toString();
        String str = fVar != null ? fVar.R : null;
        Map map = q1.f86370d;
        if (!"encrypt-text".equalsIgnoreCase(str)) {
            v(string, this.f86341q.getSelectionEnd(), z17, z16);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandInputInvokeHandler", "dispatchKeyboardComplete, do encrypt", null);
        try {
            message = null;
            strB = k4.b(o(), (com.tencent.mm.plugin.appbrand.jsapi.l) this.f86339o.get(), fVar);
        } catch (j4 e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandInputInvokeHandler", "dispatchKeyboardComplete, encrypt fail since %s", e16);
            strB = null;
            message = e16.getMessage();
        }
        w(string, this.f86341q.getSelectionEnd(), z17, z16, strB, message);
    }

    public final void m() {
        d4 d4Var;
        WeakReference weakReference = this.f86339o;
        com.tencent.mm.plugin.appbrand.page.p5 p5Var = weakReference == null ? null : (com.tencent.mm.plugin.appbrand.page.p5) weakReference.get();
        if (this.f86342r == null) {
            n();
        }
        Object[] objArr = new Object[3];
        boolean z16 = true;
        objArr[0] = Boolean.valueOf(this.f86341q == null);
        objArr[1] = Boolean.valueOf(p5Var == null);
        objArr[2] = Boolean.valueOf(this.f86342r == null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandInputInvokeHandler", "ensureInputFocusedWithSoftKeyboard, null==mInput[%b], null==page[%b], null==mSmileyPanel[%b]", objArr);
        if (p5Var == null || (d4Var = this.f86341q) == null || this.f86342r == null) {
            return;
        }
        Map map = q1.f86370d;
        zc1.k0.b(new n1(p5Var, d4Var));
        PBool pBool = new PBool();
        pBool.value = false;
        t tVar = new t(this, pBool);
        Activity activityA = mt4.a.a(p5Var.getF139119d());
        if (activityA != null && activityA.getCurrentFocus() != null) {
            View currentFocus = activityA.getCurrentFocus();
            boolean zIsActive = l5.b(currentFocus).isActive(currentFocus);
            View wrapperView = p5Var.L.getWrapperView();
            if (wrapperView == null || currentFocus == null) {
                z16 = false;
                if (zIsActive && z16) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandInputInvokeHandler", "ensureInputFocusedWithSoftKeyboard, servedConnecting && servedForWebView, delay checkForInput", null);
                    this.f86342r.setOnVisibilityChangedListener(new u(this, pBool, tVar));
                    rd5.u0 u0Var = rd5.t0.f344539d;
                    v vVar = new v(this, pBool, tVar);
                    rd5.t0 t0Var = (rd5.t0) u0Var;
                    t0Var.getClass();
                    t0Var.z(vVar, 100L, false);
                    return;
                }
            } else {
                ViewParent parent = currentFocus.getParent();
                while (wrapperView != parent) {
                    parent = parent.getParent();
                    if (parent == null) {
                        z16 = false;
                        break;
                    }
                }
                if (zIsActive) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandInputInvokeHandler", "ensureInputFocusedWithSoftKeyboard, servedConnecting && servedForWebView, delay checkForInput", null);
                    this.f86342r.setOnVisibilityChangedListener(new u(this, pBool, tVar));
                    rd5.u0 u0Var2 = rd5.t0.f344539d;
                    v vVar2 = new v(this, pBool, tVar);
                    rd5.t0 t0Var2 = (rd5.t0) u0Var2;
                    t0Var2.getClass();
                    t0Var2.z(vVar2, 100L, false);
                    return;
                }
            }
        }
        tVar.run();
    }

    public final t3 n() {
        com.tencent.mm.plugin.appbrand.page.p5 p5Var;
        t3 t3Var = this.f86342r;
        if (t3Var != null) {
            return t3Var;
        }
        WeakReference weakReference = this.f86339o;
        if (weakReference == null || (p5Var = (com.tencent.mm.plugin.appbrand.page.p5) weakReference.get()) == null) {
            return null;
        }
        t3 t3VarY = t3.y(p5Var.F);
        this.f86342r = t3VarY;
        return t3VarY;
    }

    public synchronized u4 o() {
        u4 u4Var;
        u4Var = this.f86331d;
        if (u4Var == null) {
            ge1.f fVar = this.f86338n;
            l lVar = new l(fVar != null ? fVar.R : null, this);
            this.f86331d = lVar;
            u4Var = lVar;
        }
        return u4Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void p() {
        /*
            r3 = this;
            com.tencent.mm.plugin.appbrand.widget.input.n2 r0 = r3.f86343s
            if (r0 == 0) goto L5
            goto L34
        L5:
            java.lang.ref.WeakReference r0 = r3.f86339o
            if (r0 == 0) goto L33
            java.lang.Object r0 = r0.get()
            com.tencent.mm.plugin.appbrand.page.p5 r0 = (com.tencent.mm.plugin.appbrand.page.p5) r0
            if (r0 != 0) goto L12
            goto L33
        L12:
            android.view.ViewGroup r1 = r0.F
            if (r1 == 0) goto L33
            java.util.WeakHashMap r2 = g4.o1.f235921a
            boolean r1 = g4.a1.b(r1)
            if (r1 != 0) goto L1f
            goto L33
        L1f:
            android.view.ViewGroup r0 = r0.F
            int r1 = com.tencent.mm.plugin.appbrand.widget.input.n2.f86289o
            android.view.View r0 = r0.getRootView()
            r1 = 2131297414(0x7f090486, float:1.8212772E38)
            android.view.View r0 = r0.findViewById(r1)
            com.tencent.mm.plugin.appbrand.widget.input.n2 r0 = (com.tencent.mm.plugin.appbrand.widget.input.n2) r0
            r3.f86343s = r0
            goto L34
        L33:
            r0 = 0
        L34:
            if (r0 == 0) goto L3d
            com.tencent.mm.plugin.appbrand.widget.input.n2 r0 = r3.f86343s
            r1 = 8
            r0.setVisibility(r1)
        L3d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.widget.input.p0.p():void");
    }

    public final void q(boolean z16) {
        int i16;
        com.tencent.mm.plugin.appbrand.page.p5 p5Var = (com.tencent.mm.plugin.appbrand.page.p5) this.f86339o.get();
        ViewGroup viewGroup = p5Var.F;
        WeakHashMap weakHashMap = g4.o1.f235921a;
        if (g4.a1.b(viewGroup)) {
            t3 t3VarG = t3.G(p5Var.F, null, p5Var.d1());
            this.f86342r = t3VarG;
            t3VarG.setComponentView(this.f86338n.G.booleanValue());
            this.f86342r.M();
            if (this.f86338n.T) {
                t3 t3Var = this.f86342r;
                if (t3Var != null) {
                    t3Var.setOnSmileyChosenListener(this.C);
                    this.f86342r.setOnDoneListener(this.D);
                    this.f86342r.setOnVisibilityChangedListener(this.E);
                }
                p();
            }
            d4 d4Var = this.f86341q;
            View.OnFocusChangeListener onFocusChangeListener = this.f86334g;
            if (onFocusChangeListener != null) {
                ((t0.n) d4Var.f86140i).put(onFocusChangeListener, d4Var);
            } else {
                d4Var.getClass();
            }
            this.f86341q.setOnKeyListener(new b0(this));
            if (this.f86338n.T) {
                com.tencent.mm.plugin.appbrand.page.p5 p5Var2 = (com.tencent.mm.plugin.appbrand.page.p5) this.f86339o.get();
                d4 d4Var2 = this.f86341q;
                Map map = q1.f86370d;
                if (p5Var2 != null) {
                    zc1.k0.b(new n1(p5Var2, d4Var2));
                }
            }
            this.f86342r.setCanSmileyInput(!this.f86338n.S && z16);
            ge1.f fVar = this.f86338n;
            ge1.c cVar = fVar.f237725z;
            ge1.c cVar2 = ge1.c.RETURN;
            ge1.c cVar3 = ge1.c.DONE;
            if (cVar == null) {
                if (!fVar.f237720u.booleanValue()) {
                    cVar2 = cVar3;
                }
                i16 = cVar2.f237696d;
            } else {
                if (!fVar.f237720u.booleanValue()) {
                    ge1.f fVar2 = this.f86338n;
                    if (cVar2 == fVar2.f237725z) {
                        fVar2.f237725z = cVar3;
                    }
                }
                i16 = this.f86338n.f237725z.f237696d;
            }
            c0 c0Var = (this.f86338n.f237720u.booleanValue() && i16 == 0) ? null : new c0(this, i16);
            this.f86341q.setImeOptions(i16);
            this.f86341q.setOnEditorActionListener(c0Var);
            this.f86342r.setShowDoneButton(this.f86338n.f237721v.booleanValue());
            this.f86342r.f86419w = this.f86341q;
            if (this.f86338n.T) {
                m();
            } else {
                this.f86341q.setFocusable(false);
                this.f86341q.setFocusableInTouchMode(false);
                this.f86342r.m(this.F);
                this.f86342r.z();
            }
            if (this.f86338n.T) {
                c1.b(this.f86339o).d(this.f86340p);
            }
        }
    }

    public final void r() {
        WeakReference weakReference;
        d4 d4Var = this.f86341q;
        if (d4Var == null) {
            return;
        }
        if (d4Var.getLineCount() == this.f86335h && this.f86341q.k() == this.f86336i) {
            return;
        }
        boolean z16 = this.f86335h == -1;
        this.f86335h = this.f86341q.getLineCount();
        this.f86336i = this.f86341q.k();
        if (this.f86332e != null) {
            n0 n0Var = this.f86332e;
            int i16 = this.f86335h;
            int i17 = this.f86336i;
            m51.f fVar = (m51.f) n0Var;
            int i18 = fVar.f302626a.f86340p;
            fVar.f302627b.getClass();
            nt0.i2 i2VarB = nt0.k2.d().b("AppBrandJsInput@" + i18);
            com.tencent.mm.plugin.appbrand.page.p5 p5Var = (i2VarB == null || (weakReference = (WeakReference) i2VarB.c("webview_reference", null)) == null) ? null : (com.tencent.mm.plugin.appbrand.page.p5) weakReference.get();
            if (p5Var != null && p5Var.isRunning()) {
                m51.h hVar = new m51.h(null);
                HashMap map = new HashMap();
                map.put("height", Integer.valueOf(zc1.z.d(i17)));
                map.put("lineCount", Integer.valueOf(i16));
                map.put("inputId", Integer.valueOf(i18));
                hVar.u(p5Var);
                hVar.t(map);
                hVar.m();
            }
        }
        if (!this.f86338n.f237720u.booleanValue() || z16) {
            return;
        }
        Integer num = this.f86338n.f237703d;
        Class cls = l5.f86278d;
        int iIntValue = num != null ? num.intValue() : 0;
        Integer num2 = this.f86338n.f237702c;
        this.f86347w = iIntValue + (num2 != null ? num2.intValue() : 0);
        s();
        Integer num3 = this.f86338n.f237703d;
        int iIntValue2 = num3 != null ? num3.intValue() : 0;
        Integer num4 = this.f86338n.f237702c;
        this.f86348x = iIntValue2 + (num4 != null ? num4.intValue() : 0);
        t(true);
    }

    public final void s() {
        if (this.f86341q != null && l5.c(this.f86338n.f237722w) && l5.c(this.f86338n.f237720u)) {
            ((z1) this.f86341q).setAutoHeight(true);
            int lineHeight = this.f86341q.getLineHeight();
            int iK = this.f86341q.k();
            Integer num = this.f86338n.f237705f;
            int iIntValue = (num == null || num.intValue() <= 0) ? lineHeight : this.f86338n.f237705f.intValue();
            Integer num2 = this.f86338n.f237706g;
            int iMax = (num2 == null || num2.intValue() <= 0) ? Integer.MAX_VALUE : Math.max(this.f86338n.f237706g.intValue(), lineHeight);
            this.f86341q.setMinHeight(iIntValue);
            this.f86341q.setMaxHeight(iMax);
            this.f86338n.f237702c = Integer.valueOf(Math.max(iIntValue, Math.min(iK, iMax)));
            C(this.f86341q, this.f86338n);
        }
    }

    public final void t(boolean z16) {
        t3 t3Var;
        d4 d4Var;
        int i16;
        if (this.f86338n.f237720u.booleanValue() && (t3Var = this.f86342r) != null && t3Var.isShown() && (d4Var = this.f86341q) != null && d4Var == this.f86342r.getAttachedEditText()) {
            if (!z16) {
                c1.b(this.f86339o).d(this.f86340p);
                return;
            }
            WeakReference weakReference = this.f86339o;
            int measuredHeight = (weakReference == null || weakReference.get() == null || ((com.tencent.mm.plugin.appbrand.page.p5) this.f86339o.get()).R0() == null) ? 0 : ((com.tencent.mm.plugin.appbrand.page.p5) this.f86339o.get()).R0().getMeasuredHeight() + ((com.tencent.mm.plugin.appbrand.page.p5) this.f86339o.get()).R0().getScrollY();
            int i17 = this.f86348x;
            if ((i17 <= this.f86347w || i17 - this.f86341q.getLineHeight() > measuredHeight) && (((i16 = this.f86348x) > this.f86347w || i16 + this.f86341q.getLineHeight() > measuredHeight) && this.f86341q.k() < measuredHeight)) {
                return;
            }
            c1.b(this.f86339o).d(this.f86340p);
        }
    }

    public abstract void u(String str);

    public abstract void v(String str, int i16, boolean z16, boolean z17);

    public void w(String str, int i16, boolean z16, boolean z17, String str2, String str3) {
        v(str, i16, z16, z17);
    }

    public abstract void x();

    public abstract void y();

    public void z(d4 d4Var) {
        o oVar;
        if (d4Var == null) {
            return;
        }
        View.OnFocusChangeListener onFocusChangeListener = this.f86334g;
        if (onFocusChangeListener != null) {
            ((t0.n) d4Var.f86140i).remove(onFocusChangeListener);
        }
        WeakReference weakReference = this.f86339o;
        com.tencent.mm.plugin.appbrand.page.p5 p5Var = weakReference == null ? null : (com.tencent.mm.plugin.appbrand.page.p5) weakReference.get();
        if (p5Var == null || (oVar = (o) p5Var.R0()) == null) {
            return;
        }
        oVar.p(d4Var);
    }
}
