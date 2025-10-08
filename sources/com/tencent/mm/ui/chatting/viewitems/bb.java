package com.tencent.mm.ui.chatting.viewitems;

import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public abstract class bb {
    public static com.tencent.mm.storage.i8 a(StringBuilder sb6, com.tencent.mm.storage.i8 i8Var) {
        StringBuilder sb7 = new StringBuilder(i8Var.j());
        int iIndexOf = sb7.indexOf("<gameshare>");
        int iIndexOf2 = sb7.indexOf("</gameshare>");
        if (iIndexOf >= 0 && iIndexOf2 >= iIndexOf) {
            sb7.replace(iIndexOf, iIndexOf2 + 12, sb6.toString());
            i8Var.g1(sb7.toString());
        }
        return i8Var;
    }

    public static void b(nx4.c cVar, String str, String str2) {
        nt0.i2 i2VarC = nt0.k2.d().c(za.a(cVar), true);
        ab abVar = (ab) i2VarC.c("gamesharecardlistener", null);
        if (abVar == null) {
            abVar = new ab(null);
            i2VarC.i("gamesharecardlistener", abVar);
        }
        abVar.f190589d = new WeakReference(cVar);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameShareChattingLifecycleChangedListener", "john attach context", null);
        ((com.tencent.mm.ui.chatting.component.v3) ((ym.j) cVar.f315255c.a(ym.j.class))).b(abVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void c(rn0.q r23, android.view.View r24, nx4.c r25, com.tencent.mm.storage.i8 r26, com.tencent.mm.ui.chatting.viewitems.ss r27) {
        /*
            Method dump skipped, instructions count: 849
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.bb.c(rn0.q, android.view.View, nx4.c, com.tencent.mm.storage.i8, com.tencent.mm.ui.chatting.viewitems.ss):void");
    }
}
