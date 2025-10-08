package com.tencent.mm.plugin.ringtone.uic;

import androidx.appcompat.app.AppCompatActivity;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class x2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f149210d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a3 f149211e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f149212f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x2(LinkedList linkedList, a3 a3Var, AppCompatActivity appCompatActivity, Continuation continuation) {
        super(2, continuation);
        this.f149210d = linkedList;
        this.f149211e = a3Var;
        this.f149212f = appCompatActivity;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x2(this.f149210d, this.f149211e, this.f149212f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        x2 x2Var = (x2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        x2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        yq4.n0 n0Var;
        x2 x2Var = this;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Iterator it = ph5.n0.L(x2Var.f149210d, x2Var.f149211e.f149021t).iterator();
        while (it.hasNext()) {
            for (c75.x0 x0Var : (List) it.next()) {
                c75.c cVar = x0Var.f20472a;
                vl3.g gVar = cVar instanceof vl3.g ? (vl3.g) cVar : null;
                AppCompatActivity activity = x2Var.f149212f;
                kotlin.jvm.internal.o.g(activity, "activity");
                Object objA = d05.z.f207384a.a(activity).a(b3.class);
                kotlin.jvm.internal.o.f(objA, "get(...)");
                q80.z0.M0((q80.z0) objA, 1L, x0Var.f20474c, gVar, 0L, 8, null);
                if (((gVar == null || (n0Var = gVar.f384325d) == null) ? null : n0Var.f438791n) != null) {
                    Object objA2 = d05.z.f207384a.a(activity).a(b3.class);
                    kotlin.jvm.internal.o.f(objA2, "get(...)");
                    q80.z0.M0((q80.z0) objA2, 11L, x0Var.f20474c, gVar, 0L, 8, null);
                }
                x2Var = this;
            }
            x2Var = this;
        }
        return oh5.f0.f319900a;
    }
}
