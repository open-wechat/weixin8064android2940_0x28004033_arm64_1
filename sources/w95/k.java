package w95;

import android.content.DialogInterface;
import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.WCPayResetPwdClickReportStruct;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.r1;
import nt0.w1;

/* loaded from: classes10.dex */
public class k implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n1 f390016d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletBaseUI f390017e;

    public k(n1 n1Var, WalletBaseUI walletBaseUI) {
        this.f390016d = n1Var;
        this.f390017e = walletBaseUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        n1 n1Var = this.f390016d;
        String str = n1Var instanceof com.tencent.mm.wallet_core.tenpay.model.p ? ((com.tencent.mm.wallet_core.tenpay.model.p) n1Var).f200707v : "";
        boolean zK0 = x8.K0(str);
        WalletBaseUI walletBaseUI = this.f390017e;
        if (!zK0) {
            WCPayResetPwdClickReportStruct wCPayResetPwdClickReportStruct = new WCPayResetPwdClickReportStruct();
            wCPayResetPwdClickReportStruct.f59180d = 1L;
            wCPayResetPwdClickReportStruct.f59181e = 2L;
            wCPayResetPwdClickReportStruct.k();
            m2.j("MicroMsg.WalletErrMgr", "jump to forget_url %s", str);
            r1.Y(walletBaseUI, str, false);
            return;
        }
        WCPayResetPwdClickReportStruct wCPayResetPwdClickReportStruct2 = new WCPayResetPwdClickReportStruct();
        wCPayResetPwdClickReportStruct2.f59180d = 1L;
        wCPayResetPwdClickReportStruct2.f59181e = 1L;
        wCPayResetPwdClickReportStruct2.k();
        if (w1.J()) {
            com.tencent.mm.wallet_core.a.k(walletBaseUI, "wallet_payu", "PayUForgotPwdProcess", null, null);
        } else {
            com.tencent.mm.wallet_core.b.a().getClass();
            ((mq4.p) n0.c(mq4.p.class)).startResetPwdUseCase(walletBaseUI, null);
        }
        if (walletBaseUI.isTransparent()) {
            walletBaseUI.finish();
        }
    }
}
