package com.tencent.mm.plugin.finder.viewmodel.component;

import android.graphics.Bitmap;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class u20 implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t40 f127972a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextView f127973b;

    public u20(t40 t40Var, TextView textView) {
        this.f127972a = t40Var;
        this.f127973b = textView;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        ((rd5.t0) rd5.t0.f344539d).B(new t20((Bitmap) obj, this.f127972a, this.f127973b));
    }
}
