package com.tencent.mm.mj_template.sns.compose.widget;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class o6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l7 f66055d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a1.f1 f66056e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o6(l7 l7Var, a1.f1 f1Var, Continuation continuation) {
        super(2, continuation);
        this.f66055d = l7Var;
        this.f66056e = f1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o6(this.f66055d, this.f66056e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        o6 o6Var = (o6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        o6Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        List listB = this.f66056e.f().b();
        ArrayList arrayList = new ArrayList(ph5.d0.q(listB, 10));
        Iterator it = listB.iterator();
        while (it.hasNext()) {
            arrayList.add(new Integer(((a1.q0) ((a1.n) it.next())).f296b));
        }
        l7 l7Var = this.f66055d;
        l7Var.getClass();
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            int iIntValue = ((Number) it5.next()).intValue();
            l5 l5Var = (l5) ph5.n0.Y(l7Var.b(), iIntValue);
            if ((l5Var instanceof j5) || (l5Var instanceof f5)) {
                String str = l5Var.f65955a;
                HashSet hashSet = l7Var.f65982v;
                if (!hashSet.contains(str)) {
                    a7 a7Var = l7Var.f65979s;
                    if (a7Var != null) {
                        a7Var.c(str, iIntValue);
                    }
                    hashSet.add(str);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
