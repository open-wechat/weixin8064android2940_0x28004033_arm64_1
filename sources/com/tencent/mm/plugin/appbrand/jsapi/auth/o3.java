package com.tencent.mm.plugin.appbrand.jsapi.auth;

import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class o3 extends vh5.d {

    /* renamed from: d */
    public Object f75196d;

    /* renamed from: e */
    public Object f75197e;

    /* renamed from: f */
    public Object f75198f;

    /* renamed from: g */
    public Object f75199g;

    /* renamed from: h */
    public Object f75200h;

    /* renamed from: i */
    public Object f75201i;

    /* renamed from: m */
    public Object f75202m;

    /* renamed from: n */
    public /* synthetic */ Object f75203n;

    /* renamed from: o */
    public final /* synthetic */ q3 f75204o;

    /* renamed from: p */
    public int f75205p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(q3 q3Var, Continuation continuation) {
        super(continuation);
        this.f75204o = q3Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f75203n = obj;
        this.f75205p |= Integer.MIN_VALUE;
        return this.f75204o.a(this);
    }
}
