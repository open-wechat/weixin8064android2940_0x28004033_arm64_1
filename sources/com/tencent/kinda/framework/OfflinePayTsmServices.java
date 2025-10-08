package com.tencent.kinda.framework;

import android.util.Base64;
import bv4.n0;
import bv4.w;
import com.tencent.kinda.framework.api.IOfflinePayTsmServices;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import com.tenpay.ndk.WxSmCertUtil;
import cv4.b;
import iw1.c0;
import iw1.d0;
import iw1.e0;
import nt0.kc;
import nt0.w1;
import oy1.e;
import vn.w0;

@b
/* loaded from: classes10.dex */
public class OfflinePayTsmServices extends w implements IOfflinePayTsmServices {
    private static final String TAG = "OfflinePayTsmService";
    private boolean mInitFlag = false;

    private String getTsmCertDeviceId() {
        String strG = w0.g(false);
        return x8.K0(strG) ? w0.k() : strG;
    }

    private String getTsmCertRootPath() {
        return a3.f181960a.getFilesDir().getParentFile().getAbsolutePath() + "/tsmCert";
    }

    private String getTsmCertUserId() {
        return z2.a(w1.s());
    }

    private void initTsmCertIfNeed() {
        if (this.mInitFlag) {
            return;
        }
        String tsmCertRootPath = getTsmCertRootPath();
        String tsmCertDeviceId = getTsmCertDeviceId();
        String tsmCertUserId = getTsmCertUserId();
        WxSmCertUtil wxSmCertUtil = WxSmCertUtil.getInstance();
        if (!wxSmCertUtil.init(tsmCertRootPath, tsmCertDeviceId, "OfflinePayTsm", tsmCertUserId)) {
            m2.j(TAG, "tsmCert init fail, errcode is %s", Integer.valueOf(wxSmCertUtil.getLastError()));
        } else {
            m2.j(TAG, "tsmCert init succ", null);
            this.mInitFlag = true;
        }
    }

    @Override // com.tencent.kinda.framework.api.IOfflinePayTsmServices
    public void cleanTsmToken(String str) {
        if (x8.K0(str)) {
            return;
        }
        initTsmCertIfNeed();
        if (WxSmCertUtil.getInstance().clearToken(str)) {
            return;
        }
        m2.j(TAG, "clean tsm token fail, errorcode is : %s", Integer.valueOf(WxSmCertUtil.getInstance().getLastError()));
        g0.INSTANCE.idkeyStat(1105L, 154L, 1L, false);
    }

    @Override // com.tencent.kinda.framework.api.IOfflinePayTsmServices
    public String decryptByTsmCert(String str, String str2) {
        if (x8.K0(str) || x8.K0(str2)) {
            return null;
        }
        initTsmCertIfNeed();
        byte[] bArrCertDecrypt = WxSmCertUtil.getInstance().certDecrypt(str, str2.getBytes());
        if (bArrCertDecrypt != null) {
            return new String(bArrCertDecrypt);
        }
        m2.j(TAG, "cert decrypt fail, errorcode is : %s", Integer.valueOf(WxSmCertUtil.getInstance().getLastError()));
        return null;
    }

    @Override // com.tencent.kinda.framework.api.IOfflinePayTsmServices
    public boolean deleteTsmCert(String str) {
        if (x8.K0(str)) {
            return false;
        }
        initTsmCertIfNeed();
        boolean zClearCert = WxSmCertUtil.getInstance().clearCert(str);
        if (!zClearCert) {
            m2.j(TAG, "delete tsm cert fail, errorcode is : %s", Integer.valueOf(WxSmCertUtil.getInstance().getLastError()));
            g0.INSTANCE.idkeyStat(1105L, 155L, 1L, false);
        }
        return zClearCert;
    }

    @Override // com.tencent.kinda.framework.api.IOfflinePayTsmServices
    public int getRemainTsmTokenCount(String str) {
        if (x8.K0(str)) {
            return 0;
        }
        initTsmCertIfNeed();
        return WxSmCertUtil.getInstance().getTokenCount(str);
    }

    @Override // com.tencent.kinda.framework.api.IOfflinePayTsmServices
    public String getTokenPrefix() {
        return null;
    }

    @Override // com.tencent.kinda.framework.api.IOfflinePayTsmServices
    public String getTsmCSR(String str) {
        if (x8.K0(str)) {
            str = getTsmCertUserId();
        }
        initTsmCertIfNeed();
        String strMakeCsr = WxSmCertUtil.getInstance().makeCsr("WeChatPay", str);
        if (x8.K0(strMakeCsr)) {
            m2.j(TAG, "make csr return nil, errorcode is : %s", Integer.valueOf(WxSmCertUtil.getInstance().getLastError()));
            g0.INSTANCE.idkeyStat(1105L, 157L, 1L, false);
        }
        return strMakeCsr;
    }

    @Override // com.tencent.kinda.framework.api.IOfflinePayTsmServices
    public String getTsmCertCAVersion() {
        initTsmCertIfNeed();
        return WxSmCertUtil.getInstance().getCaCertVersion() + "";
    }

    @Override // com.tencent.kinda.framework.api.IOfflinePayTsmServices
    public String getTsmCertSign(String str, String str2) {
        if (x8.K0(str) || x8.K0(str2)) {
            return null;
        }
        initTsmCertIfNeed();
        byte[] bArrCertSign = WxSmCertUtil.getInstance().certSign(str, str2.getBytes(), getTsmCertUserId().getBytes());
        if (bArrCertSign != null) {
            return Base64.encodeToString(bArrCertSign, 2);
        }
        m2.j(TAG, "cert sign fail, errorcode is : %s", Integer.valueOf(WxSmCertUtil.getInstance().getLastError()));
        g0.INSTANCE.idkeyStat(1105L, 153L, 1L, false);
        return null;
    }

    @Override // com.tencent.kinda.framework.api.IOfflinePayTsmServices
    public String getTsmSignUserId() {
        return getTsmCertUserId();
    }

    @Override // com.tencent.kinda.framework.api.IOfflinePayTsmServices
    public String getTsmToken(String str) {
        if (x8.K0(str)) {
            return null;
        }
        initTsmCertIfNeed();
        return WxSmCertUtil.getInstance().getToken(str);
    }

    @Override // com.tencent.kinda.framework.api.IOfflinePayTsmServices
    public boolean importTsmCert(String str, String str2) {
        if (x8.K0(str) || x8.K0(str2)) {
            return false;
        }
        initTsmCertIfNeed();
        boolean zNa = ((e) ((e0) n0.c(e0.class))).Na(d0.clicfg_android_wcpay_offline_tsm_verify, false);
        boolean zImportCert = WxSmCertUtil.getInstance().importCert(str, str2, zNa);
        if (!zImportCert) {
            m2.j(TAG, "import cert fail, errorcode is : %s", Integer.valueOf(WxSmCertUtil.getInstance().getLastError()));
            if (zNa) {
                g0.INSTANCE.idkeyStat(1105L, 159L, 1L, false);
            } else {
                g0.INSTANCE.idkeyStat(1105L, 158L, 1L, false);
            }
        }
        return zImportCert;
    }

    @Override // com.tencent.kinda.framework.api.IOfflinePayTsmServices
    public boolean isOfflinePayCertExists(String str) {
        boolean zHasCert;
        if (x8.K0(str)) {
            return false;
        }
        initTsmCertIfNeed();
        if (((e) ((e0) n0.c(e0.class))).Na(c0.clicfg_android_offline_cert_check_privatekey, true)) {
            m2.j(TAG, "check cert private key", null);
            zHasCert = WxSmCertUtil.getInstance().hasCert(str, true);
        } else {
            zHasCert = WxSmCertUtil.getInstance().hasCert(str);
        }
        if (zHasCert) {
            long[] certValidTime = WxSmCertUtil.getInstance().getCertValidTime(str);
            if (certValidTime.length > 1) {
                long j16 = certValidTime[1];
                Long lValueOf = Long.valueOf(kc.a() / 1000);
                if (j16 < lValueOf.longValue()) {
                    m2.j(TAG, "cert expiretime is %ld, small than current time %ld, need delete", Long.valueOf(j16), lValueOf);
                    g0 g0Var = g0.INSTANCE;
                    g0Var.idkeyStat(1105L, 150L, 1L, false);
                    if (!((e) ((e0) n0.c(e0.class))).Na(d0.clicfg_android_wcpay_offline_tsm_expire_delete_disable, false)) {
                        m2.j(TAG, "cert expire, delete", null);
                        g0Var.idkeyStat(1105L, 151L, 1L, false);
                        deleteTsmCert(str);
                        return false;
                    }
                    m2.j(TAG, "delete block abtest is open", null);
                    g0Var.idkeyStat(1105L, 152L, 1L, false);
                }
            }
        }
        return zHasCert;
    }

    @Override // com.tencent.kinda.framework.api.IOfflinePayTsmServices
    public boolean setTsmTokenCode(String str, String str2) {
        if (x8.K0(str2) || x8.K0(str)) {
            return false;
        }
        initTsmCertIfNeed();
        boolean token = WxSmCertUtil.getInstance().setToken(str2, str);
        if (!token) {
            m2.j(TAG, "set token fail, errorcode is : %s", Integer.valueOf(WxSmCertUtil.getInstance().getLastError()));
            g0.INSTANCE.idkeyStat(1105L, 156L, 1L, false);
        }
        return token;
    }

    @Override // com.tencent.kinda.framework.api.IOfflinePayTsmServices
    public void updateTsmCert(String str, String[] strArr) {
        if (x8.K0(str) || strArr == null || strArr.length == 0) {
            return;
        }
        initTsmCertIfNeed();
        int iO = x8.O(str, 0);
        int caCertVersion = WxSmCertUtil.getInstance().getCaCertVersion();
        if (iO <= 0 || iO <= caCertVersion) {
            return;
        }
        if (WxSmCertUtil.getInstance().updateCaCert(iO, strArr)) {
            m2.j(TAG, "update ca cert succ", null);
        } else {
            m2.j(TAG, "update ca cert fail, errorcode is : %s", Integer.valueOf(WxSmCertUtil.getInstance().getLastError()));
            g0.INSTANCE.idkeyStat(1105L, 160L, 1L, false);
        }
    }
}
