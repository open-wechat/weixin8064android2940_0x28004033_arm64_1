package com.tencent.mm.plugin.finder.viewmodel.component;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class dc extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f126090d;

    /* renamed from: e, reason: collision with root package name */
    public Object f126091e;

    /* renamed from: f, reason: collision with root package name */
    public Object f126092f;

    /* renamed from: g, reason: collision with root package name */
    public Object f126093g;

    /* renamed from: h, reason: collision with root package name */
    public int f126094h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f126095i;

    /* renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f126096m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ xc f126097n;

    /* renamed from: o, reason: collision with root package name */
    public int f126098o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dc(xc xcVar, Continuation continuation) {
        super(continuation);
        this.f126097n = xcVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f126096m = obj;
        this.f126098o |= Integer.MIN_VALUE;
        return xc.B3(this.f126097n, 0, null, null, null, false, this);
    }
}
