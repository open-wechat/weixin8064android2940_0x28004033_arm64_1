package com.tencent.mm.plugin.finder.assist;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class c7 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f96585d;

    /* renamed from: e, reason: collision with root package name */
    public Object f96586e;

    /* renamed from: f, reason: collision with root package name */
    public Object f96587f;

    /* renamed from: g, reason: collision with root package name */
    public Object f96588g;

    /* renamed from: h, reason: collision with root package name */
    public Object f96589h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f96590i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f96591m;

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f96592n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ r7 f96593o;

    /* renamed from: p, reason: collision with root package name */
    public int f96594p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c7(r7 r7Var, Continuation continuation) {
        super(continuation);
        this.f96593o = r7Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f96592n = obj;
        this.f96594p |= Integer.MIN_VALUE;
        return this.f96593o.B(null, null, null, null, false, false, this);
    }
}
