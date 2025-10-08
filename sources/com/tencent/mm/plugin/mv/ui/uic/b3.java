package com.tencent.mm.plugin.mv.ui.uic;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class b3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f142231d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.j f142232e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c3 f142233f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b3(kotlinx.coroutines.flow.j jVar, c3 c3Var, Continuation continuation) {
        super(2, continuation);
        this.f142232e = jVar;
        this.f142233f = c3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b3(this.f142232e, this.f142233f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f142231d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            a3 a3Var = new a3(this.f142233f);
            this.f142231d = 1;
            if (this.f142232e.a(a3Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
