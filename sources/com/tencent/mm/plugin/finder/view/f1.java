package com.tencent.mm.plugin.finder.view;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class f1 extends vh5.d {

    /* renamed from: d */
    public Object f124164d;

    /* renamed from: e */
    public Object f124165e;

    /* renamed from: f */
    public Object f124166f;

    /* renamed from: g */
    public Object f124167g;

    /* renamed from: h */
    public Object f124168h;

    /* renamed from: i */
    public Object f124169i;

    /* renamed from: m */
    public Object f124170m;

    /* renamed from: n */
    public Object f124171n;

    /* renamed from: o */
    public Object f124172o;

    /* renamed from: p */
    public int f124173p;

    /* renamed from: q */
    public /* synthetic */ Object f124174q;

    /* renamed from: r */
    public final /* synthetic */ m1 f124175r;

    /* renamed from: s */
    public int f124176s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(m1 m1Var, Continuation continuation) {
        super(continuation);
        this.f124175r = m1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f124174q = obj;
        this.f124176s |= Integer.MIN_VALUE;
        return this.f124175r.a(null, null, null, null, 0, null, this);
    }
}
