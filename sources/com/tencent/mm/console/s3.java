package com.tencent.mm.console;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.q9;
import com.tencent.mm.sdk.platformtools.v9;
import java.util.Arrays;
import java.util.Iterator;
import nt0.id;
import nt0.jd;

/* loaded from: classes6.dex */
public class s3 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        String[] strArrB;
        String[] strArrB2;
        String[] strArrB3;
        String[] strArrB4;
        if (!vs4.c.a() && !v9.f182560b) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "Environment denied: not coolassist or monkey env", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "#BRANDS_DUMP", null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XAgreementSettings", ">>>>>>>>>> WeChat Brands Test Configs <<<<<<<<<<", null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XAgreementSettings", ">> test XagreementId = " + id.f314271a, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XAgreementSettings", ">> test BinEntry Dict:", null);
        com.tencent.mm.sdk.platformtools.r4 r4VarS = jd.s("xagreement_test_configs");
        if (r4VarS != null && (strArrB4 = r4VarS.b()) != null) {
            for (String str : strArrB4) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XAgreementSettings", str + " = " + r4VarS.getInt(str, -1), null);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XAgreementSettings", "\n", null);
        Iterator it = Arrays.asList(0, 1, 2, 3).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XAgreementSettings", ">> cgi Wording Dict for xid " + iIntValue + ":", null);
            com.tencent.mm.sdk.platformtools.r4 r4VarG = jd.g(iIntValue);
            if (r4VarG != null && (strArrB3 = r4VarG.b()) != null) {
                for (String str2 : strArrB3) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XAgreementSettings", str2 + " = " + r4VarG.getString(str2, null), null);
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XAgreementSettings", ">> cgi Domain Dict for xid " + iIntValue + ":", null);
            com.tencent.mm.sdk.platformtools.r4 r4VarF = jd.f(q9.f182457a);
            if (r4VarF != null && (strArrB2 = r4VarF.b()) != null) {
                for (String str3 : strArrB2) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XAgreementSettings", str3 + " = " + r4VarF.getString(str3, null), null);
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XAgreementSettings", ">> cgi Business Dict for xid " + iIntValue + ":", null);
            com.tencent.mm.sdk.platformtools.r4 r4VarE = jd.e(q9.f182457a);
            if (r4VarE != null && (strArrB = r4VarE.b()) != null) {
                for (String str4 : strArrB) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XAgreementSettings", str4 + " = " + r4VarE.getInt(str4, -1), null);
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XAgreementSettings", "\n", null);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XAgreementSettings", ">>>>>>>>>> WECHAT BRANDS TEST CONFIGS <<<<<<<<<<", null);
    }
}
