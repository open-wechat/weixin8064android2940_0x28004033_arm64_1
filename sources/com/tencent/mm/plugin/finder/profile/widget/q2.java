package com.tencent.mm.plugin.finder.profile.widget;

import com.tencent.mm.plugin.finder.view.wb;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.rv1;
import wq4.sv1;
import wq4.ym2;

/* loaded from: classes2.dex */
public final class q2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sv1 f117826d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(sv1 sv1Var) {
        super(1);
        this.f117826d = sv1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Object next;
        wb couponCallback = (wb) obj;
        kotlin.jvm.internal.o.g(couponCallback, "couponCallback");
        ym2 ym2Var = couponCallback.f125251a;
        wq4.l1 l1Var = (wq4.l1) ym2Var.getCustom(19);
        if (l1Var != null) {
            com.tencent.mm.plugin.finder.assist.a.b(l1Var);
        }
        LinkedList list = this.f117826d.getList(0);
        String str = couponCallback.f125252b;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (kotlin.jvm.internal.o.b(((rv1) next).getString(4), str)) {
                    break;
                }
            }
            rv1 rv1Var = (rv1) next;
            if (rv1Var != null) {
                wq4.l1 l1Var2 = (wq4.l1) ym2Var.getCustom(19);
                if (l1Var2 != null) {
                    com.tencent.mm.plugin.finder.assist.a.b(l1Var2);
                }
                md2.o.d(rv1Var, ym2Var);
            }
        }
        md2.f fVar = md2.f.f304023a;
        String string = ym2Var.getString(1);
        if (string == null) {
            string = "";
        }
        fVar.d(string, str, true);
        return oh5.f0.f319900a;
    }
}
