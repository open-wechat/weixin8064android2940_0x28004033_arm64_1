package com.tencent.mm.plugin.finder.playlist;

import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class a1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f115348d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t1 f115349e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f115350f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Long f115351g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(di5.l lVar, t1 t1Var, List list, Long l16, Continuation continuation) {
        super(2, continuation);
        this.f115348d = lVar;
        this.f115349e = t1Var;
        this.f115350f = list;
        this.f115351g = l16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a1(this.f115348d, this.f115349e, this.f115350f, this.f115351g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        a1 a1Var = (a1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        a1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        List list = this.f115350f;
        di5.l lVar = this.f115348d;
        t1 t1Var = this.f115349e;
        if (lVar == null) {
            t1Var.f115525b.f115399a.addAll(list);
            m0 m0Var = t1Var.f115528e;
            if (m0Var == null) {
                kotlin.jvm.internal.o.o("viewCallBack");
                throw null;
            }
            m0Var.u();
            if (t1Var.f115525b.f115399a.isEmpty()) {
                m0 m0Var2 = t1Var.f115528e;
                if (m0Var2 == null) {
                    kotlin.jvm.internal.o.o("viewCallBack");
                    throw null;
                }
                m0Var2.z();
            } else {
                t1Var.r(true);
            }
        } else {
            t1Var.f115525b.f115399a.clear();
            f2 f2Var = t1Var.f115525b;
            f2Var.f115399a.addAll(list);
            t1Var.r(false);
            if (f2Var.f115399a.isEmpty()) {
                m0 m0Var3 = t1Var.f115528e;
                if (m0Var3 == null) {
                    kotlin.jvm.internal.o.o("viewCallBack");
                    throw null;
                }
                m0Var3.A(new z0(t1Var, this.f115351g, lVar));
                lVar.invoke(Boolean.FALSE);
            } else {
                lVar.invoke(Boolean.TRUE);
            }
        }
        return oh5.f0.f319900a;
    }
}
