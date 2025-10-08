package com.tencent.kinda.framework;

import android.content.DialogInterface;
import android.content.Intent;
import android.util.Base64;
import bv4.n0;
import bv4.w;
import com.tencent.kinda.framework.api.IHKOfflinePayServices;
import com.tencent.kinda.framework.widget.tools.KindaContext;
import com.tencent.kinda.gen.VoidBoolCallback;
import com.tencent.mm.plugin.webview.ui.tools.widget.m1;
import com.tencent.mm.plugin.webview.ui.tools.widget.n1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.storage.y2;
import com.tenpay.ndk.Encrypt;
import com.tenpay.ndk.HkWxCertUtil;
import com.tenpay.ndk.MessageDigestUtil;
import cv4.b;
import nt0.w1;
import oq4.l;
import r05.d;
import rg0.j1;
import vn.w0;
import xb0.o2;
import yb0.q2;

@b
/* loaded from: classes10.dex */
public class HKOfflinePayServices extends w implements IHKOfflinePayServices {
    private static final String TAG = "HKOfflinePayServices";
    private boolean mInitFlag = false;

    /* renamed from: com.tencent.kinda.framework.HKOfflinePayServices$1 */
    public class AnonymousClass1 implements DialogInterface.OnDismissListener {
        final /* synthetic */ VoidBoolCallback val$callback;

        public AnonymousClass1(VoidBoolCallback voidBoolCallback) {
            voidBoolCallback = voidBoolCallback;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            m2.j(HKOfflinePayServices.TAG, "close half page webview dialog", null);
            VoidBoolCallback voidBoolCallback = voidBoolCallback;
            if (voidBoolCallback != null) {
                voidBoolCallback.call(true);
            }
        }
    }

    private String getHKCertDeviceId() {
        String strG = w0.g(false);
        return x8.K0(strG) ? w0.k() : strG;
    }

    private String getHKCertRootPath() {
        return a3.f181960a.getFilesDir().getParentFile().getAbsolutePath() + "/hkcert";
    }

    private String getHKCertUserId() {
        return z2.a(w1.s());
    }

    private void initHKCertIfNeed() {
        if (this.mInitFlag) {
            return;
        }
        if (!HkWxCertUtil.init(getHKCertRootPath(), getHKCertDeviceId(), "WeChatPayHK", getHKCertUserId())) {
            m2.j(TAG, "hkcert init fail, errcode is %s", Integer.valueOf(HkWxCertUtil.getError()));
        } else {
            m2.j(TAG, "hkcert init succ", null);
            this.mInitFlag = true;
        }
    }

    @Override // com.tencent.kinda.framework.api.IHKOfflinePayServices
    public byte[] decryptByAes(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        return Encrypt.aesDecryptCBC(bArr, bArr2, bArr3);
    }

    @Override // com.tencent.kinda.framework.api.IHKOfflinePayServices
    public String decryptByCftCert(String str, String str2) {
        if (x8.K0(str) || x8.K0(str2)) {
            return "";
        }
        initHKCertIfNeed();
        byte[] bArrCertDecrypt = HkWxCertUtil.certDecrypt(str, Base64.decode(str2, 0));
        if (bArrCertDecrypt == null) {
            m2.j(TAG, "cert decrypt fail, plain data is null, cerid : %s, errcode : %s", str, Integer.valueOf(HkWxCertUtil.getError()));
            return "";
        }
        String str3 = new String(bArrCertDecrypt);
        if (x8.K0(str3)) {
            m2.j(TAG, "cert decrypt fail, plain to string null, cerid : %s, errcode : %s", str, Integer.valueOf(HkWxCertUtil.getError()));
        }
        return str3;
    }

    @Override // com.tencent.kinda.framework.api.IHKOfflinePayServices
    public boolean deleteCftCert(String str) {
        if (x8.K0(str)) {
            return false;
        }
        initHKCertIfNeed();
        if (HkWxCertUtil.clearCert(str)) {
            m2.j(TAG, "clear cert succ, certid is : %s", str);
            return true;
        }
        m2.j(TAG, "clear cert fail, certid is : %s, errcode is : %s", str, Integer.valueOf(HkWxCertUtil.getError()));
        return false;
    }

    @Override // com.tencent.kinda.framework.api.IHKOfflinePayServices
    public byte[] encryptByAes(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        return Encrypt.aesEncryptCBC(bArr, bArr2, bArr3);
    }

    @Override // com.tencent.kinda.framework.api.IHKOfflinePayServices
    public String genAlgoToken(String str, int i16, int i17, byte[] bArr, long j16, long j17, long j18, int i18) {
        initHKCertIfNeed();
        String algoToken = HkWxCertUtil.getAlgoToken(str, i16, i17, bArr, j16, j17, j18, i18);
        if (x8.K0(algoToken)) {
            m2.j(TAG, "gen code fail, errcode is : %s", Integer.valueOf(HkWxCertUtil.getError()));
        }
        return algoToken;
    }

    @Override // com.tencent.kinda.framework.api.IHKOfflinePayServices
    public String getCertid() {
        return (String) j1.u().d().m(y2.USERINFO_HKOFFLINE_CERTID_STRING_SYNC, null);
    }

    @Override // com.tencent.kinda.framework.api.IHKOfflinePayServices
    public String getCftCSR(String str) {
        initHKCertIfNeed();
        String csr = HkWxCertUtil.getCsr(1);
        if (!x8.K0(csr)) {
            return csr;
        }
        m2.j(TAG, "get rsa2048 csr fail, errcode is : %s", Integer.valueOf(HkWxCertUtil.getError()));
        return "";
    }

    @Override // com.tencent.kinda.framework.api.IHKOfflinePayServices
    public String getCftCertSign(String str, String str2) {
        if (x8.K0(str)) {
            return "";
        }
        initHKCertIfNeed();
        byte[] bArrCertSign = HkWxCertUtil.certSign(str, str2.getBytes());
        if (bArrCertSign == null) {
            m2.j(TAG, "cert sign fail, sign is null,cerid : %s, errcode : %s", str, Integer.valueOf(HkWxCertUtil.getError()));
            return "";
        }
        String strEncodeToString = Base64.encodeToString(bArrCertSign, 0);
        if (x8.K0(strEncodeToString)) {
            m2.j(TAG, "cert sign fail, base64 encode sign fail, cerid : %s, errcode : %s", str, Integer.valueOf(HkWxCertUtil.getError()));
        }
        return strEncodeToString;
    }

    @Override // com.tencent.kinda.framework.api.IHKOfflinePayServices
    public String getDeviceid() {
        return (String) j1.u().d().m(y2.USERINFO_HKOFFLINE_DEVICEID_STRING_SYNC, null);
    }

    @Override // com.tencent.kinda.framework.api.IHKOfflinePayServices
    public String getLastSelectedCVItemId() {
        return (String) j1.u().d().m(y2.USERINFO_HKOFFLINE_LASTSELECTEDCVID_STRING_SYNC, null);
    }

    @Override // com.tencent.kinda.framework.api.IHKOfflinePayServices
    public String getLastSelectedCardBindSerial() {
        return (String) j1.u().d().m(y2.USERINFO_HKOFFLINE_LASTSELECTEDBINDSERIAL_STRING_SYNC, null);
    }

    @Override // com.tencent.kinda.framework.api.IHKOfflinePayServices
    public String getOfflinePayAckKey() {
        return (String) j1.u().d().m(y2.USERINFO_HKOFFLINE_PAYACKKEY_STRING_SYNC, null);
    }

    @Override // com.tencent.kinda.framework.api.IHKOfflinePayServices
    public boolean importCftCert(String str, String str2) {
        if (x8.K0(str)) {
            return false;
        }
        initHKCertIfNeed();
        if (HkWxCertUtil.importCert(str, str2)) {
            m2.j(TAG, "import cert succ, certid is : %s", str);
            return true;
        }
        m2.j(TAG, "import cert fail, certid is : %s, errcode is : %s", str, Integer.valueOf(HkWxCertUtil.getError()));
        return false;
    }

    @Override // com.tencent.kinda.framework.api.IHKOfflinePayServices
    public boolean isCertExists(String str) {
        if (x8.K0(str)) {
            return false;
        }
        initHKCertIfNeed();
        return HkWxCertUtil.hasCert(str);
    }

    @Override // com.tencent.kinda.framework.api.IHKOfflinePayServices
    public void openHKFacingReceiveView() {
        m2.j(TAG, "open hk facing receive activity", null);
        Intent intent = new Intent();
        intent.putExtra("key_from_scene", 2);
        l.j(KindaContext.get(), "collect", ".ui.CollectHKMainUI", intent, null);
    }

    @Override // com.tencent.kinda.framework.api.IHKOfflinePayServices
    public void openHalfPageWebViewImpl(String str, VoidBoolCallback voidBoolCallback) {
        if (x8.K0(str)) {
            return;
        }
        n1 n1Var = new n1();
        n1Var.f177254a = 0.9f;
        n1Var.f177257d = false;
        n1Var.f177258e = false;
        n1Var.f177259f = -1;
        Object objAa = ((o2) ((q2) n0.c(q2.class))).aa(KindaContext.get(), str, null, n1Var);
        ((m1) objAa).show();
        ((d) objAa).f341338o = new DialogInterface.OnDismissListener() { // from class: com.tencent.kinda.framework.HKOfflinePayServices.1
            final /* synthetic */ VoidBoolCallback val$callback;

            public AnonymousClass1(VoidBoolCallback voidBoolCallback2) {
                voidBoolCallback = voidBoolCallback2;
            }

            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                m2.j(HKOfflinePayServices.TAG, "close half page webview dialog", null);
                VoidBoolCallback voidBoolCallback2 = voidBoolCallback;
                if (voidBoolCallback2 != null) {
                    voidBoolCallback2.call(true);
                }
            }
        };
    }

    @Override // com.tencent.kinda.framework.api.IHKOfflinePayServices
    public void openScanQrCodeView() {
        m2.j(TAG, "open scan qrcode activity", null);
        Intent intent = new Intent();
        intent.putExtra("BaseScanUI_select_scan_mode", 8);
        intent.putExtra("key_scan_report_enter_scene", 3);
        l.j(KindaContext.get(), "scanner", ".ui.BaseScanUI", intent, null);
    }

    @Override // com.tencent.kinda.framework.api.IHKOfflinePayServices
    public void removeCertId() {
        j1.u().d().x(y2.USERINFO_HKOFFLINE_CERTID_STRING_SYNC, "");
    }

    @Override // com.tencent.kinda.framework.api.IHKOfflinePayServices
    public boolean setCertid(String str) {
        if (x8.K0(str)) {
            return false;
        }
        j1.u().d().x(y2.USERINFO_HKOFFLINE_CERTID_STRING_SYNC, str);
        return true;
    }

    @Override // com.tencent.kinda.framework.api.IHKOfflinePayServices
    public boolean setDeviceid(String str) {
        if (x8.K0(str)) {
            return false;
        }
        j1.u().d().x(y2.USERINFO_HKOFFLINE_DEVICEID_STRING_SYNC, str);
        return true;
    }

    @Override // com.tencent.kinda.framework.api.IHKOfflinePayServices
    public void setLastSelectedCVItemId(String str) {
        if (x8.K0(str)) {
            j1.u().d().x(y2.USERINFO_HKOFFLINE_LASTSELECTEDCVID_STRING_SYNC, "");
        } else {
            j1.u().d().x(y2.USERINFO_HKOFFLINE_LASTSELECTEDCVID_STRING_SYNC, str);
        }
    }

    @Override // com.tencent.kinda.framework.api.IHKOfflinePayServices
    public void setLastSelectedCardBindSerial(String str) {
        if (x8.K0(str)) {
            j1.u().d().x(y2.USERINFO_HKOFFLINE_LASTSELECTEDBINDSERIAL_STRING_SYNC, "");
        } else {
            j1.u().d().x(y2.USERINFO_HKOFFLINE_LASTSELECTEDBINDSERIAL_STRING_SYNC, str);
        }
    }

    @Override // com.tencent.kinda.framework.api.IHKOfflinePayServices
    public void setOfflinePayAckKey(String str) {
        if (x8.K0(str)) {
            return;
        }
        j1.u().d().x(y2.USERINFO_HKOFFLINE_PAYACKKEY_STRING_SYNC, str);
    }

    @Override // com.tencent.kinda.framework.api.IHKOfflinePayServices
    public String sha256Hex(byte[] bArr) {
        return new MessageDigestUtil().getSHA256Hex(bArr);
    }
}
