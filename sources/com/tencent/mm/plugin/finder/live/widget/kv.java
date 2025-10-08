package com.tencent.mm.plugin.finder.live.widget;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class kv extends vh5.d {

    /* renamed from: d */
    public Object f112371d;

    /* renamed from: e */
    public Object f112372e;

    /* renamed from: f */
    public Object f112373f;

    /* renamed from: g */
    public /* synthetic */ Object f112374g;

    /* renamed from: h */
    public final /* synthetic */ nv f112375h;

    /* renamed from: i */
    public int f112376i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kv(nv nvVar, Continuation continuation) {
        super(continuation);
        this.f112375h = nvVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f112374g = obj;
        this.f112376i |= Integer.MIN_VALUE;
        return this.f112375h.h(null, false, null, this);
    }
}
