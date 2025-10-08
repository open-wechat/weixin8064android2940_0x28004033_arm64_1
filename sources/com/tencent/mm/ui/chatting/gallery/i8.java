package com.tencent.mm.ui.chatting.gallery;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class i8 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f189030d;

    /* renamed from: e, reason: collision with root package name */
    public Object f189031e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f189032f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ w9 f189033g;

    /* renamed from: h, reason: collision with root package name */
    public int f189034h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i8(w9 w9Var, Continuation continuation) {
        super(continuation);
        this.f189033g = w9Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f189032f = obj;
        this.f189034h |= Integer.MIN_VALUE;
        return this.f189033g.G(null, this);
    }
}
