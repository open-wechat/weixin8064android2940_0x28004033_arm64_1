package com.tencent.mm.plugin.finder.viewmodel.component;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class rc extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f127656d;

    /* renamed from: e, reason: collision with root package name */
    public Object f127657e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f127658f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ xc f127659g;

    /* renamed from: h, reason: collision with root package name */
    public int f127660h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rc(xc xcVar, Continuation continuation) {
        super(continuation);
        this.f127659g = xcVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f127658f = obj;
        this.f127660h |= Integer.MIN_VALUE;
        return xc.C3(this.f127659g, null, 0, null, this);
    }
}
