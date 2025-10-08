package com.tencent.mm.ui.chatting;

import android.content.Intent;
import android.util.Pair;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public final class a5 implements com.tencent.mm.ui.v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f186731d;

    public a5(List list) {
        this.f186731d = list;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        pp2.o oVar;
        int i18;
        pp2.i iVar;
        if (i16 == 6786 && i17 == -1) {
            List<com.tencent.mm.storage.i8> list = this.f186731d;
            long size = list.size();
            long size2 = list.size() - j3.c(list);
            s3 s3Var = t3.f190173a;
            ah0.v.J(null, new wy4.l(5L, size, size2, s3Var.f190130g, s3Var.f190131h, s3Var.f190132i));
            LinkedList linkedList = new LinkedList();
            LinkedList linkedList2 = new LinkedList();
            for (com.tencent.mm.storage.i8 i8Var : list) {
                if (i8Var.n2()) {
                    String strJ = i8Var.j();
                    boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                    rn0.q qVarU = rn0.q.u(strJ);
                    if (qVarU != null && (((i18 = qVarU.f347435i) == 51 || i18 == 106 || i18 == 129) && (iVar = (pp2.i) qVarU.x(pp2.i.class)) != null)) {
                        String string = iVar.f329481b.getString(0);
                        if (string == null) {
                            string = "";
                        }
                        String string2 = iVar.f329481b.getString(8);
                        if (string2 == null) {
                            string2 = "";
                        }
                        linkedList.add(new Pair(string, string2));
                    }
                    if (qVarU != null && qVarU.f347435i == 71 && (oVar = (pp2.o) qVarU.x(pp2.o.class)) != null) {
                        String string3 = oVar.f329520b.getString(0);
                        if (string3 == null) {
                            string3 = "";
                        }
                        String string4 = oVar.f329520b.getString(7);
                        linkedList2.add(new Pair(string3, string4 != null ? string4 : ""));
                    }
                }
            }
            if (!com.tencent.mm.sdk.platformtools.x8.L0(linkedList)) {
                ((dz0.a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).Ra(linkedList, false);
            }
            if (com.tencent.mm.sdk.platformtools.x8.L0(linkedList2)) {
                return;
            }
            ((dz0.a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).Ra(linkedList2, true);
        }
    }
}
