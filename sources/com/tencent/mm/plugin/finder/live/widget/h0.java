package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;

/* loaded from: classes3.dex */
public abstract class h0 extends f {

    /* renamed from: h */
    public final oh5.g f111944h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(Context context) {
        super(context, false, null, false, 12, null);
        kotlin.jvm.internal.o.g(context, "context");
        this.f111944h = oh5.h.a(new f0(context, this));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void r() {
        super.r();
        w().clearFocus();
        Object systemService = this.f111732d.getSystemService("input_method");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(w().getWindowToken(), 0);
        ((com.tencent.mm.ui.tools.z3) ((oh5.n) this.f111944h).getValue()).d();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void u() {
        super.u();
        ah0.v.T(100L, new g0(this));
        ((com.tencent.mm.ui.tools.z3) ((oh5.n) this.f111944h).getValue()).e();
    }

    public abstract EditText w();
}
