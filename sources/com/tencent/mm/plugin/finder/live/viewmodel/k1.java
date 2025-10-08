package com.tencent.mm.plugin.finder.live.viewmodel;

import dz0.pa;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import pp2.qa;

/* loaded from: classes.dex */
public final class k1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f110718d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l1 f110719e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f110720f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(l1 l1Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f110719e = l1Var;
        this.f110720f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k1(this.f110719e, this.f110720f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f110718d;
        l1 l1Var = this.f110719e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            k12.b bVar = k12.b.f285577e;
            int i17 = l1Var.f110755g;
            this.f110718d = 1;
            if (bVar.Q0(i17, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ((Result) obj).getValue();
        }
        q12.b bVarV2 = k12.a.v2(k12.b.f285577e, false, 1, null);
        boolean z16 = bVarV2 != null && bVarV2.E0();
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderLiveVerifyUIC", "prepare() checkAccountMaster failed", null);
            md2.j4.f304079a.O();
            com.tencent.mm.plugin.finder.assist.i9 i9Var = l1Var.f110752d;
            if (i9Var != null) {
                i9Var.b();
            }
            l1Var.getActivity().finish();
            return f0Var;
        }
        com.tencent.mm.plugin.finder.assist.i9 i9Var2 = l1Var.f110752d;
        if (i9Var2 != null) {
            i9Var2.b();
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22385, new Integer(5), new Long(System.currentTimeMillis()));
        bv4.m mVarC = bv4.n0.c(qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa qaVar = (qa) mVarC;
        kd2.g0 g0Var = l1Var.f110753e;
        qa.te(qaVar, 3, g0Var.f288469b, g0Var.f288470c, null, 8, null);
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        bv4.m mVarC2 = bv4.n0.c(pa.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        pa.vd((pa) mVarC2, l1Var.getActivity(), this.f110720f, new h1(c0Var, l1Var), i1.f110690d, new j1(c0Var, l1Var), false, 32, null);
        return f0Var;
    }
}
