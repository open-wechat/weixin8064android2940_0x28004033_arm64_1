package com.tencent.mm.plugin.appbrand.screenshot;

import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class s0 extends vh5.d {

    /* renamed from: d */
    public Object f83414d;

    /* renamed from: e */
    public Object f83415e;

    /* renamed from: f */
    public Object f83416f;

    /* renamed from: g */
    public Object f83417g;

    /* renamed from: h */
    public Object f83418h;

    /* renamed from: i */
    public Object f83419i;

    /* renamed from: m */
    public long f83420m;

    /* renamed from: n */
    public /* synthetic */ Object f83421n;

    /* renamed from: o */
    public final /* synthetic */ t0 f83422o;

    /* renamed from: p */
    public int f83423p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(t0 t0Var, Continuation continuation) {
        super(continuation);
        this.f83422o = t0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f83421n = obj;
        this.f83423p |= Integer.MIN_VALUE;
        return t0.c(this.f83422o, null, null, this);
    }
}
