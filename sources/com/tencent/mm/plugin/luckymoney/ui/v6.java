package com.tencent.mm.plugin.luckymoney.ui;

import android.widget.LinearLayout;

/* loaded from: classes10.dex */
public class v6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ w6 f138912d;

    /* renamed from: e */
    public final /* synthetic */ x6 f138913e;

    public v6(x6 x6Var, w6 w6Var) {
        this.f138913e = x6Var;
        this.f138912d = w6Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        w6 w6Var = this.f138912d;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) w6Var.f138976a.getLayoutParams();
        layoutParams.rightMargin = w6Var.f138978c.getWidth() + com.tencent.mm.ui.lk.a(this.f138913e.f139007g, 4);
        w6Var.f138976a.setLayoutParams(layoutParams);
    }
}
