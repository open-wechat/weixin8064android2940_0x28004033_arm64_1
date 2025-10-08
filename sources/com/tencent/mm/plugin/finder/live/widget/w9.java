package com.tencent.mm.plugin.finder.live.widget;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class w9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final w9 f113512d = new w9();

    public w9() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        List list;
        String strD = qb2.ae.f334170a.d();
        vi0.w0 w0VarB = vi0.i1.f382029a.b(strD);
        boolean z16 = false;
        Object obj = null;
        if (w0VarB != null && (list = w0VarB.f382110j) != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                vi0.x0 x0Var = (vi0.x0) next;
                if (x0Var.f382118g != qb2.ae.f334170a.h(strD, x0Var.f382117f)) {
                    obj = next;
                    break;
                }
            }
            obj = (vi0.x0) obj;
        }
        boolean z17 = obj == null;
        qb2.ae aeVar = qb2.ae.f334170a;
        boolean z18 = aeVar.i(aeVar.d(), 2) == aeVar.f(aeVar.d(), 2);
        if (z17 && z18) {
            z16 = true;
        }
        return Boolean.valueOf(z16);
    }
}
