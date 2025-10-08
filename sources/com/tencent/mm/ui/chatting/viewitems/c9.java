package com.tencent.mm.ui.chatting.viewitems;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class c9 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f190708d;

    /* renamed from: e */
    public final /* synthetic */ i9 f190709e;

    /* renamed from: f */
    public int f190710f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c9(i9 i9Var, Continuation continuation) {
        super(continuation);
        this.f190709e = i9Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f190708d = obj;
        this.f190710f |= Integer.MIN_VALUE;
        return i9.a(this.f190709e, null, null, null, this);
    }
}
