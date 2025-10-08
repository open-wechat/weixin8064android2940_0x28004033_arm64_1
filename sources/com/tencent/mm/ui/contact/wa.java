package com.tencent.mm.ui.contact;

import android.util.Base64;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.vj;

/* loaded from: classes7.dex */
public abstract class wa {
    public static String a(String str, vj vjVar) {
        String icon;
        String strEncodeToString;
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
        com.tencent.mm.modelavatar.q0 q0VarQ0 = com.tencent.mm.modelavatar.b1.ma().q0(str);
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(str, true);
        if (d3VarN == null) {
            return null;
        }
        icon = "";
        if (com.tencent.mm.storage.d3.d4(str)) {
            String strV0 = d3VarN.V0();
            String strBa = (d3VarN.J0() == null || d3VarN.J0().f402102e == 0 || d3VarN.J0().f402102e == 2) ? ((ox0.i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).Ba(d3VarN.V0(), "openim_desc_icon", mx0.a0.TYPE_URL, 0) : "";
            String strNa = ((ox0.i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).Na(d3VarN.V0(), d3VarN.O0());
            Object[] objArr = new Object[8];
            objArr[0] = com.tencent.mm.sdk.platformtools.x8.p(q0VarQ0 != null ? q0VarQ0.c() : "");
            icon = q0VarQ0 != null ? q0VarQ0.d() : "";
            objArr[1] = com.tencent.mm.sdk.platformtools.x8.p(icon);
            objArr[2] = com.tencent.mm.sdk.platformtools.x8.p(d3VarN.h1());
            objArr[3] = com.tencent.mm.sdk.platformtools.x8.p(d3VarN.k2());
            objArr[4] = Integer.valueOf(d3VarN.I);
            objArr[5] = strV0;
            objArr[6] = com.tencent.mm.sdk.platformtools.x8.p(strNa);
            objArr[7] = com.tencent.mm.sdk.platformtools.x8.p(strBa);
            return String.format(" <msg bigheadimgurl=\"%s\" smallheadimgurl=\"%s\" username=\"%s\" nickname=\"%s\" sex=\"%d\"  openimappid=\"%s\" openimdesc=\"%s\" openimdescicon=\"%s\"/>", objArr);
        }
        int i16 = d3VarN.H;
        if (q0VarQ0 != null) {
            i16 = q0VarQ0.f66411b;
        }
        vj.o oVarB = d3VarN.o2() ? bu0.z.b(d3VarN.h1()) : null;
        Object[] objArr2 = new Object[17];
        objArr2[0] = com.tencent.mm.sdk.platformtools.x8.p(d3VarN.h1());
        objArr2[1] = com.tencent.mm.sdk.platformtools.x8.p(d3VarN.k2());
        objArr2[2] = com.tencent.mm.sdk.platformtools.x8.p(d3VarN.y0());
        objArr2[3] = com.tencent.mm.sdk.platformtools.x8.p(d3VarN.k2());
        objArr2[4] = com.tencent.mm.sdk.platformtools.x8.p(d3VarN.Y0());
        objArr2[5] = Integer.valueOf(i16);
        objArr2[6] = com.tencent.mm.sdk.platformtools.x8.p(d3VarN.W);
        objArr2[7] = com.tencent.mm.sdk.platformtools.x8.p(d3VarN.X);
        objArr2[8] = com.tencent.mm.sdk.platformtools.x8.p(d3VarN.V);
        objArr2[9] = Integer.valueOf(d3VarN.U);
        objArr2[10] = Integer.valueOf(d3VarN.I);
        objArr2[11] = Integer.valueOf(d3VarN.l1());
        objArr2[12] = com.tencent.mm.sdk.platformtools.x8.p(d3VarN.f248425y0);
        objArr2[13] = oVarB == null ? "" : com.tencent.mm.sdk.platformtools.x8.p(oVarB.field_brandIconURL);
        objArr2[14] = com.tencent.mm.sdk.platformtools.x8.p(d3VarN.f248400l1);
        if (vjVar != null) {
            try {
                Object[] objArr3 = new Object[2];
                String str2 = vjVar.f412565d;
                objArr3[0] = Integer.valueOf(str2 != null ? str2.length() : 0);
                String str3 = vjVar.f412566e;
                objArr3[1] = Integer.valueOf(str3 != null ? str3.length() : 0);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendContactCardHelper", "getBizNameCardString %d, %d", objArr3);
                strEncodeToString = Base64.encodeToString(vjVar.toByteArray(), 2);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SendContactCardHelper", "getBizNameCardString ex %s", e16.getMessage());
            }
        } else {
            strEncodeToString = "";
        }
        objArr2[15] = strEncodeToString;
        objArr2[16] = Integer.valueOf(oVarB == null ? 0 : oVarB.field_type);
        String str4 = String.format("<msg username=\"%s\" nickname=\"%s\" alias=\"%s\" fullpy=\"%s\" shortpy=\"%s\" imagestatus=\"%d\" scene=\"17\" province=\"%s\" city=\"%s\" sign=\"%s\" percard=\"%d\" sex=\"%d\" certflag=\"%d\" certinfo=\"%s\" certinfoext=\"\" brandIconUrl=\"%s\" brandHomeUrl=\"\" brandSubscriptConfigUrl=\"\" brandFlags=\"\" regionCode=\"%s\" biznamecardinfo=\"%s\" brandType=\"%d\"/>", objArr2);
        bw.j jVar = (bw.j) ((bw.g1) bv4.n0.c(bw.g1.class));
        if (!jVar.ga(str) || str4.length() <= 2) {
            return str4;
        }
        StringBuilder sb6 = new StringBuilder(str4);
        Object[] objArr4 = new Object[3];
        objArr4[0] = jVar.Ba(str);
        objArr4[1] = jVar.Fa(str, false);
        String strCa = jVar.Ca(str);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strCa)) {
            LinkedList linkedList = new LinkedList();
            try {
                JSONArray jSONArrayOptJSONArray = new JSONObject(strCa).optJSONArray("custom_info");
                if (jSONArrayOptJSONArray != null) {
                    for (int i17 = 0; i17 < jSONArrayOptJSONArray.length(); i17++) {
                        JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i17);
                        mx0.d0 d0Var = new mx0.d0();
                        d0Var.a(jSONObject);
                        linkedList.add(d0Var);
                    }
                }
            } catch (JSONException e17) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.OpenIMCustomDetail", e17, "parse", new Object[0]);
            }
            Iterator it = linkedList.iterator();
            loop0: while (true) {
                if (!it.hasNext()) {
                    break;
                }
                for (mx0.e0 e0Var : ((mx0.d0) it.next()).f307428b) {
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(e0Var.f307429a)) {
                        icon = e0Var.f307429a;
                        kotlin.jvm.internal.o.f(icon, "icon");
                        break loop0;
                    }
                }
            }
        }
        objArr4[2] = icon;
        sb6.insert(sb6.length() - 2, String.format(" openimappid=\"%s\" openimdesc=\"%s\" openimdescicon=\"%s\"", objArr4));
        return sb6.toString();
    }
}
