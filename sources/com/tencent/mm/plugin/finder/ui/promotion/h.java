package com.tencent.mm.plugin.finder.ui.promotion;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class h extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f121938d;

    /* renamed from: e */
    public final /* synthetic */ t f121939e;

    /* renamed from: f */
    public int f121940f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(t tVar, Continuation continuation) {
        super(continuation);
        this.f121939e = tVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f121938d = obj;
        this.f121940f |= Integer.MIN_VALUE;
        Object objB3 = t.B3(this.f121939e, this);
        return objB3 == uh5.a.f373049d ? objB3 : Result.m310boximpl(objB3);
    }
}
