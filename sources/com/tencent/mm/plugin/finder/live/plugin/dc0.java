package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class dc0 extends vh5.d {

    /* renamed from: d */
    public Object f106365d;

    /* renamed from: e */
    public Object f106366e;

    /* renamed from: f */
    public Object f106367f;

    /* renamed from: g */
    public /* synthetic */ Object f106368g;

    /* renamed from: h */
    public final /* synthetic */ uc0 f106369h;

    /* renamed from: i */
    public int f106370i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dc0(uc0 uc0Var, Continuation continuation) {
        super(continuation);
        this.f106369h = uc0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f106368g = obj;
        this.f106370i |= Integer.MIN_VALUE;
        return uc0.s1(this.f106369h, this);
    }
}
