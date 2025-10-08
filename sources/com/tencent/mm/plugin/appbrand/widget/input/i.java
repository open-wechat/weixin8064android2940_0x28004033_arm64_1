package com.tencent.mm.plugin.appbrand.widget.input;

import android.graphics.Rect;
import android.view.View;
import android.widget.EditText;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import org.json.JSONException;

/* loaded from: classes12.dex */
public class i extends f {

    /* renamed from: o, reason: collision with root package name */
    public final String f86222o;

    /* renamed from: p, reason: collision with root package name */
    public final int f86223p;

    /* renamed from: q, reason: collision with root package name */
    public c2 f86224q;

    /* renamed from: r, reason: collision with root package name */
    public n2 f86225r;

    /* renamed from: s, reason: collision with root package name */
    public ge1.i f86226s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f86227t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f86228u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f86229v;

    /* renamed from: w, reason: collision with root package name */
    public final boolean f86230w;

    public i(String str, com.tencent.mm.plugin.appbrand.page.p5 p5Var, ge1.f fVar) {
        super(str, p5Var, fVar.Q);
        boolean z16 = false;
        this.f86223p = 0;
        String str2 = fVar.R;
        this.f86222o = str2;
        this.f86224q = new c2(p5Var.getContext());
        this.f86223p = x8.j1((Integer) q1.f86370d.get(str), 0);
        if (p5Var.f81884y0 == -1) {
            p5Var.f81884y0 = p5Var.b1();
        }
        if (p5Var.f81884y0 > 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandInputComponentAsNumber", "can send change event when hide", null);
            z16 = true;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandInputComponentAsNumber", "pageView == null? :%b", Boolean.TRUE);
        }
        this.f86230w = z16;
        if ("encrypt-bankcard".equalsIgnoreCase(str2)) {
            this.f86224q.addTextChangedListener(new g(this));
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.o4
    public int b() {
        Integer num;
        ge1.i iVar = this.f86226s;
        if (iVar == null || (num = iVar.f237724y) == null) {
            return 0;
        }
        return num.intValue();
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.o4
    public boolean c(int i16, int i17, boolean z16) {
        if (this.f86224q == null) {
            return false;
        }
        WeakReference weakReference = this.f86180h;
        n2 n2VarV = n2.v(((com.tencent.mm.plugin.appbrand.page.p5) weakReference.get()).F, (weakReference.get() == null || !(weakReference.get() instanceof com.tencent.mm.plugin.appbrand.page.p5)) ? null : ((com.tencent.mm.plugin.appbrand.page.p5) weakReference.get()).d1());
        this.f86225r = n2VarV;
        n2VarV.setComponentView(this.f86226s.G.booleanValue());
        this.f86225r.w();
        n2 n2Var = this.f86225r;
        if (n2Var == null) {
            return false;
        }
        this.f86229v = z16;
        if (z16) {
            n2Var.f86290d.setBackgroundResource(R.color.BW_BG_100);
            n2Var.f86290d.findViewById(R.id.d0v).setBackgroundResource(R.color.UN_BW_0_Alpha_0_1);
            n2Var.f86290d.findViewById(R.id.b3f).setBackgroundResource(R.color.UN_BW_0_Alpha_0_1);
            n2Var.f86293g.a();
        }
        this.f86228u = true;
        k();
        this.f86225r.setXMode(this.f86223p);
        n2 n2Var2 = this.f86225r;
        c2 c2Var = this.f86224q;
        if (c2Var == null) {
            n2Var2.getClass();
        } else {
            EditText editText = n2Var2.f86294h;
            if (editText != c2Var && editText != null) {
                editText.clearFocus();
                n2Var2.f86294h = null;
                n2Var2.f86292f = null;
                n2Var2.f86291e = false;
            }
            n2Var2.setInputEditText(c2Var);
            n2Var2.setVisibility(0);
        }
        this.f86225r.setOnDoneListener(new h(this));
        b.b(n(), i16, i17);
        c1.b(weakReference).d(this.f86178f);
        this.f86228u = false;
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.o4
    public View getInputPanel() {
        u();
        return this.f86225r;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.o4
    public boolean hideKeyboard() throws JSONException {
        if (u() == null || !v()) {
            return false;
        }
        n2 n2Var = this.f86225r;
        n2Var.setVisibility(8);
        EditText editText = n2Var.f86294h;
        if (editText != null) {
            editText.clearFocus();
            n2Var.f86294h = null;
            n2Var.f86292f = null;
            n2Var.f86291e = false;
        }
        c2 c2Var = this.f86224q;
        if (c2Var != null) {
            c2Var.setFocusable(false);
            this.f86224q.setFocusableInTouchMode(false);
            this.f86224q.setEnabled(false);
        }
        r();
        c1.b(this.f86180h).c(this.f86178f);
        if (!this.f86230w) {
            return true;
        }
        f(0);
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.o4
    public boolean i() {
        ge1.i iVar = this.f86226s;
        return iVar != null && l5.c(iVar.B);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.f
    public EditText n() {
        return this.f86224q;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.f
    public Rect o() {
        return new Rect(this.f86226s.f237704e.intValue(), this.f86226s.f237703d.intValue(), this.f86226s.f237704e.intValue() + this.f86226s.f237701b.intValue(), this.f86226s.f237703d.intValue() + this.f86226s.f237702c.intValue());
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.f
    public boolean p(boolean z16) {
        v();
        if (z16) {
            if (this.f86228u || v()) {
                return true;
            }
            this.f86228u = true;
            c(-2, -2, this.f86229v);
            this.f86228u = false;
        } else {
            if (this.f86227t || !v()) {
                return true;
            }
            this.f86227t = true;
            w();
            hideKeyboard();
            q();
            this.f86227t = false;
            this.f86224q = null;
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.f
    public ge1.i s(ge1.i iVar) {
        c2 c2Var;
        ge1.i iVar2 = this.f86226s;
        if (iVar2 == null) {
            this.f86226s = iVar;
            if (l5.c(iVar.F) && (c2Var = this.f86224q) != null) {
                c2Var.setPasswordMode(true);
            }
        } else {
            iVar2.a(iVar);
            k4.a(this.f86226s, iVar);
        }
        c2 c2Var2 = this.f86224q;
        if (c2Var2 == null) {
            return null;
        }
        b.a(c2Var2, this.f86226s);
        return this.f86226s;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.f
    public boolean t(String str) {
        c2 c2Var = this.f86224q;
        if (c2Var == null) {
            return false;
        }
        c2Var.u(str);
        return true;
    }

    public final n2 u() {
        n2 n2Var = this.f86225r;
        if (n2Var != null) {
            return n2Var;
        }
        n2 inputPanel = this.f86224q.getInputPanel();
        this.f86225r = inputPanel;
        return inputPanel;
    }

    public boolean v() {
        c2 c2Var = this.f86224q;
        if (c2Var == null) {
            return false;
        }
        if (c2Var.isFocused()) {
            return true;
        }
        return u() != null && u().isShown() && this.f86225r.getAttachedEditText() == this.f86224q;
    }

    public final void w() {
        String message;
        u4 lVar;
        if (!q1.d(this.f86222o)) {
            l(currentValue());
            return;
        }
        String strB = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandInputComponentAsNumber", "onKeyboardComplete, do encrypt", null);
        com.tencent.mm.plugin.appbrand.page.p5 p5Var = (com.tencent.mm.plugin.appbrand.page.p5) this.f86180h.get();
        ge1.i iVar = this.f86226s;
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
