package com.tencent.mm.plugin.teenmode.ui;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class q5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f163210d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.j f163211e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f163212f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ TeenModeGuardianInfoUI f163213g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q5(kotlinx.coroutines.flow.j jVar, com.tencent.mm.ui.widget.dialog.r3 r3Var, TeenModeGuardianInfoUI teenModeGuardianInfoUI, Continuation continuation) {
        super(2, continuation);
        this.f163211e = jVar;
        this.f163212f = r3Var;
        this.f163213g = teenModeGuardianInfoUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q5(this.f163211e, this.f163212f, this.f163213g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f163210d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            p5 p5Var = new p5(this.f163212f, this.f163213g);
            this.f163210d = 1;
            if (this.f163211e.a(p5Var, this) == aVar) {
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
