package com.tencent.mm.modelsimple;

import kotlin.coroutines.Continuation;

/* loaded from: classes11.dex */
public final class i extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f67201d;

    /* renamed from: e */
    public final /* synthetic */ j f67202e;

    /* renamed from: f */
    public int f67203f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, Continuation continuation) {
        super(continuation);
        this.f67202e = jVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f67201d = obj;
        this.f67203f |= Integer.MIN_VALUE;
        return this.f67202e.b(0, null, null, null, null, null, 0, null, this);
    }
}
