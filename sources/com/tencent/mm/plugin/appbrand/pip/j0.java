package com.tencent.mm.plugin.appbrand.pip;

import android.view.View;
import com.tencent.mm.plugin.appbrand.widget.AppBrandPipContainerView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class j0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ o0 f82405d;

    public j0(o0 o0Var) {
        this.f82405d = o0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        View view;
        o0 o0Var = this.f82405d;
        m2.j(o0Var.f82422a, "transferFrom, dismissTask run", null);
        o0Var.f82444w = null;
        AppBrandPipContainerView appBrandPipContainerView = o0Var.f82427f;
        if (appBrandPipContainerView == null || (view = o0Var.f82431j) == null || o0Var.f82433l == null) {
            return;
        }
        appBrandPipContainerView.f85751z.removeView(view);
        o0Var.f82433l.b(o0Var.f82431j);
        o0Var.f82427f.setVisibility(4);
        o0Var.f82431j = null;
        o0Var.f82432k = null;
    }
}
