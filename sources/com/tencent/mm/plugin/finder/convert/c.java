package com.tencent.mm.plugin.finder.convert;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.dz0;
import wq4.ez0;

/* loaded from: classes2.dex */
public final class c extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f97473d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f97474e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f97475f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f97476g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.g0 f97477h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f97478i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(String str, kotlin.jvm.internal.f0 f0Var, kotlin.jvm.internal.f0 f0Var2, kotlin.jvm.internal.g0 g0Var, kotlin.jvm.internal.f0 f0Var3, Continuation continuation) {
        super(2, continuation);
        this.f97474e = str;
        this.f97475f = f0Var;
        this.f97476g = f0Var2;
        this.f97477h = g0Var;
        this.f97478i = f0Var3;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f97474e, this.f97475f, this.f97476g, this.f97477h, this.f97478i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f97473d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            bv4.m mVarC = bv4.n0.c(jb0.v.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            this.f97473d = 1;
            com.tencent.mm.modelbase.i iVar = new com.tencent.mm.modelbase.i();
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            dz0 dz0Var = new dz0();
            dz0Var.set(2, this.f97474e);
            dz0Var.set(3, ah0.b0.h(null));
            lVar.f66574a = dz0Var;
            lVar.f66575b = new ez0();
            lVar.f66577d = 11196;
            lVar.f66576c = "/cgi-bin/micromsg-bin/findergetaigctaskresult";
            lVar.f66578e = 0;
            lVar.f66579f = 0;
            iVar.k(lVar.a());
            obj = ch0.h.b(iVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        this.f97475f.f292775d = ((ez0) fVar.f66523d).getInteger(7);
        this.f97476g.f292775d = ((ez0) fVar.f66523d).getInteger(6);
        this.f97477h.f292780d = ((ez0) fVar.f66523d).getInteger(1) * 1000;
        this.f97478i.f292775d = ((ez0) fVar.f66523d).getInteger(2);
        return oh5.f0.f319900a;
    }
}
