package com.tencent.mm.plugin.aa.ui;

import android.content.Context;
import android.widget.LinearLayout;

/* loaded from: classes7.dex */
public class h1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g1 f68476d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f68477e;

    public h1(i1 i1Var, g1 g1Var, Context context) {
        this.f68476d = g1Var;
        this.f68477e = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        g1 g1Var = this.f68476d;
        int top = g1Var.f68463f.getTop() - g1Var.f68461d.getBottom();
        Context context = this.f68477e;
        int iB = top - is4.a.b(context, 4);
        if (iB < 0) {
            iB = 0;
        }
        if (g1Var.f68463f.getTop() - g1Var.f68461d.getBottom() == is4.a.b(context, 4)) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) g1Var.f68463f.getLayoutParams();
        layoutParams.topMargin = -iB;
        g1Var.f68463f.setLayoutParams(layoutParams);
    }
}
