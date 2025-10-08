package com.tencent.mm.mj_template.sns.compose.widget;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class u0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f66149d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f66150e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c1 f66151f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(int i16, c1 c1Var, Continuation continuation) {
        super(2, continuation);
        this.f66150e = i16;
        this.f66151f = c1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u0(this.f66150e, this.f66151f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f66149d;
        c1 c1Var = this.f66151f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTemplate.MoreTemplateBottomSheetState", "JumpTemplateOnShownSheet " + this.f66150e, null);
            b1.r1 r1Var = c1Var.f65783p;
            int i17 = this.f66150e;
            this.f66149d = 1;
            if (b1.r1.g(r1Var, i17, 0, this, 2, null) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        c1Var.f65779l = "";
        return oh5.f0.f319900a;
    }
}
