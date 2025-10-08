package com.tencent.mm.plugin.appbrand.networking;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.e1;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;

/* loaded from: classes.dex */
public final class u0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f81158d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f81159e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f81160f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(List list, Continuation continuation) {
        super(2, continuation);
        this.f81160f = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        u0 u0Var = new u0(this.f81160f, continuation);
        u0Var.f81159e = obj;
        return u0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f81158d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0 x0Var = (x0) this.f81159e;
            List list = this.f81160f;
            ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
            Iterator it5 = list.iterator();
            while (it5.hasNext()) {
                arrayList.add(kotlinx.coroutines.l.b(x0Var, p1.f293216c, null, new t0((String) it5.next(), null), 2, null));
            }
            it = arrayList.iterator();
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) this.f81159e;
            ResultKt.throwOnFailure(obj);
        }
        while (it.hasNext()) {
            e1 e1Var = (e1) it.next();
            this.f81159e = it;
            this.f81158d = 1;
            if (e1Var.f(this) == aVar) {
                return aVar;
            }
        }
        return oh5.f0.f319900a;
    }
}
