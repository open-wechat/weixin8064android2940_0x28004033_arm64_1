package com.tencent.mm.plugin.mv.ui.uic;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class a4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xa3.q f142210d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a4(xa3.q qVar, Continuation continuation) {
        super(2, continuation);
        this.f142210d = qVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a4(this.f142210d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        xa3.o oVar = this.f142210d.f421956n;
        if (oVar != null) {
            return oVar.e();
        }
        return null;
    }
}
