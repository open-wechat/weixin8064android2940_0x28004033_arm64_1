package com.tencent.mm.plugin.finder.view;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class l1 extends vh5.d {

    /* renamed from: d */
    public Object f124526d;

    /* renamed from: e */
    public Object f124527e;

    /* renamed from: f */
    public Object f124528f;

    /* renamed from: g */
    public Object f124529g;

    /* renamed from: h */
    public Object f124530h;

    /* renamed from: i */
    public Object f124531i;

    /* renamed from: m */
    public int f124532m;

    /* renamed from: n */
    public /* synthetic */ Object f124533n;

    /* renamed from: o */
    public final /* synthetic */ m1 f124534o;

    /* renamed from: p */
    public int f124535p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(m1 m1Var, Continuation continuation) {
        super(continuation);
        this.f124534o = m1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f124533n = obj;
        this.f124535p |= Integer.MIN_VALUE;
        return this.f124534o.e(null, null, null, 0, this);
    }
}
