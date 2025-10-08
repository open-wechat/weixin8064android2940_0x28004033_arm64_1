package com.tencent.mm.plugin.teenmode.ui;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class j6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f163137d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.j f163138e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TeenModePrivatePwdUI f163139f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j6(kotlinx.coroutines.flow.j jVar, TeenModePrivatePwdUI teenModePrivatePwdUI, Continuation continuation) {
        super(2, continuation);
        this.f163138e = jVar;
        this.f163139f = teenModePrivatePwdUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j6(this.f163138e, this.f163139f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f163137d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.flow.j jVarM = kotlinx.coroutines.flow.l.m(this.f163138e, kotlinx.coroutines.internal.b0.f293133a);
            i6 i6Var = new i6(this.f163139f);
            this.f163137d = 1;
            if (jVarM.a(i6Var, this) == aVar) {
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
