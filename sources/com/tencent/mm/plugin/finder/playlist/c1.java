package com.tencent.mm.plugin.finder.playlist;

import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class c1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t1 f115371d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f115372e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(t1 t1Var, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f115371d = t1Var;
        this.f115372e = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c1(this.f115371d, this.f115372e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        c1 c1Var = (c1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        c1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        t1 t1Var = this.f115371d;
        m0 m0Var = t1Var.f115528e;
        if (m0Var == null) {
            kotlin.jvm.internal.o.o("viewCallBack");
            throw null;
        }
        m0Var.u();
        m0 m0Var2 = t1Var.f115528e;
        if (m0Var2 == null) {
            kotlin.jvm.internal.o.o("viewCallBack");
            throw null;
        }
        m0Var2.A(new b1(t1Var));
        di5.l lVar = this.f115372e;
        if (lVar != null) {
            t1Var.f115525b.f115399a.clear();
            WxRecyclerAdapter wxRecyclerAdapter = t1Var.f115529f;
            if (wxRecyclerAdapter == null) {
                kotlin.jvm.internal.o.o("adapter");
                throw null;
            }
            wxRecyclerAdapter.notifyDataSetChanged();
            lVar.invoke(Boolean.FALSE);
        }
        return oh5.f0.f319900a;
    }
}
