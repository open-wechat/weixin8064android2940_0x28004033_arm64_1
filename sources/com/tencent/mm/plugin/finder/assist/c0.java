package com.tencent.mm.plugin.finder.assist;

import android.content.Context;
import android.content.Intent;

/* loaded from: classes2.dex */
public final class c0 implements i90.t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j0 f96569a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f96570b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Intent f96571c;

    public c0(j0 j0Var, Context context, Intent intent) {
        this.f96569a = j0Var;
        this.f96570b = context;
        this.f96571c = intent;
    }

    @Override // i90.t0
    public void a() {
        ((w50.j) ((w50.i) bv4.n0.c(w50.i.class))).fa(this.f96570b, false);
    }

    @Override // i90.t0
    public void onSuccess() {
        this.f96569a.Mh(this.f96570b, this.f96571c);
    }
}
