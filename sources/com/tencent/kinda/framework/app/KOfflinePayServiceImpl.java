package com.tencent.kinda.framework.app;

import bv4.n0;
import com.tencent.kinda.framework.api.IOfflinePayTsmServices;
import com.tencent.kinda.gen.KOfflinePayService;
import com.tencent.mm.plugin.offline.c0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.wallet_core.b;
import com.tencent.mm.wallet_core.model.g;
import com.tenpay.ndk.CertUtil;
import iw1.e0;
import java.util.ArrayList;
import me4.f1;
import oy1.e;
import pb0.a3;
import pd3.l;
import rg0.j1;
import si.f;

/* loaded from: classes10.dex */
public class KOfflinePayServiceImpl implements KOfflinePayService {
    private static final String TAG = "KOfflinePayServiceImpl";
    private int KindaOfflinePayCertCsrType_RSA = 1;
    private int KindaOfflinePayCertCsrType_SM = 2;

    private boolean isTsmModeEnable() {
        return getKindaOfflinePayCertType() == this.KindaOfflinePayCertCsrType_SM;
    }

    @Override // com.tencent.kinda.gen.KOfflinePayService
    public void cleanCftToken(String str) {
        if (isTsmModeEnable()) {
            ((IOfflinePayTsmServices) n0.c(IOfflinePayTsmServices.class)).cleanTsmToken(str);
        } else {
            g.c().a(str);
        }
    }

    @Override // com.tencent.kinda.gen.KOfflinePayService
    public String decryptByCftCert(String str, String str2) {
        if (isTsmModeEnable()) {
            return ((IOfflinePayTsmServices) n0.c(IOfflinePayTsmServices.class)).decryptByTsmCert(str, str2);
        }
        g.c().getClass();
        m2.j("MicroMsg.CertUtilWx", "call cert decrypt %s, %s", str, str2);
        return CertUtil.getInstance().decrypt(str, str2);
    }

    @Override // com.tencent.kinda.gen.KOfflinePayService
    public boolean deleteCftCert(String str) {
        if (isTsmModeEnable()) {
            return ((IOfflinePayTsmServices) n0.c(IOfflinePayTsmServices.class)).deleteTsmCert(str);
        }
        g.c().getClass();
        boolean z16 = x8.f182599a;
        c4.b(true);
        CertUtil.getInstance().clearCert(str);
        return true;
    }

    @Override // com.tencent.kinda.gen.KOfflinePayService
    public String getCertCAVersion() {
        if (getKindaOfflinePayCsrCertType() == this.KindaOfflinePayCertCsrType_SM) {
            return ((IOfflinePayTsmServices) n0.c(IOfflinePayTsmServices.class)).getTsmCertCAVersion();
        }
        return null;
    }

    @Override // com.tencent.kinda.gen.KOfflinePayService
    public String getCertid() {
        return c0.da().ma(196617);
    }

    @Override // com.tencent.kinda.gen.KOfflinePayService
    public String getCftCSR(String str) {
        if (getKindaOfflinePayCsrCertType() == this.KindaOfflinePayCertCsrType_SM) {
            return ((IOfflinePayTsmServices) n0.c(IOfflinePayTsmServices.class)).getTsmCSR(str);
        }
        g gVarC = g.c();
        synchronized (gVarC) {
            gVarC.f200541a = false;
        }
        return g.c().b(str, b.a().f() ? 1 : 0);
    }

    @Override // com.tencent.kinda.gen.KOfflinePayService
    public String getCftCertSign(String str, String str2) {
        if (isTsmModeEnable()) {
            return ((IOfflinePayTsmServices) n0.c(IOfflinePayTsmServices.class)).getTsmCertSign(str, str2);
        }
        g.c().getClass();
        boolean z16 = x8.f182599a;
        c4.b(true);
        return CertUtil.getInstance().genUserSig(str, str2);
    }

    @Override // com.tencent.kinda.gen.KOfflinePayService
    public String getCftToken(String str) {
        if (isTsmModeEnable()) {
            String tsmToken = ((IOfflinePayTsmServices) n0.c(IOfflinePayTsmServices.class)).getTsmToken(str);
            if (l.j(tsmToken)) {
                return tsmToken;
            }
            m2.j(TAG, "tsm token is null or not numeric", null);
            g0.INSTANCE.idkeyStat(1105L, 77L, 1L, false);
            return null;
        }
        g.c().getClass();
        boolean z16 = x8.f182599a;
        c4.b(true);
        String token = CertUtil.getInstance().getToken(str);
        if (l.j(token)) {
            return token;
        }
        m2.j(TAG, "rsa token is null or not numeric", null);
        g0.INSTANCE.idkeyStat(1105L, 76L, 1L, false);
        return null;
    }

    @Override // com.tencent.kinda.gen.KOfflinePayService
    public int getCodever() {
        String str = j1.u().d().m(y2.USERINFO_WALLET_OFFLINE_CODE_VER_STRING, "") + "";
        if (x8.K0(str)) {
            return 0;
        }
        return x8.O(str, 0);
    }

    @Override // com.tencent.kinda.gen.KOfflinePayService
    public String getDeviceid() {
        return c0.da().ma(196628);
    }

    @Override // com.tencent.kinda.gen.KOfflinePayService
    public int getKindaOfflinePayCertType() {
        return j1.u().d().r(y2.USERINFO_KINDAOFFLINE_CERTTYPE_INT_SYNC, 0);
    }

    @Override // com.tencent.kinda.gen.KOfflinePayService
    public int getKindaOfflinePayCsrCertType() {
        return j1.u().d().r(y2.USERINFO_KINDAOFFLINE_CSRCERTYPE_INT_SYNC, 0);
    }

    @Override // com.tencent.kinda.gen.KOfflinePayService
    public String getLastSelectedCardBankType() {
        Bankcard bankcardF;
        ((a3) n0.c(a3.class)).Ma().getClass();
        String str = (String) j1.u().d().m(y2.USERINFO_WALLET_OFFLINE_ONLINE_BIND_SERIAL_STRING_SYNC, "");
        return (x8.K0(str) || (bankcardF = f1.aa().da().f(str)) == null) ? "" : bankcardF.field_bankcardType;
    }

    @Override // com.tencent.kinda.gen.KOfflinePayService
    public String getLastSelectedCardBindSerial() {
        ((a3) n0.c(a3.class)).Ma().getClass();
        return (String) j1.u().d().m(y2.USERINFO_WALLET_OFFLINE_ONLINE_BIND_SERIAL_STRING_SYNC, "");
    }

    @Override // com.tencent.kinda.gen.KOfflinePayService
    public long getLastTokenUpdateTs() {
        try {
            return Long.valueOf(c0.da().ma(196632)).longValue();
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }

    @Override // com.tencent.kinda.gen.KOfflinePayService
    public String getOfflinePayAckKey() {
        Object objM = j1.u().d().m(y2.BUSINESS_OFFLINE_GETMSG_ACK_KEY_STRING, "");
        if (objM != null) {
            return (String) objM;
        }
        return null;
    }

    @Override // com.tencent.kinda.gen.KOfflinePayService
    public boolean getOfflinePayHasSuccess() {
        if (!((e) ((e0) n0.c(e0.class))).Na(iw1.c0.clicfg_android_disable_offlinepay_first_secure_tips, false)) {
            return ((Boolean) j1.u().d().m(y2.USERINFO_ADDRESS_HAS_SHOW_WALLETOFFLINE2_DIALOG_BOOLEAN_SYNC, Boolean.FALSE)).booleanValue();
        }
        m2.j(TAG, "clicfg_android_disable_offlinepay_first_secure_tips is true", null);
        return true;
    }

    @Override // com.tencent.kinda.gen.KOfflinePayService
    public int getRegetTokenNum() {
        return c0.fa();
    }

    @Override // com.tencent.kinda.gen.KOfflinePayService
    public int getRemainCftTokenNum(String str) {
        return isTsmModeEnable() ? ((IOfflinePayTsmServices) n0.c(IOfflinePayTsmServices.class)).getRemainTsmTokenCount(str) : c0.da().ya().d(true);
    }

    @Override // com.tencent.kinda.gen.KOfflinePayService
    public String getSignUserId() {
        return isTsmModeEnable() ? ((IOfflinePayTsmServices) n0.c(IOfflinePayTsmServices.class)).getTsmSignUserId() : "";
    }

    @Override // com.tencent.kinda.gen.KOfflinePayService
    public String getTokenPin() {
        return isTsmModeEnable() ? ((IOfflinePayTsmServices) n0.c(IOfflinePayTsmServices.class)).getTokenPrefix() : c0.da().ma(196647);
    }

    @Override // com.tencent.kinda.gen.KOfflinePayService
    public int getTokenUpdateInterval() {
        return l.g();
    }

    @Override // com.tencent.kinda.gen.KOfflinePayService
    public boolean importCftCert(String str, String str2) {
        return isTsmModeEnable() ? ((IOfflinePayTsmServices) n0.c(IOfflinePayTsmServices.class)).importTsmCert(str, str2) : g.c().e(str, str2);
    }

    @Override // com.tencent.kinda.gen.KOfflinePayService
    public boolean isCertExists(String str) {
        boolean zG;
        if (x8.K0(str)) {
            return false;
        }
        if (isTsmModeEnable()) {
            zG = ((IOfflinePayTsmServices) n0.c(IOfflinePayTsmServices.class)).isOfflinePayCertExists(str);
            if (!zG) {
                g.c().getClass();
                c4.b(true);
                CertUtil.getInstance().clearCert(str);
                c0.da().Ba(196617, "");
                m2.j(TAG, "certid exists, but cert not exist in tsm, remove cert from rsa", null);
            }
        } else {
            zG = g.c().g(str);
            if (!zG) {
                ((IOfflinePayTsmServices) n0.c(IOfflinePayTsmServices.class)).deleteTsmCert(str);
                c0.da().Ba(196617, "");
                m2.j(TAG, "certid exists, but cert not exist in rsa, remove cert from tsm", null);
            }
        }
        return zG;
    }

    @Override // com.tencent.kinda.gen.KOfflinePayService
    public void removeCertid() {
        c0.da().Ba(196617, "");
    }

    @Override // com.tencent.kinda.gen.KOfflinePayService
    public boolean setCertid(String str) {
        if (f.f(str)) {
            return false;
        }
        c0.da().Ba(196617, str);
        return true;
    }

    @Override // com.tencent.kinda.gen.KOfflinePayService
    public boolean setCftTokenCode(String str, String str2) {
        boolean tsmTokenCode = isTsmModeEnable() ? ((IOfflinePayTsmServices) n0.c(IOfflinePayTsmServices.class)).setTsmTokenCode(str, str2) : g.c().h(str2, str, false);
        if (tsmTokenCode) {
            l.u(2);
        }
        return tsmTokenCode;
    }

    @Override // com.tencent.kinda.gen.KOfflinePayService
    public boolean setCodever(int i16) {
        String str = i16 + "";
        if (x8.K0(str)) {
            return false;
        }
        j1.u().d().x(y2.USERINFO_WALLET_OFFLINE_CODE_VER_STRING, str);
        return true;
    }

    @Override // com.tencent.kinda.gen.KOfflinePayService
    public boolean setDeviceid(String str) {
        if (f.f(str)) {
            return false;
        }
        c0.da().Ba(196628, str);
        return true;
    }

    @Override // com.tencent.kinda.gen.KOfflinePayService
    public boolean setKindaOfflinePayCertType(int i16) {
        j1.u().d().x(y2.USERINFO_KINDAOFFLINE_CERTTYPE_INT_SYNC, Integer.valueOf(i16));
        return true;
    }

    @Override // com.tencent.kinda.gen.KOfflinePayService
    public boolean setKindaOfflinePayCsrCertType(int i16) {
        j1.u().d().x(y2.USERINFO_KINDAOFFLINE_CSRCERTYPE_INT_SYNC, Integer.valueOf(i16));
        return true;
    }

    @Override // com.tencent.kinda.gen.KOfflinePayService
    public void setLastSelectedCardBindSerial(String str, String str2) {
        ((a3) n0.c(a3.class)).Ma().getClass();
        j1.u().d().x(y2.USERINFO_WALLET_OFFLINE_ONLINE_BIND_SERIAL_STRING_SYNC, str);
    }

    @Override // com.tencent.kinda.gen.KOfflinePayService
    public void setLastTokenUpdateTs(long j16) {
        c0.da().Ba(196632, String.valueOf(j16));
    }

    @Override // com.tencent.kinda.gen.KOfflinePayService
    public void setOfflinePayAckKey(String str) {
        if (str == null) {
            str = "";
        }
        j1.u().d().x(y2.BUSINESS_OFFLINE_GETMSG_ACK_KEY_STRING, str);
    }

    @Override // com.tencent.kinda.gen.KOfflinePayService
    public void setOfflinePayHasSuccess() {
        j1.u().d().x(y2.USERINFO_ADDRESS_HAS_SHOW_WALLETOFFLINE2_DIALOG_BOOLEAN_SYNC, Boolean.TRUE);
    }

    @Override // com.tencent.kinda.gen.KOfflinePayService
    public void setOfflineStateClose() {
        c0.da().Ba(196630, "0");
    }

    @Override // com.tencent.kinda.gen.KOfflinePayService
    public void setOfflineStateOpen() {
        if (isTsmModeEnable()) {
            c0.da().Ba(196630, "0");
        } else {
            c0.da().Ba(196630, "1");
        }
    }

    @Override // com.tencent.kinda.gen.KOfflinePayService
    public void setRegetTokenNum(int i16) {
        l.r(i16);
    }

    @Override // com.tencent.kinda.gen.KOfflinePayService
    public boolean setTokenPin(String str) {
        if (f.f(str)) {
            return false;
        }
        c0.da().Ba(196647, str);
        return true;
    }

    @Override // com.tencent.kinda.gen.KOfflinePayService
    public void setTokenUpdateInterval(int i16) {
        c0.da().Ba(196649, String.valueOf(i16));
    }

    @Override // com.tencent.kinda.gen.KOfflinePayService
    public void updateCert(String str, ArrayList<String> arrayList) {
        if (!isTsmModeEnable() || arrayList.size() <= 0) {
            return;
        }
        String[] strArr = new String[arrayList.size()];
        arrayList.toArray(strArr);
        ((IOfflinePayTsmServices) n0.c(IOfflinePayTsmServices.class)).updateTsmCert(str, strArr);
    }
}
