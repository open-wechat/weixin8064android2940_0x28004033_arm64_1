package com.tencent.mm.plugin.webview.webcompt;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class l extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f177663d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f177664e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h0 f177665f;

    /* renamed from: g, reason: collision with root package name */
    public int f177666g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(h0 h0Var, Continuation continuation) {
        super(continuation);
        this.f177665f = h0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f177664e = obj;
        this.f177666g |= Integer.MIN_VALUE;
        return this.f177665f.d(this);
    }
}
