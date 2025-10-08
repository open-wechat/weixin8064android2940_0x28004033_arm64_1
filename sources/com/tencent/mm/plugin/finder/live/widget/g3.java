package com.tencent.mm.plugin.finder.live.widget;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class g3 extends vh5.d {

    /* renamed from: d */
    public Object f111856d;

    /* renamed from: e */
    public /* synthetic */ Object f111857e;

    /* renamed from: f */
    public final /* synthetic */ o3 f111858f;

    /* renamed from: g */
    public int f111859g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g3(o3 o3Var, Continuation continuation) {
        super(continuation);
        this.f111858f = o3Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f111857e = obj;
        this.f111859g |= Integer.MIN_VALUE;
        return this.f111858f.c(null, this);
    }
}
