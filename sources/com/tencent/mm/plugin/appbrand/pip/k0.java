package com.tencent.mm.plugin.appbrand.pip;

import com.tencent.mm.plugin.appbrand.widget.AppBrandPipContainerView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class k0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f82406d;

    public k0(o0 o0Var) {
        this.f82406d = o0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        o0 o0Var = this.f82406d;
        m2.j(o0Var.f82422a, "transferTo, showTask run", null);
        AppBrandPipContainerView appBrandPipContainerView = o0Var.f82427f;
        if (appBrandPipContainerView == null) {
            return;
        }
        appBrandPipContainerView.e(true);
        o0Var.f82427f.setVisibility(0);
    }
}
