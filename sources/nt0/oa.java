package nt0;

/* loaded from: classes7.dex */
public abstract class oa {
    public static final void a(g73.e eVar, com.tencent.mm.storage.i8 msgInfo) {
        kotlin.jvm.internal.o.g(eVar, "<this>");
        kotlin.jvm.internal.o.g(msgInfo, "msgInfo");
        String strI0 = msgInfo.I0();
        if (strI0 == null) {
            strI0 = "";
        }
        eVar.s(strI0);
        on4.a aVarA = lq4.c.a(msgInfo);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(aVarA.C())) {
            eVar.w(aVarA.O());
            eVar.u(aVarA.K());
        } else {
            eVar.w(aVarA.u());
            eVar.u(aVarA.r());
        }
        eVar.t(msgInfo.k2());
        eVar.r(msgInfo.f253141J);
        String str = msgInfo.G;
        if (str == null) {
            str = "";
        }
        int i16 = eVar.f236587d;
        eVar.set(i16 + 12, str);
        eVar.set(i16 + 9, Integer.valueOf(msgInfo.J0()));
        eVar.set(i16 + 2, Long.valueOf(msgInfo.getCreateTime()));
        eVar.set(i16 + 0, Long.valueOf(msgInfo.getMsgId()));
        eVar.set(i16 + 1, Long.valueOf(msgInfo.P0()));
        String strV0 = msgInfo.V0();
        if (strV0 == null) {
            strV0 = "";
        }
        eVar.set(i16 + 3, strV0);
        eVar.set(i16 + 4, Integer.valueOf(msgInfo.getType()));
        eVar.set(i16 + 7, Integer.valueOf(msgInfo.S0()));
        String strJ = msgInfo.j();
        if (strJ == null) {
            strJ = "";
        }
        eVar.set(i16 + 13, strJ);
        eVar.set(i16 + 10, Integer.valueOf(msgInfo.F0()));
        String strY1 = msgInfo.Y1();
        if (strY1 == null) {
            strY1 = msgInfo.G0();
        }
        eVar.set(i16 + 11, strY1 != null ? strY1 : "");
    }
}
