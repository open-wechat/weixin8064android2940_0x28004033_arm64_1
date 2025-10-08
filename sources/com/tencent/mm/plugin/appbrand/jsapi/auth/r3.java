package com.tencent.mm.plugin.appbrand.jsapi.auth;

import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class r3 extends vh5.d {

    /* renamed from: d */
    public Object f75246d;

    /* renamed from: e */
    public Object f75247e;

    /* renamed from: f */
    public Object f75248f;

    /* renamed from: g */
    public Object f75249g;

    /* renamed from: h */
    public Object f75250h;

    /* renamed from: i */
    public Object f75251i;

    /* renamed from: m */
    public Object f75252m;

    /* renamed from: n */
    public /* synthetic */ Object f75253n;

    /* renamed from: o */
    public final /* synthetic */ t3 f75254o;

    /* renamed from: p */
    public int f75255p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r3(t3 t3Var, Continuation continuation) {
        super(continuation);
        this.f75254o = t3Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f75253n = obj;
        this.f75255p |= Integer.MIN_VALUE;
        return this.f75254o.a(this);
    }
}
