package com.tencent.mm.ui.chatting.gallery;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class q8 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f189273d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w9 f189274e;

    /* renamed from: f, reason: collision with root package name */
    public int f189275f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q8(w9 w9Var, Continuation continuation) {
        super(continuation);
        this.f189274e = w9Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f189273d = obj;
        this.f189275f |= Integer.MIN_VALUE;
        return w9.B(this.f189274e, null, 0, null, this);
    }
}
