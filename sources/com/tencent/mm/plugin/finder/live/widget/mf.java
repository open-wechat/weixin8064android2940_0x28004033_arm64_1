package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.ba1;
import wq4.lj1;

/* loaded from: classes.dex */
public final class mf extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f112500d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ eg f112501e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mf(m82.h hVar, Continuation continuation, eg egVar) {
        super(2, continuation);
        this.f112500d = hVar;
        this.f112501e = egVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new mf(this.f112500d, continuation, this.f112501e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        mf mfVar = (mf) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        mfVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        List list;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        lj1 lj1Var = (lj1) ((m82.i) this.f112500d).f303345b;
        int size = lj1Var.getList(1).size();
        eg egVar = this.f112501e;
        if (size > 0) {
            egVar.f111697x.setText(R.string.f46527ye);
            qb2.nc ncVar = qb2.nc.f334681a;
            zd2.f2 f2Var = (zd2.f2) ncVar.i(zd2.f2.class);
            if (f2Var != null && (list = f2Var.f443771n) != null) {
                LinkedList list2 = lj1Var.getList(1);
                kotlin.jvm.internal.o.f(list2, "getCustom_gifts(...)");
                ((ArrayList) list).addAll(list2);
            }
            zd2.f2 f2Var2 = (zd2.f2) ncVar.i(zd2.f2.class);
            if (f2Var2 != null) {
                f2Var2.f443772o = (ba1) lj1Var.getCustom(2);
            }
        } else {
            egVar.f111697x.setText(R.string.f47430de1);
        }
        return oh5.f0.f319900a;
    }
}
