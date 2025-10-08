package com.tencent.mm.plugin.aa.ui;

import android.widget.LinearLayout;

/* loaded from: classes7.dex */
public class t2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u2 f68592d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v2 f68593e;

    public t2(v2 v2Var, u2 u2Var) {
        this.f68593e = v2Var;
        this.f68592d = u2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        u2 u2Var = this.f68592d;
        int top = (u2Var.f68610g.getTop() - u2Var.f68608e.getBottom()) - is4.a.b(this.f68593e.f68631e.getContext(), 8);
        if (top < 0) {
            top = 0;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) u2Var.f68610g.getLayoutParams();
        layoutParams.topMargin = -top;
        u2Var.f68610g.setLayoutParams(layoutParams);
    }
}
