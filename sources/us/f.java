package us;

import kotlin.jvm.internal.o;
import xn4.y;

/* loaded from: classes7.dex */
public final class f extends a {
    @Override // qs.e
    public boolean a(g73.f simpleMsgInfo, xn4.h recordDataItem) {
        o.g(simpleMsgInfo, "simpleMsgInfo");
        o.g(recordDataItem, "recordDataItem");
        tn4.b bVar = new tn4.b();
        bVar.fromXml(simpleMsgInfo.getString(simpleMsgInfo.f236587d + 13));
        recordDataItem.set(recordDataItem.f329097d + 2, 6);
        recordDataItem.K0(new y());
        tn4.a aVarK = bVar.k();
        if (aVarK == null) {
            return false;
        }
        y yVarH = recordDataItem.H();
        if (yVarH != null) {
            String strO = aVarK.o();
            if (strO == null) {
                strO = "";
            }
            yVarH.w(strO);
        }
        y yVarH2 = recordDataItem.H();
        if (yVarH2 != null) {
            yVarH2.x(aVarK.y());
        }
        y yVarH3 = recordDataItem.H();
        if (yVarH3 != null) {
            yVarH3.y(aVarK.z());
        }
        y yVarH4 = recordDataItem.H();
        if (yVarH4 != null) {
            yVarH4.G(aVarK.x());
        }
        y yVarH5 = recordDataItem.H();
        if (yVarH5 != null) {
            String strW = aVarK.w();
            if (strW == null) {
                strW = "";
            }
            yVarH5.B(strW);
        }
        y yVarH6 = recordDataItem.H();
        if (yVarH6 != null) {
            String strU = aVarK.u();
            if (strU == null) {
                strU = "";
            }
            yVarH6.E(strU);
        }
        y yVarH7 = recordDataItem.H();
        if (yVarH7 != null) {
            String strR = aVarK.r();
            if (strR == null) {
                strR = "";
            }
            yVarH7.A(strR);
        }
        y yVarH8 = recordDataItem.H();
        if (yVarH8 != null) {
            String strP = aVarK.p();
            if (strP == null) {
                strP = "";
            }
            yVarH8.z(strP);
        }
        y yVarH9 = recordDataItem.H();
        if (yVarH9 != null) {
            String strS = aVarK.s();
            if (strS == null) {
                strS = "";
            }
            yVarH9.C(strS);
        }
        y yVarH10 = recordDataItem.H();
        if (yVarH10 != null) {
            yVarH10.D(aVarK.t());
        }
        y yVarH11 = recordDataItem.H();
        if (yVarH11 != null) {
            yVarH11.u(aVarK.A());
        }
        y yVarH12 = recordDataItem.H();
        if (yVarH12 != null) {
            String strK = aVarK.k();
            if (strK == null) {
                strK = "";
            }
            yVarH12.s(strK);
        }
        y yVarH13 = recordDataItem.H();
        if (yVarH13 == null) {
            return true;
        }
        String strM = aVarK.m();
        yVarH13.t(strM != null ? strM : "");
        return true;
    }
}
