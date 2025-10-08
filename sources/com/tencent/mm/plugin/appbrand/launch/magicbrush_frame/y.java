package com.tencent.mm.plugin.appbrand.launch.magicbrush_frame;

import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class y extends vh5.d {

    /* renamed from: d */
    public Object f79448d;

    /* renamed from: e */
    public Object f79449e;

    /* renamed from: f */
    public Object f79450f;

    /* renamed from: g */
    public /* synthetic */ Object f79451g;

    /* renamed from: h */
    public final /* synthetic */ z f79452h;

    /* renamed from: i */
    public int f79453i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(z zVar, Continuation continuation) {
        super(continuation);
        this.f79452h = zVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f79451g = obj;
        this.f79453i |= Integer.MIN_VALUE;
        return this.f79452h.a(null, this);
    }
}
