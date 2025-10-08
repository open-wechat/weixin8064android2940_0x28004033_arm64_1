package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class o0 implements ea.c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f114919d;

    public o0(p0 p0Var) {
        this.f114919d = p0Var;
    }

    @Override // ea.c
    public void W1(ea.i t16) {
        kotlin.jvm.internal.o.g(t16, "t");
    }

    @Override // ea.c
    public void j1(ea.i t16) {
        kotlin.jvm.internal.o.g(t16, "t");
        Object obj = t16.f219935a;
        if (obj instanceof n0) {
            n0 n0Var = (n0) obj;
            this.f114919d.getClass();
            TextView textView = n0Var.f114900d;
            if (textView != null) {
                View view = n0Var.f114898b.f219940f;
                kotlin.jvm.internal.o.d(view);
                textView.setTextColor(view.getContext().getResources().getColor(R.color.BW_0_Alpha_0_9_Night_Mode));
            }
            n0Var.a(true);
        }
    }

    @Override // ea.c
    public void m2(ea.i t16) {
        kotlin.jvm.internal.o.g(t16, "t");
        Object obj = t16.f219935a;
        if (obj instanceof n0) {
            n0 n0Var = (n0) obj;
            this.f114919d.getClass();
            TextView textView = n0Var.f114900d;
            if (textView != null) {
                View view = n0Var.f114898b.f219940f;
                kotlin.jvm.internal.o.d(view);
                textView.setTextColor(view.getContext().getResources().getColor(R.color.BW_0_Alpha_0_5_Night_Mode));
            }
            n0Var.a(false);
        }
    }
}
