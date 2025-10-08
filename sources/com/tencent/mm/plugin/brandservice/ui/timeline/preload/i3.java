package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class i3 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f88951d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f88952e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j3 f88953f;

    /* renamed from: g, reason: collision with root package name */
    public int f88954g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3(j3 j3Var, Continuation continuation) {
        super(continuation);
        this.f88953f = j3Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f88952e = obj;
        this.f88954g |= Integer.MIN_VALUE;
        return this.f88953f.k(null, null, this);
    }
}
