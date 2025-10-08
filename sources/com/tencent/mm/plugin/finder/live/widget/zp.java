package com.tencent.mm.plugin.finder.live.widget;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class zp extends vh5.d {

    /* renamed from: d */
    public Object f113824d;

    /* renamed from: e */
    public /* synthetic */ Object f113825e;

    /* renamed from: f */
    public final /* synthetic */ dq f113826f;

    /* renamed from: g */
    public int f113827g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zp(dq dqVar, Continuation continuation) {
        super(continuation);
        this.f113826f = dqVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f113825e = obj;
        this.f113827g |= Integer.MIN_VALUE;
        return dq.O3(this.f113826f, false, null, this);
    }
}
