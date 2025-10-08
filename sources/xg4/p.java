package xg4;

import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.WCPaySaftyClickReportStruct;
import com.tencent.mm.plugin.walletlock.fingerprint.ui.FingerprintWalletLockUI;
import com.tencent.mm.sdk.platformtools.m2;
import gd5.s;
import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public class p implements com.tencent.mm.plugin.walletlock.model.f {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f423586a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FingerprintWalletLockUI f423587b;

    public p(FingerprintWalletLockUI fingerprintWalletLockUI, FingerprintWalletLockUI fingerprintWalletLockUI2) {
        this.f423587b = fingerprintWalletLockUI;
        this.f423586a = null;
        this.f423586a = new WeakReference(fingerprintWalletLockUI2);
    }

    @Override // com.tencent.mm.plugin.walletlock.model.f
    public void a() {
        int i16 = FingerprintWalletLockUI.D;
        FingerprintWalletLockUI fingerprintWalletLockUI = this.f423587b;
        fingerprintWalletLockUI.N6();
        fingerprintWalletLockUI.U6();
    }

    public final FingerprintWalletLockUI b() {
        WeakReference weakReference = this.f423586a;
        if (weakReference != null) {
            return (FingerprintWalletLockUI) weakReference.get();
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.walletlock.model.f
    public void onResult(int i16, String str) {
        Integer numValueOf = Integer.valueOf(i16);
        FingerprintWalletLockUI fingerprintWalletLockUI = this.f423587b;
        m2.j("MicroMsg.FingerprintWalletLockUI", "onResult result: %d, errMsg: %s, isCancelled: %b", numValueOf, str, Boolean.valueOf(fingerprintWalletLockUI.f171274z));
        String str2 = fingerprintWalletLockUI.f171261m;
        if (str2 != null && str2.equals("action.switch_on_pattern")) {
            WCPaySaftyClickReportStruct wCPaySaftyClickReportStruct = new WCPaySaftyClickReportStruct();
            wCPaySaftyClickReportStruct.f59182d = 3L;
            wCPaySaftyClickReportStruct.f59183e = 1L;
            wCPaySaftyClickReportStruct.k();
        }
        String str3 = fingerprintWalletLockUI.f171261m;
        if (str3 != null && str3.equals("action.verify_pattern")) {
            int i17 = fingerprintWalletLockUI.C;
            if (i17 == 1) {
                WCPaySaftyClickReportStruct wCPaySaftyClickReportStruct2 = new WCPaySaftyClickReportStruct();
                wCPaySaftyClickReportStruct2.f59182d = 7L;
                wCPaySaftyClickReportStruct2.f59183e = 1L;
                wCPaySaftyClickReportStruct2.k();
            } else if (i17 == 2) {
                WCPaySaftyClickReportStruct wCPaySaftyClickReportStruct3 = new WCPaySaftyClickReportStruct();
                wCPaySaftyClickReportStruct3.f59182d = 9L;
                wCPaySaftyClickReportStruct3.f59183e = 1L;
                wCPaySaftyClickReportStruct3.k();
            }
        }
        if (fingerprintWalletLockUI.f171274z) {
            return;
        }
        if (i16 != 0) {
            if (i16 == 1) {
                m2.j("MicroMsg.FingerprintWalletLockUI", "identify ERR_NO_MATCH", null);
                if (b() != null) {
                    FingerprintWalletLockUI.K6(b(), i16, fingerprintWalletLockUI.getString(R.string.knx));
                    return;
                }
                return;
            }
            if (i16 == 2) {
                if (b() != null) {
                    FingerprintWalletLockUI.L6(b(), i16, fingerprintWalletLockUI.getString(R.string.knq));
                    return;
                }
                return;
            }
            if (i16 == 3) {
                m2.j("MicroMsg.FingerprintWalletLockUI", "on error: %d", Integer.valueOf(i16));
                if (b() != null) {
                    FingerprintWalletLockUI.L6(b(), i16, fingerprintWalletLockUI.getString(R.string.knw));
                    return;
                }
                return;
            }
            if (i16 == 4) {
                m2.j("MicroMsg.FingerprintWalletLockUI", "user cancel", null);
                return;
            }
            if (i16 != 5) {
                if (i16 == 8 && b() != null) {
                    FingerprintWalletLockUI.L6(b(), i16, fingerprintWalletLockUI.getString(R.string.ko5));
                    return;
                }
                return;
            }
            m2.j("MicroMsg.FingerprintWalletLockUI", "identify TIMEOUT", null);
            if (b() != null) {
                FingerprintWalletLockUI.K6(b(), i16, fingerprintWalletLockUI.getString(R.string.knx));
                return;
            }
            return;
        }
        m2.j("MicroMsg.FingerprintWalletLockUI", "identify success", null);
        if (b() != null) {
            FingerprintWalletLockUI fingerprintWalletLockUIB = b();
            com.tencent.mm.plugin.walletlock.model.m.c(fingerprintWalletLockUIB.C, 2, 0);
            s sVar = com.tencent.mm.plugin.walletlock.model.l.instance.f171338e;
            if (sVar != null) {
                fingerprintWalletLockUIB.f171268t = sVar.f237632b;
                if (fingerprintWalletLockUIB.f171263o.equals("action.switch_on_pattern")) {
                    fingerprintWalletLockUIB.f171263o = fingerprintWalletLockUIB.f171262n;
                    fingerprintWalletLockUIB.R6();
                } else if (fingerprintWalletLockUIB.f171263o.equals("action.verify_pattern")) {
                    if (wg4.a.d(fingerprintWalletLockUIB.f171268t)) {
                        fingerprintWalletLockUIB.f171263o = fingerprintWalletLockUIB.f171262n;
                        fingerprintWalletLockUIB.R6();
                    } else {
                        fingerprintWalletLockUIB.W6(2);
                    }
                }
            }
        }
        String str4 = fingerprintWalletLockUI.f171261m;
        if (str4 != null && str4.equals("action.switch_on_pattern")) {
            WCPaySaftyClickReportStruct wCPaySaftyClickReportStruct4 = new WCPaySaftyClickReportStruct();
            wCPaySaftyClickReportStruct4.f59182d = 3L;
            wCPaySaftyClickReportStruct4.f59183e = 2L;
            wCPaySaftyClickReportStruct4.k();
        }
        String str5 = fingerprintWalletLockUI.f171261m;
        if (str5 == null || !str5.equals("action.verify_pattern")) {
            return;
        }
        int i18 = fingerprintWalletLockUI.C;
        if (i18 == 1) {
            WCPaySaftyClickReportStruct wCPaySaftyClickReportStruct5 = new WCPaySaftyClickReportStruct();
            wCPaySaftyClickReportStruct5.f59182d = 7L;
            wCPaySaftyClickReportStruct5.f59183e = 2L;
            wCPaySaftyClickReportStruct5.k();
            return;
        }
        if (i18 == 2) {
            WCPaySaftyClickReportStruct wCPaySaftyClickReportStruct6 = new WCPaySaftyClickReportStruct();
            wCPaySaftyClickReportStruct6.f59182d = 9L;
            wCPaySaftyClickReportStruct6.f59183e = 2L;
            wCPaySaftyClickReportStruct6.k();
        }
    }
}
