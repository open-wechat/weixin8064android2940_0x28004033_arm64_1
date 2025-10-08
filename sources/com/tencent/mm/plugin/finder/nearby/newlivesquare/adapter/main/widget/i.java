package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.widget;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class i extends vh5.d {

    /* renamed from: d */
    public Object f115118d;

    /* renamed from: e */
    public Object f115119e;

    /* renamed from: f */
    public long f115120f;

    /* renamed from: g */
    public /* synthetic */ Object f115121g;

    /* renamed from: h */
    public final /* synthetic */ l f115122h;

    /* renamed from: i */
    public int f115123i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(l lVar, Continuation continuation) {
        super(continuation);
        this.f115122h = lVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f115121g = obj;
        this.f115123i |= Integer.MIN_VALUE;
        return l.a(this.f115122h, this);
    }
}
