package com.tencent.mm.ui.chatting.gallery;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class f9 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f188915d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f9(com.tencent.mm.storage.i8 i8Var, Continuation continuation) {
        super(2, continuation);
        this.f188915d = i8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f9(this.f188915d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        return m0.s(this.f188915d);
    }
}
