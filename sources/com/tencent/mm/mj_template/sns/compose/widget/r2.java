package com.tencent.mm.mj_template.sns.compose.widget;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.ow5;

/* loaded from: classes6.dex */
public final class r2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f66102d;

    /* renamed from: e, reason: collision with root package name */
    public Object f66103e;

    /* renamed from: f, reason: collision with root package name */
    public int f66104f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ s2 f66105g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ow5 f66106h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r2(s2 s2Var, ow5 ow5Var, Continuation continuation) {
        super(2, continuation);
        this.f66105g = s2Var;
        this.f66106h = ow5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r2(this.f66105g, this.f66106h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        rs0.h hVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f66104f;
        s2 s2Var = this.f66105g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            rs0.h hVar2 = s2Var.f66127r;
            if (hVar2 != null) {
                this.f66104f = 1;
                if (hVar2.d(this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s2Var = (s2) this.f66103e;
                hVar = (rs0.h) this.f66102d;
                ResultKt.throwOnFailure(obj);
                s2Var.f66127r = hVar;
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        String music_url = this.f66106h.f406855e;
        kotlin.jvm.internal.o.f(music_url, "music_url");
        rs0.h hVar3 = new rs0.h(music_url, r1.f406856f, 0L, 4, null);
        di5.p pVar = s2Var.f66118f;
        Boolean bool = Boolean.TRUE;
        pVar.invoke(bool, bool);
        this.f66102d = hVar3;
        this.f66103e = s2Var;
        this.f66104f = 2;
        if (hVar3.c(this) == aVar) {
            return aVar;
        }
        hVar = hVar3;
        s2Var.f66127r = hVar;
        return oh5.f0.f319900a;
    }
}
