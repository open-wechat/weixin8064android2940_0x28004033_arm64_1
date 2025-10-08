package com.tencent.mm.ui.chatting;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import org.xml.sax.SAXException;
import wq4.s95;
import wq4.zk0;

/* loaded from: classes7.dex */
public final class a3 {

    /* renamed from: a */
    public static final a3 f186729a = new a3();

    public final boolean a(List selectItems, long j16) {
        rn0.q qVarU;
        kotlin.jvm.internal.o.g(selectItems, "selectItems");
        Iterator it = selectItems.iterator();
        while (it.hasNext()) {
            com.tencent.mm.storage.i8 i8Var = (com.tencent.mm.storage.i8) it.next();
            if (i8Var.n2() && (qVarU = rn0.q.u(i8Var.j())) != null && qVarU.f347435i == 6) {
                long j17 = qVarU.f347447l;
                if (j17 > j16) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingEditModeRetransmitMsg", "file is too large, %s", com.tencent.mm.sdk.platformtools.x8.e0(j17));
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean b(List selectItems, long j16) throws SAXException, IOException {
        long j17;
        int i16;
        int i17;
        int i18;
        kotlin.jvm.internal.o.g(selectItems, "selectItems");
        Iterator it = selectItems.iterator();
        long j18 = 0;
        while (true) {
            int i19 = 0;
            if (!it.hasNext()) {
                break;
            }
            com.tencent.mm.storage.i8 i8Var = (com.tencent.mm.storage.i8) it.next();
            if (i8Var.isVideo() || i8Var.X2()) {
                hb0.v0 v0Var = (hb0.v0) bv4.n0.c(hb0.v0.class);
                String strI0 = i8Var.I0();
                ((gb0.i1) v0Var).getClass();
                aw0.t2 t2VarG = aw0.b3.g(strI0);
                aw0.t2 t2VarG2 = null;
                if (t2VarG != null) {
                    i19 = t2VarG.f9969f;
                    if (aw0.b3.s()) {
                        hb0.v0 v0Var2 = (hb0.v0) bv4.n0.c(hb0.v0.class);
                        String str = t2VarG.S;
                        ((gb0.i1) v0Var2).getClass();
                        t2VarG2 = aw0.b3.g(str);
                    }
                }
                j18 += i19;
                if (t2VarG2 != null) {
                    i16 = t2VarG2.f9969f;
                    j17 = i16;
                    j18 += j17;
                }
            } else if (i8Var.L2()) {
                ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
                i16 = com.tencent.mm.modelimage.c2.ya().N2(i8Var.V0(), i8Var.P0()).f66879d;
                j17 = i16;
                j18 += j17;
            } else if (i8Var.n2()) {
                rn0.q qVarU = rn0.q.u(i8Var.j());
                if (qVarU != null && qVarU.f347435i == 6) {
                    j17 = qVarU.f347447l;
                } else if (qVarU != null && ((i17 = qVarU.f347435i) == 24 || i17 == 19)) {
                    s95 s95VarA = oh3.g2.A(qVarU.f347428g0);
                    if (s95VarA != null) {
                        Iterator it5 = s95VarA.f409735f.iterator();
                        int i26 = 0;
                        while (it5.hasNext()) {
                            zk0 zk0Var = (zk0) it5.next();
                            if (zk0Var.I == 17) {
                                s95 s95VarA2 = oh3.g2.A(zk0Var.Q1);
                                if (s95VarA2 != null) {
                                    Iterator it6 = s95VarA2.f409735f.iterator();
                                    i18 = 0;
                                    while (it6.hasNext()) {
                                        i18 += (int) ((zk0) it6.next()).R;
                                    }
                                } else {
                                    i18 = 0;
                                }
                                i26 += i18;
                            } else {
                                i26 += (int) zk0Var.R;
                            }
                        }
                        i19 = i26;
                    }
                    j17 = i19;
                }
                j18 += j17;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingEditModeRetransmitMsg", "sumSelectedMsgFileSize, totalSize:%s", Long.valueOf(j18));
        return j18 > j16;
    }
}
