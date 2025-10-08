package com.tencent.mm.ui.chatting.viewitems;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class s9 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f192379d;

    /* renamed from: e */
    public final /* synthetic */ y9 f192380e;

    /* renamed from: f */
    public int f192381f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s9(y9 y9Var, Continuation continuation) {
        super(continuation);
        this.f192380e = y9Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f192379d = obj;
        this.f192381f |= Integer.MIN_VALUE;
        return y9.a(this.f192380e, null, null, null, this);
    }
}
