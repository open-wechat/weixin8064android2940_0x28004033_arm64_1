package com.tencent.mm.plugin.finder.feed.ui;

import java.util.LinkedList;
import java.util.List;
import wq4.df1;

/* loaded from: classes.dex */
public final class yc {
    public yc(kotlin.jvm.internal.i iVar) {
    }

    public final String a(LinkedList linkedList) {
        int i16 = 0;
        if (linkedList == null || linkedList.isEmpty()) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder();
        for (Object obj : linkedList) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            sb6.append(((df1) obj).getString(1));
            if (i16 < linkedList.size() - 1) {
                sb6.append(",");
            }
            i16 = i17;
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public final String b(List selectedList) {
        kotlin.jvm.internal.o.g(selectedList, "selectedList");
        StringBuilder sb6 = new StringBuilder();
        int i16 = 0;
        for (Object obj : selectedList) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            com.tencent.mm.storage.d3 d3VarQ = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().q((String) obj);
            String str = "";
            if (d3VarQ != null) {
                p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
                String strH1 = d3VarQ.h1();
                ((o53.a) u0Var).getClass();
                String strA = nt0.x1.a(d3VarQ, strH1);
                if (strA != null) {
                    str = strA;
                }
            }
            sb6.append(str);
            if (i16 < selectedList.size() - 1) {
                sb6.append(",");
            }
            i16 = i17;
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
