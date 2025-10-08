package com.tencent.mm.plugin.finder.viewmodel.component;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ff extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f126354d;

    /* renamed from: e, reason: collision with root package name */
    public Object f126355e;

    /* renamed from: f, reason: collision with root package name */
    public Object f126356f;

    /* renamed from: g, reason: collision with root package name */
    public int f126357g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f126358h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ jf f126359i;

    /* renamed from: m, reason: collision with root package name */
    public int f126360m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ff(jf jfVar, Continuation continuation) {
        super(continuation);
        this.f126359i = jfVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f126358h = obj;
        this.f126360m |= Integer.MIN_VALUE;
        return jf.B3(this.f126359i, this);
    }
}
