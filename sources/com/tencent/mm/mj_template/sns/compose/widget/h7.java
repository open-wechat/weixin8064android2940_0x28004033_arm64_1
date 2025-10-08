package com.tencent.mm.mj_template.sns.compose.widget;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class h7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f65877d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l5 f65878e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l7 f65879f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h7(l5 l5Var, l7 l7Var, Continuation continuation) {
        super(2, continuation);
        this.f65878e = l5Var;
        this.f65879f = l7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h7(this.f65878e, this.f65879f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f65877d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            StringBuilder sb6 = new StringBuilder("onTemplateSelected: ");
            l5 l5Var = this.f65878e;
            sb6.append(l5Var.f65955a);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTemplate.SnsTemplateListState", sb6.toString(), null);
            g7 g7Var = new g7(this.f65879f, l5Var, null);
            this.f65877d = 1;
            if (kotlinx.coroutines.y3.c(60000L, g7Var, this) == aVar) {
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
