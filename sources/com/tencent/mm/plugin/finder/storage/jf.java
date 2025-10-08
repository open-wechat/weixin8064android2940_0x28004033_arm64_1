package com.tencent.mm.plugin.finder.storage;

import java.util.LinkedList;
import wq4.wh4;

/* loaded from: classes2.dex */
public final class jf extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final jf f119872d = new jf();

    public jf() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String string;
        String strSa = ((k00.f) ((l00.e) bv4.n0.c(l00.e.class))).sa(com.tencent.mm.sdk.platformtools.a3.f181960a);
        ((k00.f) ((l00.e) bv4.n0.c(l00.e.class))).Fa(strSa, 0L, 0);
        ((k00.f) ((l00.e) bv4.n0.c(l00.e.class))).Fa(strSa, 0L, 1);
        k12.b bVar = k12.b.f285577e;
        LinkedList list = bVar.u1().d().getList(28);
        if (list != null) {
            list.clear();
        }
        LinkedList list2 = bVar.u1().d().getList(28);
        if (list2 != null) {
            wh4 wh4Var = new wh4();
            wh4Var.set(0, strSa);
            wh4Var.set(1, "\u6d4b\u8bd5\u6587\u6848");
            wh4Var.set(2, Long.valueOf(System.currentTimeMillis() / 1000));
            q12.b bVarT = k12.a.T(bVar, strSa, false, 2, null);
            if (bVarT == null || (string = bVarT.D0().getString(7)) == null) {
                string = "";
            }
            wh4Var.set(4, string);
            list2.add(wh4Var);
        }
        return oh5.f0.f319900a;
    }
}
