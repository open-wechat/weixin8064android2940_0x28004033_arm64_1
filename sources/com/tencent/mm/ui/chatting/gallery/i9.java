package com.tencent.mm.ui.chatting.gallery;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class i9 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f189035d;

    /* renamed from: e, reason: collision with root package name */
    public Object f189036e;

    /* renamed from: f, reason: collision with root package name */
    public Object f189037f;

    /* renamed from: g, reason: collision with root package name */
    public Object f189038g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f189039h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ w9 f189040i;

    /* renamed from: m, reason: collision with root package name */
    public int f189041m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i9(w9 w9Var, Continuation continuation) {
        super(continuation);
        this.f189040i = w9Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f189039h = obj;
        this.f189041m |= Integer.MIN_VALUE;
        return w9.E(this.f189040i, null, null, null, null, null, this);
    }
}
