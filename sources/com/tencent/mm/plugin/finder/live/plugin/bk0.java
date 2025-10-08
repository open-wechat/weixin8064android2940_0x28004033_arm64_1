package com.tencent.mm.plugin.finder.live.plugin;

import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.sn1;

/* loaded from: classes.dex */
public final class bk0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f106114d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ mk0 f106115e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bk0(m82.h hVar, Continuation continuation, mk0 mk0Var) {
        super(2, continuation);
        this.f106114d = hVar;
        this.f106115e = mk0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new bk0(this.f106114d, continuation, this.f106115e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        bk0 bk0Var = (bk0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        bk0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        LinkedList list;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        sn1 sn1Var = (sn1) ((m82.i) this.f106114d).f303345b;
        boolean z16 = (sn1Var == null || (list = sn1Var.getList(1)) == null || !(list.isEmpty() ^ true)) ? false : true;
        mk0 mk0Var = this.f106115e;
        mk0Var.f107456v = z16;
        md2.k4 k4Var = md2.k4.f304092a;
        boolean zA1 = k4Var.A1();
        oh5.g gVar = mk0Var.f107452r;
        oh5.g gVar2 = mk0Var.f107453s;
        if (zA1) {
            ((ne2.c) ((oh5.n) gVar).getValue()).w().postValue(sn1Var);
            if (!qb2.nc.f334681a.x()) {
                mk0Var.u1().B();
                mk0Var.u1().C(sn1Var != null ? sn1Var.getList(1) : null);
            }
        } else {
            ((ne2.h) ((oh5.n) gVar2).getValue()).w().postValue(sn1Var);
        }
        ne2.a aVarU1 = k4Var.A1() ? qb2.nc.f334681a.x() ? (mk0Var.f107455u != xb5.t.f422309e || mk0Var.f107456v) ? (ne2.c) ((oh5.n) gVar).getValue() : mk0Var.u1() : mk0Var.u1() : (ne2.h) ((oh5.n) gVar2).getValue();
        xb5.t scene = mk0Var.f107455u;
        aVarU1.getClass();
        kotlin.jvm.internal.o.g(scene, "scene");
        aVarU1.f310729m = scene;
        aVarU1.u();
        return oh5.f0.f319900a;
    }
}
