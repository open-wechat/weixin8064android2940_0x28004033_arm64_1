package com.tencent.mm.plugin.mv.ui.uic;

import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class u5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f142662d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z5 f142663e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ xa3.l f142664f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u5(z5 z5Var, xa3.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f142663e = z5Var;
        this.f142664f = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u5(this.f142663e, this.f142664f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f142662d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293216c;
            t5 t5Var = new t5(this.f142664f, null);
            this.f142662d = 1;
            obj = kotlinx.coroutines.l.g(o0Var, t5Var, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        r64.a aVar2 = (r64.a) obj;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (aVar2 == null) {
            return f0Var;
        }
        ((f12.o2) ((jb0.v) bv4.n0.c(jb0.v.class))).getClass();
        mn2.k kVar = new mn2.k(aVar2);
        kVar.f22827a = 80;
        kVar.f22828b = 120;
        z5 z5Var = this.f142663e;
        kVar.f22832f = (z5Var.f142768v * z5Var.f142766t) / (((z5Var.C * 1.0f) / 120) * 80);
        kVar.f();
        x4 x4VarC3 = z5Var.C3();
        ((f12.o2) ((jb0.v) bv4.n0.c(jb0.v.class))).getClass();
        x4VarC3.f142712e = new mn2.a();
        x4 x4VarC32 = z5Var.C3();
        List listC = ph5.b0.c(kVar);
        x4VarC32.getClass();
        ArrayList arrayList = x4VarC32.f142711d;
        arrayList.clear();
        arrayList.addAll(listC);
        x4VarC32.notifyDataSetChanged();
        return f0Var;
    }
}
