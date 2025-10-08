package com.tencent.mm.plugin.offline;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tenpay.ndk.CertUtil;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONException;
import rg0.j1;

/* loaded from: classes10.dex */
public class n extends a {

    /* renamed from: b, reason: collision with root package name */
    public String f143674b = "";

    public n() {
        m mVar = new m(this);
        if (c0.da().ya() != null) {
            c0.da().ya().f143648g = mVar;
        }
    }

    public String a(int i16, int i17, String str) throws NumberFormatException {
        boolean z16;
        String strMa;
        LinkedList linkedListO;
        String str2;
        int iB = b();
        if (iB <= 0) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.c(14163, 2, Integer.valueOf(!com.tencent.mm.app.x.INSTANCE.f51246n ? 1 : 0), Integer.valueOf(w4.s(a3.f181960a) ? 1 : 0));
            g0Var.idkeyStat(135L, 29L, 1L, true);
            if (w4.s(a3.f181960a)) {
                g0Var.idkeyStat(135L, 31L, 1L, true);
            } else {
                g0Var.idkeyStat(135L, 30L, 1L, true);
            }
            c0.da().ya().b(1, 1);
            m2.j("MicroMsg.OfflineCodesMgr", "generateKey_V3 getTokenCount is 0", null);
            return "";
        }
        if (iB < c0.fa()) {
            m2.j("MicroMsg.OfflineCodesMgr", "generateKey_V3 getTokenCount < %s", Integer.valueOf(c0.fa()));
            c0.da().ya().c(2, 2);
        }
        String strMa2 = c0.da().ma(196617);
        if (TextUtils.isEmpty(strMa2)) {
            m2.e("MicroMsg.OfflineCodesMgr", "generateKey_V3 cn is null, the csr is not exist! cn:" + strMa2, null);
            return "";
        }
        com.tencent.mm.wallet_core.model.g.c().getClass();
        boolean z17 = x8.f182599a;
        c4.b(true);
        String token = CertUtil.getInstance().getToken(strMa2);
        if (TextUtils.isEmpty(token)) {
            c0.da().ya().b(1, 1);
            m2.j("MicroMsg.OfflineCodesMgr", "generateKey_V3 code is null", null);
            return "";
        }
        if (x8.K0(token)) {
            z16 = false;
        } else {
            long j16 = Long.parseLong(token);
            boolean z18 = (4503599627370496L & j16) == 0;
            Long.toBinaryString(j16);
            z16 = z18;
        }
        pd3.l.u(z16 ? 2 : 1);
        pd3.l.l();
        if (token != null) {
            m2.j("MicroMsg.OfflineCodesMgr", "generateKey_V3 code length : %s ext_business_attach %s %s", Integer.valueOf(token.length()), str, token);
        }
        int i18 = iB - 1;
        nd3.n nVar = new nd3.n(i18, i16, i17, 0, str, z16 ? "1" : "0");
        j1.i();
        j1.n().f345592b.g(nVar);
        m2.j("MicroMsg.OfflineCodesMgr", "doNetSceneShowCode count " + i18, null);
        if (!pd3.l.j(token)) {
            m2.j("MicroMsg.OfflineCodesMgr", "generateKey_V3 code is null or is not isNumeric", null);
            return "";
        }
        long jLongValue = Long.valueOf(token, 10).longValue();
        if (z16) {
            m2.j("MicroMsg.OfflineCodesMgr", "is online code", null);
        } else {
            if (!TextUtils.isEmpty(pd3.l.f326660c)) {
                strMa = pd3.l.f326660c;
            } else if (TextUtils.isEmpty(pd3.l.f326660c)) {
                strMa = c0.da().ma(196656);
                pd3.l.f326660c = strMa;
            } else {
                if (TextUtils.isEmpty(pd3.l.f326660c)) {
                    m2.e("MicroMsg.WalletOfflineUtil", "offline_card_list is null", null);
                }
                strMa = pd3.l.f326660c;
            }
            if (!TextUtils.isEmpty(strMa)) {
                try {
                    linkedListO = pd3.l.o(new JSONArray(strMa));
                } catch (JSONException e16) {
                    m2.n("MicroMsg.WalletOfflineUtil", e16, "", new Object[0]);
                }
                if (linkedListO != null) {
                }
                m2.j("MicroMsg.OfflineCodesMgr", "generateKey_V3 cardList is null", null);
                c0.da().ya().b(1, 1);
                return "";
            }
            linkedListO = null;
            if (linkedListO != null || linkedListO.size() == 0) {
                m2.j("MicroMsg.OfflineCodesMgr", "generateKey_V3 cardList is null", null);
                c0.da().ya().b(1, 1);
                return "";
            }
            long j17 = 0;
            for (int i19 = 0; i19 < linkedListO.size(); i19++) {
                pd3.j jVar = (pd3.j) linkedListO.get(i19);
                if (jVar != null && (str2 = jVar.f326655b) != null) {
                    if (str2.equals(this.f143674b)) {
                        j17 = jVar.f326654a;
                    }
                }
            }
            jLongValue |= j17 << 48;
        }
        String strConcat = "" + jLongValue;
        if (strConcat.length() == 15) {
            strConcat = "0".concat(strConcat);
        } else if (strConcat.length() == 14) {
            strConcat = "00".concat(strConcat);
        } else if (strConcat.length() == 13) {
            strConcat = "000".concat(strConcat);
        } else if (strConcat.length() == 12) {
            strConcat = "0000".concat(strConcat);
        }
        if (TextUtils.isEmpty(c0.da().ma(196647))) {
            return "12" + strConcat;
        }
        return c0.da().ma(196647) + strConcat;
    }

    public int b() {
        return c0.da().ya().d(true);
    }
}
