package com.tencent.mm.plugin.finder.profile.uic;

import java.util.Iterator;
import java.util.LinkedList;
import wq4.eo2;
import wq4.ir0;
import wq4.jr0;

/* loaded from: classes2.dex */
public final class t0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileAllLayoutUIC f117335d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(FinderProfileAllLayoutUIC finderProfileAllLayoutUIC) {
        super(0);
        this.f117335d = finderProfileAllLayoutUIC;
    }

    @Override // di5.a
    public Object invoke() {
        jr0 jr0Var;
        LinkedList list;
        Object next;
        eo2 eo2Var;
        b32.s1 s1VarB = b32.h.f11556a.b(this.f117335d.getUsername());
        if (s1VarB == null || (jr0Var = s1VarB.field_bindInfoList) == null || (list = jr0Var.getList(0)) == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((ir0) next).getInteger(0) == 5) {
                break;
            }
        }
        ir0 ir0Var = (ir0) next;
        if (ir0Var == null || (eo2Var = (eo2) ir0Var.getCustom(5)) == null) {
            return null;
        }
        return Integer.valueOf(eo2Var.getInteger(0));
    }
}
