package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.graphics.Bitmap;

/* loaded from: classes8.dex */
public final class l4 implements ie.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u4 f75164a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f75165b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ie.i f75166c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wd1.o f75167d;

    public l4(u4 u4Var, com.tencent.mm.plugin.appbrand.y yVar, ie.i iVar, wd1.o oVar) {
        this.f75164a = u4Var;
        this.f75165b = yVar;
        this.f75166c = iVar;
        this.f75167d = oVar;
    }

    @Override // ie.h
    public final void a(Bitmap bitmap) {
        u4 u4Var = this.f75164a;
        u4Var.e(u4Var.c(this.f75165b), bitmap, this.f75166c.zg(), "scope.userInfo", this.f75167d);
    }
}
