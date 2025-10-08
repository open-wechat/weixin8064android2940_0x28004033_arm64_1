package com.tencent.mm.feature.finder.live;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class c3 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f62776d;

    /* renamed from: e, reason: collision with root package name */
    public Object f62777e;

    /* renamed from: f, reason: collision with root package name */
    public Object f62778f;

    /* renamed from: g, reason: collision with root package name */
    public Object f62779g;

    /* renamed from: h, reason: collision with root package name */
    public Object f62780h;

    /* renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f62781i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ v4 f62782m;

    /* renamed from: n, reason: collision with root package name */
    public int f62783n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3(v4 v4Var, Continuation continuation) {
        super(continuation);
        this.f62782m = v4Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f62781i = obj;
        this.f62783n |= Integer.MIN_VALUE;
        return this.f62782m.Sa(null, null, this);
    }
}
