package com.tencent.mm.wallet_core.model;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tenpay.ndk.CertUtil;
import com.tenpay.ndk.MessageDigestUtil;

/* loaded from: classes10.dex */
public class g {

    /* renamed from: c */
    public static g f200539c;

    /* renamed from: d */
    public static boolean f200540d;

    /* renamed from: a */
    public boolean f200541a = false;

    /* renamed from: b */
    public final CertUtil.EventListener f200542b = new f(this);

    public static g c() {
        if (f200539c == null) {
            f200539c = new g();
        }
        return f200539c;
    }

    public void a(String str) {
        boolean z16 = x8.f182599a;
        c4.b(true);
        CertUtil.getInstance().clearToken(str);
    }

    public String b(String str, int i16) {
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.CertUtilWx", "getCertApplyCSR lock %s %s", c4.b(true), Integer.valueOf(i16));
        synchronized (this) {
            if (this.f200541a) {
                m2.j("MicroMsg.CertUtilWx", "isCert_Wating", null);
                return "";
            }
            this.f200541a = true;
            return CertUtil.getInstance().getCertApplyCSR(str, i16);
        }
    }

    public int d() {
        boolean z16 = x8.f182599a;
        c4.b(true);
        return CertUtil.getInstance().getLastError();
    }

    public boolean e(String str, String str2) {
        boolean zImportCert;
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.CertUtilWx", "importCert  cid %s cert %s stack %s", str, str2, c4.b(true));
        synchronized (this) {
            this.f200541a = false;
            zImportCert = CertUtil.getInstance().importCert(str, str2);
        }
        m2.j("MicroMsg.CertUtilWx", "importCert %s", Boolean.valueOf(zImportCert));
        return zImportCert;
    }

    public void f(Context context) {
        if (f200540d) {
            return;
        }
        boolean z16 = x8.f182599a;
        c4.b(true);
        CertUtil.getInstance().init(context, this.f200542b);
        f200540d = true;
    }

    public boolean g(String str) {
        boolean z16 = x8.f182599a;
        c4.b(true);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.idkeyStat(414L, 5L, 1L, true);
        boolean zIsCertExist = CertUtil.getInstance().isCertExist(str);
        g0Var.idkeyStat(414L, 6L, 1L, true);
        return zIsCertExist;
    }

    public boolean h(String str, String str2, boolean z16) {
        String str3;
        if (z16) {
            MessageDigestUtil messageDigestUtil = new MessageDigestUtil();
            rg0.j1.i();
            byte[] bArr = new byte[16];
            byte[] bytes = messageDigestUtil.getSHA256Hex((rj.v.a(rg0.j1.b().h()) + "_pUI6cNqzLt2Z3mQSrYuF09XSGsBtTIcUgp9jcWZ7F7BBs8/DFVFMKiwbtaRPOiLE").getBytes()).getBytes();
            for (int i16 = 0; i16 < 16 && i16 < bytes.length; i16++) {
                bArr[i16] = bytes[i16];
            }
            str3 = new String(bArr);
        } else {
            str3 = "";
        }
        boolean z17 = x8.f182599a;
        c4.b(true);
        return CertUtil.getInstance().setTokens(str, str2, z16, str3);
    }
}
