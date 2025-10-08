package com.tencent.mm.ui.chatting.gallery;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class v9 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f189436d;

    /* renamed from: e, reason: collision with root package name */
    public Object f189437e;

    /* renamed from: f, reason: collision with root package name */
    public Object f189438f;

    /* renamed from: g, reason: collision with root package name */
    public Object f189439g;

    /* renamed from: h, reason: collision with root package name */
    public Object f189440h;

    /* renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f189441i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ w9 f189442m;

    /* renamed from: n, reason: collision with root package name */
    public int f189443n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v9(w9 w9Var, Continuation continuation) {
        super(continuation);
        this.f189442m = w9Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f189441i = obj;
        this.f189443n |= Integer.MIN_VALUE;
        return w9.F(this.f189442m, null, null, null, null, null, this);
    }
}
