package com.tencent.mm.plugin.finder.assist;

import android.content.Context;
import android.content.Intent;

/* loaded from: classes2.dex */
public final class b0 implements i90.t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j0 f96525a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f96526b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Intent f96527c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f96528d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f96529e;

    public b0(j0 j0Var, Context context, Intent intent, boolean z16, boolean z17) {
        this.f96525a = j0Var;
        this.f96526b = context;
        this.f96527c = intent;
        this.f96528d = z16;
        this.f96529e = z17;
    }

    @Override // i90.t0
    public void a() {
        ((w50.j) ((w50.i) bv4.n0.c(w50.i.class))).fa(this.f96526b, false);
    }

    @Override // i90.t0
    public void onSuccess() {
        this.f96525a.Lh(this.f96526b, this.f96527c, this.f96528d, this.f96529e);
    }
}
