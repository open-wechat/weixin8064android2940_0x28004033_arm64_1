package com.tencent.mm.xcompat.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;

/* loaded from: classes14.dex */
public abstract class k0 {

    /* renamed from: a, reason: collision with root package name */
    public final g1 f201180a;

    /* renamed from: b, reason: collision with root package name */
    public int f201181b = Integer.MIN_VALUE;

    /* renamed from: c, reason: collision with root package name */
    public final Rect f201182c = new Rect();

    public k0(g1 g1Var, i0 i0Var) {
        this.f201180a = g1Var;
    }

    public abstract int a(View view);

    public abstract int b(View view);

    public abstract int c(View view);

    public abstract int d(View view);

    public abstract int e();

    public abstract int f();

    public abstract int g();

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k(View view);

    public abstract int l(View view);

    public abstract void m(int i16);
}
