package com.tencent.mm.plugin.appbrand.pip;

import android.graphics.Point;
import com.tencent.mm.plugin.appbrand.widget.AppBrandPipContainerView;

/* loaded from: classes8.dex */
public class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Point f82372d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i0 f82373e;

    public h0(i0 i0Var, Point point) {
        this.f82373e = i0Var;
        this.f82372d = point;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandPipContainerView appBrandPipContainerView = this.f82373e.f82401a.f82427f;
        if (appBrandPipContainerView != null) {
            appBrandPipContainerView.setStablePos(this.f82372d);
        }
    }
}
