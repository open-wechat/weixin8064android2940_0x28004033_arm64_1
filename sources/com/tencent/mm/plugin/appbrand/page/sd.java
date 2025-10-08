package com.tencent.mm.plugin.appbrand.page;

import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class sd extends vh5.d {

    /* renamed from: d */
    public Object f81992d;

    /* renamed from: e */
    public Object f81993e;

    /* renamed from: f */
    public boolean f81994f;

    /* renamed from: g */
    public /* synthetic */ Object f81995g;

    /* renamed from: h */
    public final /* synthetic */ zd f81996h;

    /* renamed from: i */
    public int f81997i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sd(zd zdVar, Continuation continuation) {
        super(continuation);
        this.f81996h = zdVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f81995g = obj;
        this.f81997i |= Integer.MIN_VALUE;
        return this.f81996h.a(0L, null, false, this);
    }
}
