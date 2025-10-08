package com.tencent.mm.plugin.finder.live.plugin;

import android.graphics.Bitmap;
import android.view.View;

/* loaded from: classes.dex */
public final class u90 implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f108505a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w90 f108506b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ qd2.g0 f108507c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f108508d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f108509e;

    public u90(View view, w90 w90Var, qd2.g0 g0Var, boolean z16, Bitmap bitmap) {
        this.f108505a = view;
        this.f108506b = w90Var;
        this.f108507c = g0Var;
        this.f108508d = z16;
        this.f108509e = bitmap;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        ah0.v.V(new t90((Bitmap) obj, this.f108505a, this.f108506b, this.f108507c, this.f108508d, this.f108509e));
    }
}
