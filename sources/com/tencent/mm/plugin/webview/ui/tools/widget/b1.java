package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes6.dex */
public final class b1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m1 f176942d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Configuration f176943e;

    public b1(m1 m1Var, Configuration configuration) {
        this.f176942d = m1Var;
        this.f176943e = configuration;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup.LayoutParams layoutParams;
        m1 m1Var = this.f176942d;
        n4 n4Var = (n4) m1Var.f177233J;
        Configuration configuration = this.f176943e;
        if (configuration != null) {
            int i16 = n4Var.A;
            int i17 = configuration.orientation;
            if (i16 != i17) {
                n4Var.A = i17;
                n4Var.v();
            }
        } else {
            n4Var.getClass();
        }
        View view = m1Var.f341334h;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            layoutParams.height = m1Var.x();
            View view2 = m1Var.f341334h;
            if (view2 != null) {
                view2.setLayoutParams(layoutParams);
            }
        }
        m1Var.P();
        View view3 = m1Var.f341333g;
        if (view3 != null) {
            view3.requestLayout();
        }
    }
}
