package com.tencent.mm.plugin.finder.storage;

import java.util.LinkedList;
import wq4.dl2;
import wq4.el2;

/* loaded from: classes2.dex */
public final class s9 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final s9 f120389d = new s9();

    public s9() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (((Number) obj).intValue() == 1) {
            pp2.z8 z8VarKe = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke();
            dl2 dl2Var = new dl2();
            LinkedList list = dl2Var.getList(0);
            el2 el2Var = new el2();
            el2Var.set(0, "FinderEntrance");
            el2Var.set(1, 0);
            list.add(el2Var);
            pp2.c9.O(z8VarKe, "FINDER_ENTRANCE_REFUSE_REDDOT", dl2Var, null, 4, null);
        }
        return oh5.f0.f319900a;
    }
}
