package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.appcompat.app.AppCompatActivity;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class eb0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f126223d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f126224e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb0(LinkedList linkedList, AppCompatActivity appCompatActivity, Continuation continuation) {
        super(2, continuation);
        this.f126223d = linkedList;
        this.f126224e = appCompatActivity;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new eb0(this.f126223d, this.f126224e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        eb0 eb0Var = (eb0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        eb0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        for (c75.x0 x0Var : this.f126223d) {
            c75.c cVar = x0Var.f20472a;
            vl3.f fVar = cVar instanceof vl3.f ? (vl3.f) cVar : null;
            p80.m0 m0Var = (p80.m0) ((q80.a1) bv4.n0.c(q80.a1.class));
            AppCompatActivity appCompatActivity = this.f126224e;
            q80.z0 z0VarFa = m0Var.fa(appCompatActivity);
            int i16 = x0Var.f20474c;
            c75.c cVar2 = x0Var.f20472a;
            q80.z0.M0(z0VarFa, 1L, i16, cVar2 instanceof vl3.f ? (vl3.f) cVar2 : null, 0L, 8, null);
            if ((fVar != null ? ((vl3.g) fVar).f384325d.f438791n : null) != null) {
                q80.z0.M0(((p80.m0) ((q80.a1) bv4.n0.c(q80.a1.class))).fa(appCompatActivity), 11L, x0Var.f20474c, cVar2 instanceof vl3.f ? (vl3.f) cVar2 : null, 0L, 8, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
