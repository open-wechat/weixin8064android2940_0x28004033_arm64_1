package com.tencent.mm.ui.chatting.gallery;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class e9 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ aw0.t2 f188892d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e9(aw0.t2 t2Var, Continuation continuation) {
        super(2, continuation);
        this.f188892d = t2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e9(this.f188892d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        return aw0.t2.c(this.f188892d.g());
    }
}
