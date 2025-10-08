package com.tencent.mm.wallet_core.model;

import android.content.Context;
import android.util.Base64;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tenpay.ndk.CertUtil;
import com.tenpay.ndk.WxSmCertUtil;

/* loaded from: classes10.dex */
public class j {

    /* renamed from: c */
    public static j f200560c;

    /* renamed from: d */
    public static boolean f200561d;

    /* renamed from: a */
    public boolean f200562a = false;

    /* renamed from: b */
    public final CertUtil.EventListener f200563b = new h(this);

    public static j b() {
        if (f200560c == null) {
            f200560c = new j();
        }
        return f200560c;
    }

    public String a(String str, byte[] bArr) {
        boolean z16 = x8.f182599a;
        c4.b(true);
        rg0.j1.i();
        int iOrdinal = i.values()[rg0.j1.u().d().r(y2.USERINFO_WALLETDIGITAL_CERT_ENCRYPT_TYPE_INT_SYNC, 0)].ordinal();
        if (iOrdinal != 1 && iOrdinal != 2) {
            return CertUtil.getInstance().genUserSig(str, bArr);
        }
        byte[] bArrCertSign = WxSmCertUtil.getInstance().certSign(str, bArr, "1234567812345678".getBytes());
        if (x8.M0(bArrCertSign)) {
            m2.j("MicroMsg.CertUtilWx", "signData is nil", null);
            return "";
        }
        String strEncodeToString = Base64.encodeToString(bArrCertSign, 2);
        if (x8.K0(strEncodeToString)) {
            m2.j("MicroMsg.CertUtilWx", "genUserSig is nil", null);
        }
        return strEncodeToString;
    }

    public int c() {
        boolean z16 = x8.f182599a;
        c4.b(true);
        rg0.j1.i();
        int iOrdinal = i.values()[rg0.j1.u().d().r(y2.USERINFO_WALLETDIGITAL_CERT_ENCRYPT_TYPE_INT_SYNC, 0)].ordinal();
        return (iOrdinal == 1 || iOrdinal == 2) ? WxSmCertUtil.getInstance().getLastError() : CertUtil.getInstance().getLastError();
    }

    public boolean d(String str, String str2, i iVar) {
        boolean zImportCert;
        Integer numValueOf = Integer.valueOf(iVar.ordinal());
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.CertUtilWx", "importCert  cid %s cert %s certType %d stack %s", str, str2, numValueOf, c4.b(true));
        synchronized (this) {
            this.f200562a = false;
            int iOrdinal = iVar.ordinal();
            zImportCert = (iOrdinal == 1 || iOrdinal == 2) ? WxSmCertUtil.getInstance().importCert(str, str2, false) : CertUtil.getInstance().importCert(str, str2);
        }
        m2.j("MicroMsg.CertUtilWx", "importCert %s", Boolean.valueOf(zImportCert));
        return zImportCert;
    }

    public void e(Context context) {
        if (f200561d) {
            return;
        }
        boolean z16 = x8.f182599a;
        c4.b(true);
        CertUtil.getInstance().init(context, this.f200563b);
        String str = context.getFilesDir().getParentFile().getAbsolutePath() + "/smcertnew";
        WxSmCertUtil wxSmCertUtil = WxSmCertUtil.getInstance();
        String strG = vn.w0.g(false);
        if (x8.K0(strG)) {
            strG = vn.w0.k();
        }
        wxSmCertUtil.init(str, strG, "", "1234567812345678");
        f200561d = true;
    }

    public boolean f(String str) {
        if (str.length() == 0) {
            m2.j("MicroMsg.CertUtilWx", "cid length is 0", null);
            return false;
        }
        boolean z16 = x8.f182599a;
        c4.b(true);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.idkeyStat(414L, 5L, 1L, true);
        if (CertUtil.getInstance().isCertExist(str)) {
            g0Var.idkeyStat(414L, 6L, 1L, true);
            return true;
        }
        if (!WxSmCertUtil.getInstance().hasCert(str)) {
            return false;
        }
        g0Var.idkeyStat(414L, 6L, 1L, true);
        return true;
    }

    public String g(String str, String str2, i iVar, int i16) {
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.CertUtilWx", "makeCSR lock %s %s", c4.b(true), Integer.valueOf(i16));
        synchronized (this) {
            if (this.f200562a) {
                m2.j("MicroMsg.CertUtilWx", "isCert_Wating", null);
                return "";
            }
            this.f200562a = true;
            int iOrdinal = iVar.ordinal();
            if (iOrdinal == 1 || iOrdinal == 2) {
                String strMakeCsr = WxSmCertUtil.getInstance().makeCsr(str, str2);
                if (x8.K0(strMakeCsr)) {
                    m2.j("MicroMsg.CertUtilWx", "csr nil.%d", Integer.valueOf(WxSmCertUtil.getInstance().getLastError()));
                }
                return strMakeCsr;
            }
            String certApplyCSR = CertUtil.getInstance().getCertApplyCSR(str2, i16);
            if (x8.K0(certApplyCSR)) {
                m2.j("MicroMsg.CertUtilWx", "csr nil.%d", Integer.valueOf(WxSmCertUtil.getInstance().getLastError()));
            }
            return certApplyCSR;
        }
    }
}
