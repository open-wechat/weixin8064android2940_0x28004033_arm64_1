package com.tencent.mm.plugin.finder.live.widget;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class dd extends vh5.d {

    /* renamed from: d */
    public Object f111563d;

    /* renamed from: e */
    public int f111564e;

    /* renamed from: f */
    public int f111565f;

    /* renamed from: g */
    public /* synthetic */ Object f111566g;

    /* renamed from: h */
    public final /* synthetic */ fd f111567h;

    /* renamed from: i */
    public int f111568i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dd(fd fdVar, Continuation continuation) {
        super(continuation);
        this.f111567h = fdVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f111566g = obj;
        this.f111568i |= Integer.MIN_VALUE;
        return this.f111567h.i(0, 0, false, this);
    }
}
