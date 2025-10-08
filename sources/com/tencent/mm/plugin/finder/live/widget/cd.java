package com.tencent.mm.plugin.finder.live.widget;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class cd extends vh5.d {

    /* renamed from: d */
    public Object f111430d;

    /* renamed from: e */
    public Object f111431e;

    /* renamed from: f */
    public Object f111432f;

    /* renamed from: g */
    public /* synthetic */ Object f111433g;

    /* renamed from: h */
    public final /* synthetic */ fd f111434h;

    /* renamed from: i */
    public int f111435i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cd(fd fdVar, Continuation continuation) {
        super(continuation);
        this.f111434h = fdVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f111433g = obj;
        this.f111435i |= Integer.MIN_VALUE;
        return this.f111434h.h(null, false, null, this);
    }
}
