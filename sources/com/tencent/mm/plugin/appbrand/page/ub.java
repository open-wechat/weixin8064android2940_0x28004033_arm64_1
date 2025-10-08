package com.tencent.mm.plugin.appbrand.page;

import android.view.ViewTreeObserver;

/* loaded from: classes8.dex */
public class ub implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public int f82044d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ vb f82045e;

    public ub(vb vbVar) {
        this.f82045e = vbVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        vb vbVar = this.f82045e;
        if (vbVar.f82070a == null) {
            vbVar.a();
            return;
        }
        int i16 = this.f82044d + 1;
        this.f82044d = i16;
        if (i16 == 2) {
            vbVar.a();
            ((tb) vbVar.f82070a).run();
        }
    }
}
