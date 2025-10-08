package com.tencent.mm.plugin.finder.viewmodel.component;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class iw extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f126708d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f126709e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ mw f126710f;

    /* renamed from: g, reason: collision with root package name */
    public int f126711g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iw(mw mwVar, Continuation continuation) {
        super(continuation);
        this.f126710f = mwVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f126709e = obj;
        this.f126711g |= Integer.MIN_VALUE;
        return mw.B3(this.f126710f, null, null, null, null, this);
    }
}
