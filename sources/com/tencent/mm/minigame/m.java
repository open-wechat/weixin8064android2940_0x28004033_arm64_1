package com.tencent.mm.minigame;

import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class m extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f65049d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f65050e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r f65051f;

    /* renamed from: g, reason: collision with root package name */
    public int f65052g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(r rVar, Continuation continuation) {
        super(continuation);
        this.f65051f = rVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f65050e = obj;
        this.f65052g |= Integer.MIN_VALUE;
        return this.f65051f.G(null, this);
    }
}
