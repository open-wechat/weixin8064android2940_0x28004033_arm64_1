package vs;

import com.tencent.mm.pluginsdk.model.j0;
import kotlin.jvm.internal.o;
import vz1.d3;
import wk5.n0;
import xn4.g0;

/* loaded from: classes7.dex */
public final class j extends us.a {
    @Override // qs.e
    public boolean a(g73.f simpleMsgInfo, xn4.h recordDataItem) {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        String string7;
        String string8;
        ym4.a aVar;
        String strK;
        o.g(simpleMsgInfo, "simpleMsgInfo");
        o.g(recordDataItem, "recordDataItem");
        qn4.c cVar = new qn4.c();
        cVar.fromXml(simpleMsgInfo.getString(simpleMsgInfo.f236587d + 13));
        bn4.b bVarM = cVar.m();
        String str = "";
        if (bVarM == null || (string = bVarM.getString(bVarM.f437858d + 2)) == null) {
            string = "";
        }
        int i16 = recordDataItem.f329097d;
        recordDataItem.set(i16 + 0, string);
        bn4.b bVarM2 = cVar.m();
        if (bVarM2 == null || (string2 = bVarM2.getString(bVarM2.f437858d + 3)) == null) {
            string2 = "";
        }
        recordDataItem.set(i16 + 1, string2);
        recordDataItem.set(i16 + 2, 5);
        bn4.b bVarM3 = cVar.m();
        if (bVarM3 == null || (string3 = bVarM3.getString(bVarM3.f17155e + 2)) == null) {
            string3 = "";
        }
        recordDataItem.Z0(string3);
        bn4.b bVarM4 = cVar.m();
        if (bVarM4 == null || (string4 = bVarM4.getString(bVarM4.f17155e + 3)) == null) {
            string4 = "";
        }
        recordDataItem.a1(string4);
        bn4.b bVarM5 = cVar.m();
        if (bVarM5 == null || (string5 = bVarM5.getString(bVarM5.f437858d + 9)) == null) {
            string5 = "";
        }
        recordDataItem.c1(string5);
        g0 g0Var = new g0();
        bn4.b bVarM6 = cVar.m();
        if (bVarM6 == null || (string6 = bVarM6.getString(bVarM6.f437858d + 2)) == null) {
            string6 = "";
        }
        g0Var.B(string6);
        bn4.b bVarM7 = cVar.m();
        if (bVarM7 == null || (string7 = bVarM7.getString(bVarM7.f437858d + 3)) == null) {
            string7 = "";
        }
        g0Var.t(string7);
        bn4.b bVarM8 = cVar.m();
        if (bVarM8 == null || (string8 = bVarM8.getString(bVarM8.f17155e + 14)) == null) {
            string8 = "";
        }
        g0Var.A(string8);
        bn4.b bVarM9 = cVar.m();
        g0Var.w(bVarM9 != null ? bVarM9.getInteger(bVarM9.f17155e + 1) : 0);
        if ((!n0.K(g0Var.getTitle())) || (!n0.K(g0Var.k())) || (!n0.K(g0Var.r())) || g0Var.o() != 0) {
            g0Var.y(1);
        }
        d3 d3Var = (d3) bv4.n0.c(d3.class);
        bn4.b bVarM10 = cVar.m();
        if (bVarM10 != null && (aVar = (ym4.a) bVarM10.getCustom(bVarM10.f17155e + 7)) != null && (strK = aVar.k()) != null) {
            str = strK;
        }
        g0Var.u(((j0) d3Var).aa(str));
        recordDataItem.o1(g0Var);
        return true;
    }
}
