package com.tencent.mm.plugin.appbrand.widget.input.autofill;

import android.view.View;
import android.widget.Filter;
import com.tencent.mm.plugin.appbrand.widget.input.a1;
import com.tencent.mm.plugin.appbrand.widget.input.c1;
import com.tencent.mm.plugin.appbrand.widget.input.d4;
import com.tencent.mm.plugin.appbrand.widget.input.s4;
import com.tencent.mm.sdk.platformtools.d2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes12.dex */
public final class k {

    /* renamed from: a */
    public final s4 f86073a;

    /* renamed from: b */
    public final s f86074b;

    /* renamed from: c */
    public final Filter.FilterListener f86075c;

    /* renamed from: d */
    public final o f86076d;

    /* renamed from: e */
    public final j f86077e;

    /* renamed from: f */
    public b0 f86078f = b0.VIEW;

    /* renamed from: g */
    public c f86079g;

    public k(s4 s4Var) {
        this.f86073a = s4Var;
        s sVar = new s(s4Var.getContext());
        this.f86074b = sVar;
        this.f86076d = new o(s4Var, sVar);
        d4 d4Var = (d4) s4Var;
        ((t0.n) d4Var.f86139h).put(new d(this), d4Var);
        ((t0.n) d4Var.f86141m).put(new e(this), d4Var);
        ((t0.n) d4Var.f86140i).put(new f(this), d4Var);
        d4Var.addTextChangedListener(new g(this));
        this.f86075c = new h(this);
        this.f86077e = new i(this);
    }

    public void a() {
        o oVar = this.f86076d;
        c1 c1VarA = c1.a(oVar.f86087d);
        a1 a1Var = oVar.f86086c;
        if (a1Var == null) {
            c1VarA.getClass();
        } else {
            ((t0.n) c1VarA.f86117d).remove(a1Var);
        }
        this.f86079g = null;
        this.f86074b.a();
    }

    public final void b(CharSequence charSequence) {
        c cVar = this.f86079g;
        if (cVar == null) {
            return;
        }
        cVar.getFilter().filter(charSequence, this.f86075c);
    }

    public final void c() {
        int iOrdinal = this.f86078f.ordinal();
        s4 s4Var = this.f86073a;
        s sVar = this.f86074b;
        if (iOrdinal == 0) {
            sVar.f86030f = d2.f(s4Var.getContext())[0];
        } else {
            if (iOrdinal != 1) {
                return;
            }
            sVar.f86030f = ((d4) s4Var).getView().getMeasuredWidth();
        }
    }

    public void d() {
        if (this.f86079g == null) {
            return;
        }
        s4 s4Var = this.f86073a;
        CharSequence text = s4Var.getText();
        if (!x8.J0(text)) {
            b(text);
        }
        View view = ((d4) s4Var).getView();
        s sVar = this.f86074b;
        sVar.f86037m = view;
        sVar.c();
        c cVar = (c) ((c0) sVar.f86028d.getAdapter());
        cVar.f86058e = this;
        sVar.f86026b.setOnDismissListener(new a(cVar));
        o oVar = this.f86076d;
        oVar.b(2);
        oVar.f86088e = Integer.MIN_VALUE;
        if (!x8.J0(text)) {
            oVar.f86089f = true;
        }
        v vVar = oVar.f86085b.f86028d;
        if (vVar != null) {
            vVar.getAdapter().registerDataSetObserver(new m(oVar));
        }
    }
}
