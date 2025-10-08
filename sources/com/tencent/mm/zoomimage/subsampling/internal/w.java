package com.tencent.mm.zoomimage.subsampling.internal;

import kotlin.Result;

/* loaded from: classes14.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f201770d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f201771e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f201772f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ va5.k f201773g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(m0 m0Var, String str, Object obj, va5.k kVar) {
        super(0);
        this.f201770d = m0Var;
        this.f201771e = str;
        this.f201772f = obj;
        this.f201773g = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f201770d.f201615a + ". resetTileDecoder:" + this.f201771e + ". failed. " + Result.m314exceptionOrNullimpl(this.f201772f) + ". '" + this.f201773g.a() + '\'';
    }
}
