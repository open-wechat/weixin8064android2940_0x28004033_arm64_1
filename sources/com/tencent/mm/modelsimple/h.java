package com.tencent.mm.modelsimple;

import kotlin.coroutines.Continuation;

/* loaded from: classes11.dex */
public final class h extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f67187d;

    /* renamed from: e */
    public final /* synthetic */ j f67188e;

    /* renamed from: f */
    public int f67189f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(j jVar, Continuation continuation) {
        super(continuation);
        this.f67188e = jVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f67187d = obj;
        this.f67189f |= Integer.MIN_VALUE;
        return this.f67188e.a(this);
    }
}
