package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class tr extends vh5.d {

    /* renamed from: d */
    public Object f108450d;

    /* renamed from: e */
    public Object f108451e;

    /* renamed from: f */
    public /* synthetic */ Object f108452f;

    /* renamed from: g */
    public final /* synthetic */ ks f108453g;

    /* renamed from: h */
    public int f108454h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tr(ks ksVar, Continuation continuation) {
        super(continuation);
        this.f108453g = ksVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f108452f = obj;
        this.f108454h |= Integer.MIN_VALUE;
        return this.f108453g.d(this);
    }
}
