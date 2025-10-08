package com.tencent.mm.plugin.finder.live.widget;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class m3 extends vh5.d {

    /* renamed from: d */
    public Object f112470d;

    /* renamed from: e */
    public Object f112471e;

    /* renamed from: f */
    public /* synthetic */ Object f112472f;

    /* renamed from: g */
    public final /* synthetic */ o3 f112473g;

    /* renamed from: h */
    public int f112474h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3(o3 o3Var, Continuation continuation) {
        super(continuation);
        this.f112473g = o3Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f112472f = obj;
        this.f112474h |= Integer.MIN_VALUE;
        return o3.b(this.f112473g, null, this);
    }
}
