package com.tencent.mm.feature.finder.live;

import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class v5 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f63109d;

    /* renamed from: e, reason: collision with root package name */
    public Object f63110e;

    /* renamed from: f, reason: collision with root package name */
    public Object f63111f;

    /* renamed from: g, reason: collision with root package name */
    public Object f63112g;

    /* renamed from: h, reason: collision with root package name */
    public long f63113h;

    /* renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f63114i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ z5 f63115m;

    /* renamed from: n, reason: collision with root package name */
    public int f63116n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v5(z5 z5Var, Continuation continuation) {
        super(continuation);
        this.f63115m = z5Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f63114i = obj;
        this.f63116n |= Integer.MIN_VALUE;
        return z5.aa(this.f63115m, null, null, 0L, this);
    }
}
