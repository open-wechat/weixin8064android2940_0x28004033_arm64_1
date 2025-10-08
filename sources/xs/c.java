package xs;

import com.tencent.mm.sdk.platformtools.x8;
import g73.f;
import kotlin.jvm.internal.o;
import xn4.f0;
import xn4.h;
import xn4.z;

/* loaded from: classes7.dex */
public final class c extends us.a {
    @Override // qs.e
    public boolean a(f simpleMsgInfo, h recordDataItem) {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        String string7;
        String strY;
        String strX;
        String strP;
        String strU;
        String strA;
        String strO;
        String strW;
        String strS;
        String strR;
        String strZ;
        String strK;
        String strM;
        String string8;
        jn4.c cVar;
        jn4.c cVar2;
        jn4.c cVar3;
        jn4.b bVar;
        jn4.b bVar2;
        jn4.b bVar3;
        jn4.b bVar4;
        jn4.b bVar5;
        jn4.b bVar6;
        jn4.b bVar7;
        jn4.b bVar8;
        jn4.b bVar9;
        jn4.b bVar10;
        jn4.b bVar11;
        jn4.b bVar12;
        jn4.b bVar13;
        o.g(simpleMsgInfo, "simpleMsgInfo");
        o.g(recordDataItem, "recordDataItem");
        int i16 = simpleMsgInfo.f236587d;
        int i17 = simpleMsgInfo.getInteger(i16 + 5) == 92 ? 32 : 29;
        int i18 = recordDataItem.f329097d;
        recordDataItem.set(i18 + 2, Integer.valueOf(i17));
        qn4.c cVar4 = new qn4.c();
        cVar4.fromXml(simpleMsgInfo.getString(i16 + 13));
        bn4.b bVarM = cVar4.m();
        String str = "";
        if (bVarM == null || (string = bVarM.getString(bVarM.f437858d + 2)) == null) {
            string = "";
        }
        recordDataItem.set(i18 + 0, string);
        bn4.b bVarM2 = cVar4.m();
        if (bVarM2 == null || (string2 = bVarM2.getString(bVarM2.f437858d + 3)) == null) {
            string2 = "";
        }
        recordDataItem.set(i18 + 1, string2);
        bn4.b bVarM3 = cVar4.m();
        if (bVarM3 == null || (string3 = bVarM3.getString(bVarM3.f17155e + 2)) == null) {
            string3 = "";
        }
        recordDataItem.Z0(string3);
        bn4.b bVarM4 = cVar4.m();
        if (bVarM4 == null || (string4 = bVarM4.getString(bVarM4.f17155e + 3)) == null) {
            string4 = "";
        }
        recordDataItem.a1(string4);
        bn4.b bVarM5 = cVar4.m();
        if (bVarM5 == null || (string5 = bVarM5.getString(bVarM5.f437858d + 9)) == null) {
            string5 = "";
        }
        recordDataItem.c1(string5);
        bn4.b bVarM6 = cVar4.m();
        if (bVarM6 == null || (string6 = bVarM6.getString(bVarM6.f17155e + 45)) == null) {
            string6 = "";
        }
        recordDataItem.P0(string6);
        bn4.b bVarM7 = cVar4.m();
        if (bVarM7 == null || (string7 = bVarM7.getString(bVarM7.f17155e + 46)) == null) {
            string7 = "";
        }
        recordDataItem.Q0(string7);
        z zVar = new z();
        bn4.b bVarM8 = cVar4.m();
        if (bVarM8 == null || (bVar13 = (jn4.b) bVarM8.getCustom(bVarM8.f17155e + 48)) == null || (strY = bVar13.y()) == null) {
            strY = "";
        }
        zVar.J(strY);
        bn4.b bVarM9 = cVar4.m();
        if (bVarM9 == null || (bVar12 = (jn4.b) bVarM9.getCustom(bVarM9.f17155e + 48)) == null || (strX = bVar12.x()) == null) {
            strX = "";
        }
        zVar.H(strX);
        bn4.b bVarM10 = cVar4.m();
        if (bVarM10 == null || (bVar11 = (jn4.b) bVarM10.getCustom(bVarM10.f17155e + 48)) == null || (strP = bVar11.p()) == null) {
            strP = "";
        }
        zVar.A(strP);
        bn4.b bVarM11 = cVar4.m();
        if (bVarM11 == null || (bVar10 = (jn4.b) bVarM11.getCustom(bVarM11.f17155e + 48)) == null || (strU = bVar10.u()) == null) {
            strU = "";
        }
        zVar.E(strU);
        bn4.b bVarM12 = cVar4.m();
        if (bVarM12 == null || (bVar9 = (jn4.b) bVarM12.getCustom(bVarM12.f17155e + 48)) == null || (strA = bVar9.A()) == null) {
            strA = "";
        }
        zVar.L(strA);
        bn4.b bVarM13 = cVar4.m();
        if (bVarM13 == null || (bVar8 = (jn4.b) bVarM13.getCustom(bVarM13.f17155e + 48)) == null || (strO = bVar8.o()) == null) {
            strO = "";
        }
        zVar.z(strO);
        bn4.b bVarM14 = cVar4.m();
        if (bVarM14 == null || (bVar7 = (jn4.b) bVarM14.getCustom(bVarM14.f17155e + 48)) == null || (strW = bVar7.w()) == null) {
            strW = "";
        }
        zVar.G(strW);
        bn4.b bVarM15 = cVar4.m();
        long jK = 0;
        zVar.D(x8.F1((bVarM15 == null || (bVar6 = (jn4.b) bVarM15.getCustom(bVarM15.f17155e + 48)) == null) ? null : bVar6.t(), 0L));
        bn4.b bVarM16 = cVar4.m();
        if (bVarM16 == null || (bVar5 = (jn4.b) bVarM16.getCustom(bVarM16.f17155e + 48)) == null || (strS = bVar5.s()) == null) {
            strS = "";
        }
        zVar.C(strS);
        bn4.b bVarM17 = cVar4.m();
        int type = 0;
        zVar.y((bVarM17 == null || (bVar4 = (jn4.b) bVarM17.getCustom(bVarM17.f17155e + 48)) == null) ? 0 : bVar4.m());
        bn4.b bVarM18 = cVar4.m();
        if (bVarM18 == null || (bVar3 = (jn4.b) bVarM18.getCustom(bVarM18.f17155e + 48)) == null || (strR = bVar3.r()) == null) {
            strR = "";
        }
        zVar.B(strR);
        bn4.b bVarM19 = cVar4.m();
        if (bVarM19 == null || (bVar2 = (jn4.b) bVarM19.getCustom(bVarM19.f17155e + 48)) == null || (strZ = bVar2.z()) == null) {
            strZ = "";
        }
        zVar.K(strZ);
        bn4.b bVarM20 = cVar4.m();
        if (bVarM20 == null || (bVar = (jn4.b) bVarM20.getCustom(bVarM20.f17155e + 48)) == null || (strK = bVar.k()) == null) {
            strK = "";
        }
        zVar.x(strK);
        recordDataItem.M0(zVar);
        f0 f0Var = new f0();
        bn4.b bVarM21 = cVar4.m();
        if (bVarM21 == null || (cVar3 = (jn4.c) bVarM21.getCustom(bVarM21.f17155e + 47)) == null || (strM = cVar3.m()) == null) {
            strM = "";
        }
        f0Var.p(strM);
        bn4.b bVarM22 = cVar4.m();
        if (bVarM22 != null && (cVar2 = (jn4.c) bVarM22.getCustom(bVarM22.f17155e + 47)) != null) {
            type = cVar2.getType();
        }
        f0Var.r(type);
        bn4.b bVarM23 = cVar4.m();
        if (bVarM23 != null && (cVar = (jn4.c) bVarM23.getCustom(bVarM23.f17155e + 47)) != null) {
            jK = cVar.k();
        }
        f0Var.o(String.valueOf(jK));
        recordDataItem.h1(f0Var);
        if (recordDataItem.getInteger(i18 + 2) != 32) {
            return true;
        }
        bn4.b bVarM24 = cVar4.m();
        if (bVarM24 != null && (string8 = bVarM24.getString(bVarM24.f17155e + 45)) != null) {
            str = string8;
        }
        recordDataItem.set(i18 + 12, str);
        return true;
    }
}
