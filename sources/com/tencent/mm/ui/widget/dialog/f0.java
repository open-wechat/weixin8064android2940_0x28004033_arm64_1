package com.tencent.mm.ui.widget.dialog;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class f0 {

    /* renamed from: a */
    public Context f198395a;

    /* renamed from: b */
    public final a f198396b = new a();

    /* renamed from: c */
    public g0 f198397c;

    public f0(Context context) {
        this.f198395a = context;
    }

    public g0 a() {
        g0 g0Var = new g0(this.f198395a, R.style.wd);
        a aVar = this.f198396b;
        g0Var.e(aVar);
        this.f198397c = g0Var;
        a0 a0Var = aVar.f198329m;
        if (a0Var != null) {
            a0Var.a(g0Var.f198412r);
        }
        return g0Var;
    }

    public g0 b(boolean z16) {
        g0 g0Var = new g0(this.f198395a, R.style.wd);
        a aVar = this.f198396b;
        g0Var.e(aVar);
        this.f198397c = g0Var;
        if (((String) aVar.f198335s).length() > 0) {
            this.f198397c.f198408n.getPaint().setFakeBoldText(z16);
        }
        a0 a0Var = aVar.f198329m;
        if (a0Var != null) {
            a0Var.a(g0Var.f198412r);
        }
        return g0Var;
    }

    public f0 c(String str, CharSequence charSequence, Boolean bool, c0 c0Var, b0 b0Var) {
        a aVar = this.f198396b;
        aVar.f198323g = str;
        aVar.f198324h = charSequence;
        aVar.f198325i = bool.booleanValue();
        aVar.f198326j = c0Var;
        aVar.f198327k = b0Var;
        return this;
    }

    public f0 d(int i16) {
        this.f198396b.f198335s = c05.b.a(this.f198395a).getString(i16);
        return this;
    }

    public f0 e(int i16) {
        this.f198396b.f198339w = c05.b.a(this.f198395a).getString(i16);
        return this;
    }

    public f0 f(int i16) {
        this.f198396b.f198338v = c05.b.a(this.f198395a).getString(i16);
        return this;
    }

    public f0 g(int i16) {
        this.f198396b.f198315a = c05.b.a(this.f198395a).getString(i16);
        return this;
    }

    public void h() {
        a();
        g0 g0Var = this.f198397c;
        if (g0Var != null) {
            g0Var.show();
        }
    }
}
