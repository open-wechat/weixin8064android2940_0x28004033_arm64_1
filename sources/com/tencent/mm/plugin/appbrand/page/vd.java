package com.tencent.mm.plugin.appbrand.page;

import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class vd extends vh5.d {

    /* renamed from: d */
    public Object f82073d;

    /* renamed from: e */
    public Object f82074e;

    /* renamed from: f */
    public boolean f82075f;

    /* renamed from: g */
    public long f82076g;

    /* renamed from: h */
    public /* synthetic */ Object f82077h;

    /* renamed from: i */
    public final /* synthetic */ zd f82078i;

    /* renamed from: m */
    public int f82079m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vd(zd zdVar, Continuation continuation) {
        super(continuation);
        this.f82078i = zdVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f82077h = obj;
        this.f82079m |= Integer.MIN_VALUE;
        return this.f82078i.b(null, null, false, this);
    }
}
