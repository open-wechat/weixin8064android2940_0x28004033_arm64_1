package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class zs extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f109327d;

    /* renamed from: e, reason: collision with root package name */
    public Object f109328e;

    /* renamed from: f, reason: collision with root package name */
    public Object f109329f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f109330g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ bu f109331h;

    /* renamed from: i, reason: collision with root package name */
    public int f109332i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zs(bu buVar, Continuation continuation) {
        super(continuation);
        this.f109331h = buVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f109330g = obj;
        this.f109332i |= Integer.MIN_VALUE;
        return bu.t1(this.f109331h, this);
    }
}
