package com.tencent.mm.app;

import android.view.View;
import android.view.ViewTreeObserver;

/* loaded from: classes11.dex */
public abstract class d6 {

    /* renamed from: a */
    public View f50702a = null;

    /* renamed from: b */
    public final ViewTreeObserver.OnGlobalLayoutListener f50703b = new c6(this);

    /* renamed from: c */
    public final /* synthetic */ g6 f50704c;

    public d6(g6 g6Var, s5 s5Var) {
        this.f50704c = g6Var;
    }

    public void a() {
        View view = this.f50702a;
        if (view != null) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this.f50703b);
            this.f50702a = null;
        }
    }
}
