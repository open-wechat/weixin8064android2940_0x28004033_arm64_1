package com.tencent.mm.app;

import android.view.View;
import android.view.ViewTreeObserver;

/* loaded from: classes11.dex */
public class c6 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d6 f50677d;

    public c6(d6 d6Var) {
        this.f50677d = d6Var;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        d6 d6Var = this.f50677d;
        View view = d6Var.f50702a;
        if (view == null) {
            return;
        }
        d6Var.a();
        d6Var.getClass();
        d6Var.f50704c.f50802d.postAtFrontOfQueue(new b6(this, view));
    }
}
