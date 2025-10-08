package com.tencent.mm.pluginsdk.model.app;

import java.util.List;
import nt0.kc;

/* loaded from: classes3.dex */
public abstract class y0 {
    public static final String a(int i16, String str, boolean z16, String str2) {
        String str3;
        String str4 = "";
        if ((str2 == null || wk5.n0.K(str2)) || str == null) {
            return "";
        }
        try {
            if (!com.tencent.mm.storage.d3.E4(str) || z16) {
                str3 = str2;
            } else {
                List listE = new wk5.t("\n").e(str2, 2);
                str4 = ((String) listE.get(0)) + '\n';
                str3 = (String) listE.get(1);
            }
            return str4 + b(i16, str3);
        } catch (Exception e16) {
            Object[] objArr = new Object[2];
            objArr[0] = Integer.valueOf(i16);
            int length = str2.length();
            if (length > 500) {
                length = 500;
            }
            objArr[1] = str2.subSequence(0, length);
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Xml.AppMsgSerializeUtil", e16, "trimMsgContentUrlXml source:%s originXml:%s", objArr);
            return str2;
        }
    }

    public static final String b(int i16, String str) {
        long jC = kc.c();
        if (str == null || wk5.n0.K(str)) {
            return "";
        }
        int length = str.length();
        qn4.c cVar = new qn4.c();
        cVar.fromXml(str);
        String xml = cVar.toXml();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Xml.AppMsgSerializeUtil", "trim url xml source:" + i16 + " before:" + length + " after:" + xml.length() + " trimPer: %.02f cost:" + (kc.c() - jC), Float.valueOf(((length - r3) * 100.0f) / length));
        return xml;
    }
}
