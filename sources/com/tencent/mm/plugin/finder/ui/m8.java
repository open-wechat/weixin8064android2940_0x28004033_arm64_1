package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.plugin.finder.live.widget.or;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.cv0;

/* loaded from: classes9.dex */
public final class m8 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f121815d;

    /* renamed from: e */
    public int f121816e;

    /* renamed from: f */
    public final /* synthetic */ FinderLivePostHelperUI f121817f;

    /* renamed from: g */
    public final /* synthetic */ int f121818g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m8(FinderLivePostHelperUI finderLivePostHelperUI, int i16, Continuation continuation) {
        super(2, continuation);
        this.f121817f = finderLivePostHelperUI;
        this.f121818g = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m8(this.f121817f, this.f121818g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kd2.g0 g0Var;
        cv0 cv0Var;
        cv0 cv0Var2;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f121816e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kd2.g0 g0Var2 = new kd2.g0(this.f121817f, 0, 0L, 6, null);
            this.f121815d = g0Var2;
            this.f121816e = 1;
            Object objD = g0Var2.d(this);
            if (objD == aVar) {
                return aVar;
            }
            g0Var = g0Var2;
            obj = objD;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g0Var = (kd2.g0) this.f121815d;
            ResultKt.throwOnFailure(obj);
        }
        kd2.h hVar = (kd2.h) obj;
        boolean zA = g0Var.a(hVar);
        FinderLivePostHelperUI finderLivePostHelperUI = this.f121817f;
        if (zA) {
            StringBuilder sb6 = new StringBuilder("refresh2 user_flag:");
            sb6.append((hVar == null || (cv0Var2 = hVar.f288477c) == null) ? null : new Integer(cv0Var2.f396792f));
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostHelperUI", sb6.toString(), null);
            or orVar = finderLivePostHelperUI.f120939t;
            if (orVar == null) {
                kotlin.jvm.internal.o.o("precheck");
                throw null;
            }
            orVar.f112736f = (hVar == null || (cv0Var = hVar.f288477c) == null) ? orVar.f112736f : cv0Var.f396792f;
            orVar.b();
            or orVar2 = finderLivePostHelperUI.f120939t;
            if (orVar2 == null) {
                kotlin.jvm.internal.o.o("precheck");
                throw null;
            }
            orVar2.f();
            orVar2.c();
            orVar2.e(orVar2.f112738h);
            orVar2.d();
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostHelperUI", "refreshResp2 failed", null);
            or orVar3 = finderLivePostHelperUI.f120939t;
            if (orVar3 == null) {
                kotlin.jvm.internal.o.o("precheck");
                throw null;
            }
            orVar3.g(true, this.f121818g);
        }
        return oh5.f0.f319900a;
    }
}
