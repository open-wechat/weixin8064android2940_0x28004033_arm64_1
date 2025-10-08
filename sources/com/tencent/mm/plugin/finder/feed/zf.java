package com.tencent.mm.plugin.finder.feed;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class zf extends vh5.d {

    /* renamed from: d */
    public Object f105420d;

    /* renamed from: e */
    public Object f105421e;

    /* renamed from: f */
    public Object f105422f;

    /* renamed from: g */
    public Object f105423g;

    /* renamed from: h */
    public long f105424h;

    /* renamed from: i */
    public /* synthetic */ Object f105425i;

    /* renamed from: m */
    public final /* synthetic */ bg f105426m;

    /* renamed from: n */
    public int f105427n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zf(bg bgVar, Continuation continuation) {
        super(continuation);
        this.f105426m = bgVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f105425i = obj;
        this.f105427n |= Integer.MIN_VALUE;
        return this.f105426m.D3(0L, null, 0L, null, this);
    }
}
