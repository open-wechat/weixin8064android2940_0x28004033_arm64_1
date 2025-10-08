package com.tencent.mm.plugin.appbrand.launch.magicbrush_frame;

import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class d extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f79393d;

    /* renamed from: e */
    public final /* synthetic */ m f79394e;

    /* renamed from: f */
    public int f79395f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(m mVar, Continuation continuation) {
        super(continuation);
        this.f79394e = mVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f79393d = obj;
        this.f79395f |= Integer.MIN_VALUE;
        return this.f79394e.b(null, this);
    }
}
