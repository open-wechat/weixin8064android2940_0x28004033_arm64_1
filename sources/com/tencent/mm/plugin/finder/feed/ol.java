package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.plugin.finder.storage.q40;
import com.tencent.mm.plugin.finder.storage.s40;
import com.tencent.mm.plugin.finder.storage.v30;
import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.d92;
import wq4.dc2;
import wq4.e92;
import wq4.qg2;

/* loaded from: classes2.dex */
public final class ol {

    /* renamed from: a */
    public static final ol f102801a = new ol();

    public final sf2.i a(dc2 lbsSection) {
        kotlin.jvm.internal.o.g(lbsSection, "lbsSection");
        d92 d92Var = new d92();
        d92Var.set(0, 1);
        d92Var.set(2, lbsSection);
        return b(d92Var);
    }

    public final sf2.i b(d92 d92Var) {
        q40 q40Var = new q40(d92Var);
        d92 d92Var2 = q40Var.f120262a;
        int integer = d92Var2.getInteger(0);
        if (integer == 1) {
            dc2 dc2Var = (dc2) d92Var2.getCustom(2);
            if (dc2Var == null) {
                dc2Var = new dc2();
            }
            v30 v30Var = new v30(dc2Var);
            q40Var.f120263b = v30Var;
            q40Var.f120264c = null;
            q40Var.f120265d = null;
            q40Var.f120267f = v30Var.c().getInteger(3) + 1000;
            q40Var.f120268g = ((Number) ((oh5.n) v30Var.f120539c).getValue()).longValue() + (q40Var.f120263b != null ? r8.hashCode() : 0);
        } else if (integer == 2) {
            q40Var.f120263b = null;
            o30 o30Var = FinderItem.Companion;
            FinderObject finderObject = (FinderObject) d92Var2.getCustom(3);
            if (finderObject == null) {
                finderObject = new FinderObject();
            }
            FinderItem finderItemA = o30Var.a(finderObject, 0);
            q40Var.f120264c = finderItemA;
            q40Var.f120265d = null;
            q40Var.f120267f = finderItemA.getMediaType();
            q40Var.f120268g = finderItemA.getId();
        } else if (integer == 3) {
            q40Var.f120263b = null;
            q40Var.f120264c = null;
            e92 e92Var = (e92) d92Var2.getCustom(1);
            if (e92Var == null) {
                e92Var = new e92();
            }
            s40 s40Var = new s40(e92Var);
            q40Var.f120265d = s40Var;
            q40Var.f120267f = s40Var.f120379a.getInteger(0);
            q40Var.f120268g = ((Number) ((oh5.n) s40Var.f120380b).getValue()).longValue();
        } else if (integer == 4) {
            q40Var.f120263b = null;
            q40Var.f120264c = null;
            q40Var.f120265d = null;
            qg2 qg2Var = (qg2) d92Var2.getCustom(4);
            if (qg2Var == null) {
                qg2Var = new qg2();
            }
            q40Var.f120266e = new com.tencent.mm.plugin.finder.profile.f0(qg2Var);
            q40Var.f120267f = 3000;
        } else {
            q40Var.f120263b = null;
            q40Var.f120264c = null;
            q40Var.f120265d = null;
            q40Var.f120267f = 10000;
            q40Var.f120268g = -1L;
        }
        return new sf2.i(q40Var);
    }
}
