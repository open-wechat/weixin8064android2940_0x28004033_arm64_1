package com.tencent.mm.plugin.finder.live.viewmodel;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class s2 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f110932d;

    /* renamed from: e, reason: collision with root package name */
    public Object f110933e;

    /* renamed from: f, reason: collision with root package name */
    public Object f110934f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f110935g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ z2 f110936h;

    /* renamed from: i, reason: collision with root package name */
    public int f110937i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(z2 z2Var, Continuation continuation) {
        super(continuation);
        this.f110936h = z2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f110935g = obj;
        this.f110937i |= Integer.MIN_VALUE;
        return this.f110936h.C3(this);
    }
}
