package com.tencent.mm.plugin.finder.viewmodel.component;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class sy extends vh5.d {

    /* renamed from: d */
    public Object f127811d;

    /* renamed from: e */
    public /* synthetic */ Object f127812e;

    /* renamed from: f */
    public final /* synthetic */ az f127813f;

    /* renamed from: g */
    public int f127814g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sy(az azVar, Continuation continuation) {
        super(continuation);
        this.f127813f = azVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f127812e = obj;
        this.f127814g |= Integer.MIN_VALUE;
        return az.a(this.f127813f, null, this);
    }
}
