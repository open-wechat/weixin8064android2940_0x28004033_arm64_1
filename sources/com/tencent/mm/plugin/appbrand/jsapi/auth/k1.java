package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.graphics.Bitmap;

/* loaded from: classes8.dex */
public final class k1 implements ie.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o1 f75152a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f75153b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ie.i f75154c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kb1.z f75155d;

    public k1(o1 o1Var, com.tencent.mm.plugin.appbrand.y yVar, ie.i iVar, kb1.z zVar) {
        this.f75152a = o1Var;
        this.f75153b = yVar;
        this.f75154c = iVar;
        this.f75155d = zVar;
    }

    @Override // ie.h
    public final void a(Bitmap bitmap) {
        if (bitmap != null) {
            kb1.z zVar = this.f75155d;
            o1 o1Var = this.f75152a;
            o1Var.e(o1Var.c(this.f75153b), bitmap, this.f75154c.zg(), "scope.userInfo", zVar);
        }
    }
}
