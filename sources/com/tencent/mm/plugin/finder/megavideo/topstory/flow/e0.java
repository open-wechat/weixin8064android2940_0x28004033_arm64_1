package com.tencent.mm.plugin.finder.megavideo.topstory.flow;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class e0 extends vh5.d {

    /* renamed from: d */
    public Object f113995d;

    /* renamed from: e */
    public /* synthetic */ Object f113996e;

    /* renamed from: f */
    public final /* synthetic */ g0 f113997f;

    /* renamed from: g */
    public int f113998g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(g0 g0Var, Continuation continuation) {
        super(continuation);
        this.f113997f = g0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f113996e = obj;
        this.f113998g |= Integer.MIN_VALUE;
        return this.f113997f.f(null, 0L, this);
    }
}
