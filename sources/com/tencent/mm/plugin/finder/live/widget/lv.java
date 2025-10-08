package com.tencent.mm.plugin.finder.live.widget;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class lv extends vh5.d {

    /* renamed from: d */
    public Object f112446d;

    /* renamed from: e */
    public int f112447e;

    /* renamed from: f */
    public int f112448f;

    /* renamed from: g */
    public /* synthetic */ Object f112449g;

    /* renamed from: h */
    public final /* synthetic */ nv f112450h;

    /* renamed from: i */
    public int f112451i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lv(nv nvVar, Continuation continuation) {
        super(continuation);
        this.f112450h = nvVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f112449g = obj;
        this.f112451i |= Integer.MIN_VALUE;
        return this.f112450h.i(0, 0, false, this);
    }
}
