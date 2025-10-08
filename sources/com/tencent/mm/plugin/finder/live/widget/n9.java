package com.tencent.mm.plugin.finder.live.widget;

import android.widget.TextView;

/* loaded from: classes9.dex */
public final class n9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ p9 f112598d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n9(p9 p9Var) {
        super(0);
        this.f112598d = p9Var;
    }

    @Override // di5.a
    public Object invoke() {
        p9 p9Var = this.f112598d;
        p9Var.f112791a.animate().translationY(0.0f).setDuration(200L).setListener(null).start();
        if (p9Var.f112804n == 0) {
            p9Var.f112791a.post(new m9(p9Var));
        }
        int iA0 = ph5.n0.a0(p9Var.f112800j, p9Var.f112801k);
        TextView textView = p9Var.f112794d;
        if (iA0 > 0) {
            textView.setVisibility(0);
            kotlinx.coroutines.q2 q2Var = p9Var.f112807q;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
            p9.b(p9Var);
        } else {
            textView.setVisibility(4);
        }
        return oh5.f0.f319900a;
    }
}
