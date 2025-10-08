package com.tencent.mm.plugin.appbrand.widget.input;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import java.lang.ref.WeakReference;

/* loaded from: classes12.dex */
public class k extends f {

    /* renamed from: o, reason: collision with root package name */
    public final String f86248o;

    /* renamed from: p, reason: collision with root package name */
    public c2 f86249p;

    /* renamed from: q, reason: collision with root package name */
    public x3 f86250q;

    /* renamed from: r, reason: collision with root package name */
    public ge1.i f86251r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f86252s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f86253t;

    public k(String str, com.tencent.mm.plugin.appbrand.page.p5 p5Var, ge1.f fVar) {
        super(str, p5Var, fVar.Q);
        this.f86248o = fVar.R;
        this.f86249p = new c2(p5Var.getContext());
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.o4
    public int b() {
        Integer num;
        ge1.i iVar = this.f86251r;
        if (iVar == null || (num = iVar.f237724y) == null) {
            return 0;
        }
        return num.intValue();
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.o4
    public boolean c(int i16, int i17, boolean z16) {
        if (this.f86249p == null) {
            return false;
        }
        WeakReference weakReference = this.f86180h;
        x3 x3VarV = x3.v(((com.tencent.mm.plugin.appbrand.page.p5) weakReference.get()).F, (weakReference.get() == null || !(weakReference.get() instanceof com.tencent.mm.plugin.appbrand.page.p5)) ? null : ((com.tencent.mm.plugin.appbrand.page.p5) weakReference.get()).d1());
        this.f86250q = x3VarV;
        if (x3VarV == null) {
            return false;
        }
        int i18 = this.f86178f;
        x3VarV.f86457i = i18;
        this.f86253t = true;
        k();
        x3 x3Var = this.f86250q;
        c2 c2Var = this.f86249p;
        if (c2Var == null) {
            x3Var.getClass();
        } else {
            EditText editText = x3Var.f86455g;
            if (editText != c2Var && editText != null) {
                editText.clearFocus();
                x3Var.f86455g = null;
                x3Var.f86453e = null;
                x3Var.f86452d = false;
            }
            x3Var.setInputEditText(c2Var);
            x3Var.f86454f.setVisibility(0);
            x3Var.setVisibility(0);
            ee1.d dVar = (ee1.d) uc.f.a(ee1.d.class);
            ViewGroup viewGroup = x3Var.f86454f;
            ((com.tencent.mm.plugin.appbrand.utils.x4) dVar).getClass();
            ((gf4.g) ((vm4.l) bv4.n0.c(vm4.l.class))).da(viewGroup);
        }
        this.f86250q.setOnDoneListener(new j(this));
        b.b(n(), i16, i17);
        c1.b(weakReference).d(i18);
        this.f86253t = false;
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.o4
    public View getInputPanel() {
        return this.f86250q;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.o4
    public boolean hideKeyboard() {
        x3 x3Var = this.f86250q;
        if (x3Var == null) {
            x3Var = null;
        }
        if (x3Var == null || !u()) {
            return false;
        }
        this.f86250q.u();
        c2 c2Var = this.f86249p;
        if (c2Var != null) {
            c2Var.setFocusable(false);
            this.f86249p.setFocusableInTouchMode(false);
            this.f86249p.setEnabled(false);
        }
        r();
        c1.b(this.f86180h).c(this.f86178f);
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.o4
    public boolean i() {
        ge1.i iVar = this.f86251r;
        return iVar != null && l5.c(iVar.B);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.f
    public EditText n() {
        return this.f86249p;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.f
    public Rect o() {
        return new Rect(this.f86251r.f237704e.intValue(), this.f86251r.f237703d.intValue(), this.f86251r.f237704e.intValue() + this.f86251r.f237701b.intValue(), this.f86251r.f237703d.intValue() + this.f86251r.f237702c.intValue());
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.f
    public boolean p(boolean z16) {
        u();
        if (z16) {
            if (this.f86253t || u()) {
                return true;
            }
            this.f86253t = true;
            c(-2, -2, false);
            this.f86253t = false;
        } else {
            if (this.f86252s || !u()) {
                return true;
            }
            this.f86252s = true;
            v();
            hideKeyboard();
            q();
            this.f86252s = false;
            this.f86249p = null;
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.f
    public ge1.i s(ge1.i iVar) {
        c2 c2Var;
        ge1.i iVar2 = this.f86251r;
        if (iVar2 == null) {
            this.f86251r = iVar;
            if (l5.c(iVar.F) && (c2Var = this.f86249p) != null) {
                c2Var.setPasswordMode(true);
            }
        } else {
            iVar2.a(iVar);
            k4.a(this.f86251r, iVar);
        }
        c2 c2Var2 = this.f86249p;
        if (c2Var2 == null) {
            return null;
        }
        b.a(c2Var2, this.f86251r);
        return this.f86251r;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.f
    public boolean t(String str) {
        c2 c2Var = this.f86249p;
        if (c2Var == null) {
            return false;
        }
        c2Var.u(str);
        return true;
    }

    public boolean u() {
        c2 c2Var = this.f86249p;
        if (c2Var == null) {
            return false;
        }
        if (c2Var.isFocused()) {
            return true;
        }
        x3 x3Var = this.f86250q;
        if ((x3Var != null ? x3Var : null) == null) {
            return false;
        }
        if (x3Var == null) {
            x3Var = null;
        }
        return x3Var.isShown() && this.f86250q.getAttachedEditText() == this.f86249p;
    }

    public final void v() {
        String message;
        u4 lVar;
        if (!q1.d(this.f86248o)) {
            l(currentValue());
            return;
        }
        String strB = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandInputComponentAsNumber", "onKeyboardComplete, do encrypt", null);
        com.tencent.mm.plugin.appbrand.page.p5 p5Var = (com.tencent.mm.plugin.appbrand.page.p5) this.f86180h.get();
        ge1.i iVar = this.f86251r;
        try {
            synchronized (this) {
                lVar = this.f86183n;
                if (lVar == null) {
                    lVar = new l(this.f86179g, this);
                    this.f86183n = lVar;
                }
            }
            strB = k4.b(lVar, p5Var, iVar);
            message = null;
        } catch (j4 e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandInputComponentAsNumber", "onKeyboardComplete, encrypt fail since %s", e16);
            message = e16.getMessage();
        }
        m(currentValue(), strB, message);
    }
}
