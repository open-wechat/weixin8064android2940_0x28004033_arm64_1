package com.tencent.mm.storage;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class z extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f184802d;

    /* renamed from: e, reason: collision with root package name */
    public Object f184803e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f184804f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ j0 f184805g;

    /* renamed from: h, reason: collision with root package name */
    public int f184806h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(j0 j0Var, Continuation continuation) {
        super(continuation);
        this.f184805g = j0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f184804f = obj;
        this.f184806h |= Integer.MIN_VALUE;
        return j0.e(this.f184805g, false, null, this);
    }
}
