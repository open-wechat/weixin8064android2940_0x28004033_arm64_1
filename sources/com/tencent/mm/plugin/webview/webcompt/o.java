package com.tencent.mm.plugin.webview.webcompt;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class o extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f177679d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f177680e;

    /* renamed from: f, reason: collision with root package name */
    public int f177681f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(h0 h0Var, Continuation continuation) {
        super(continuation);
        this.f177680e = h0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f177679d = obj;
        this.f177681f |= Integer.MIN_VALUE;
        return h0.a(this.f177680e, this);
    }
}
