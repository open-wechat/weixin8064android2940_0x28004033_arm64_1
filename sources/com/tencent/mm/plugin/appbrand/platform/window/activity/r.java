package com.tencent.mm.plugin.appbrand.platform.window.activity;

import android.view.View;
import android.view.ViewTreeObserver;

/* loaded from: classes.dex */
public final class r implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f82545d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f82546e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f82547f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.a f82548g;

    public r(kotlin.jvm.internal.f0 f0Var, int i16, View view, di5.a aVar) {
        this.f82545d = f0Var;
        this.f82546e = i16;
        this.f82547f = view;
        this.f82548g = aVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        kotlin.jvm.internal.f0 f0Var = this.f82545d;
        int i16 = f0Var.f292775d + 1;
        f0Var.f292775d = i16;
        if (i16 < this.f82546e) {
            return;
        }
        this.f82547f.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        this.f82548g.invoke();
    }
}
