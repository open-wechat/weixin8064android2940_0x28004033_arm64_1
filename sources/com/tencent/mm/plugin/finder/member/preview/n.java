package com.tencent.mm.plugin.finder.member.preview;

import com.tencent.mm.plugin.finder.profile.uic.j2;
import com.tencent.mm.plugin.finder.profile.widget.b4;
import java.util.LinkedList;
import pp2.za;
import wq4.rv1;
import wq4.sv1;

/* loaded from: classes2.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f114340d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(b0 b0Var) {
        super(0);
        this.f114340d = b0Var;
    }

    @Override // di5.a
    public Object invoke() {
        rv1 rv1Var;
        int i16;
        sv1 sv1Var;
        LinkedList list;
        sv1 sv1Var2;
        LinkedList list2;
        sv1 sv1Var3;
        LinkedList list3;
        b0 b0Var = this.f114340d;
        j2 j2Var = (j2) b0Var.f114262p1.get(b0Var.U);
        rj.l lVar = b0Var.f114262p1;
        if (j2Var != null && (rv1Var = j2Var.f116962e) != null) {
            j2 j2Var2 = (j2) lVar.get(b0Var.U);
            if (j2Var2 == null || (sv1Var3 = j2Var2.f116969l) == null || (list3 = sv1Var3.getList(0)) == null) {
                i16 = -1;
            } else {
                i16 = -1;
                int i17 = 0;
                for (Object obj : list3) {
                    int i18 = i17 + 1;
                    if (i17 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    if (kotlin.jvm.internal.o.b(rv1Var.getString(4), ((rv1) obj).getString(4))) {
                        i16 = i17;
                    }
                    i17 = i18;
                }
            }
            if (i16 != -1) {
                j2 j2Var3 = (j2) lVar.get(b0Var.U);
                if (j2Var3 != null && (sv1Var2 = j2Var3.f116969l) != null && (list2 = sv1Var2.getList(0)) != null) {
                }
                j2 j2Var4 = (j2) lVar.get(b0Var.U);
                if (j2Var4 != null && (sv1Var = j2Var4.f116969l) != null && (list = sv1Var.getList(0)) != null) {
                    list.add(i16, rv1Var);
                }
            }
        }
        b4 b4Var = b0Var.M;
        if (b4Var == null) {
            kotlin.jvm.internal.o.o("moreLiveListWidget");
            throw null;
        }
        j2 j2Var5 = (j2) lVar.get(b0Var.U);
        za.a(b4Var, j2Var5 != null ? j2Var5.f116969l : null, null, false, null, 0, 0, null, 126, null);
        return oh5.f0.f319900a;
    }
}
