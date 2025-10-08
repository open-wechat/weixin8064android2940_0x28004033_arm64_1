package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class zz extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ b00 f113840d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zz(b00 b00Var) {
        super(0);
        this.f113840d = b00Var;
    }

    @Override // di5.a
    public Object invoke() {
        b00 b00Var = this.f113840d;
        View view = b00Var.f111286e;
        Context context = view != null ? view.getContext() : null;
        if (context != null) {
            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(context);
            r1Var.p(true);
            r1Var.g(context.getResources().getString(R.string.dh6));
            r1Var.n(context.getResources().getString(R.string.ekd));
            r1Var.j(context.getResources().getString(R.string.sg));
            r1Var.l(new yz(b00Var));
            r1Var.o();
        }
        return oh5.f0.f319900a;
    }
}
