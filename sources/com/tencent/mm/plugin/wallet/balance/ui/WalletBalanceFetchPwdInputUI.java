package com.tencent.mm.plugin.wallet.balance.ui;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierDialog;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;

@tw4.a(3)
/* loaded from: classes10.dex */
public class WalletBalanceFetchPwdInputUI extends WalletBaseUI {

    /* renamed from: e, reason: collision with root package name */
    public String f167737e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f167738f = "";

    /* renamed from: g, reason: collision with root package name */
    public WcPayCashierDialog f167739g;

    /* renamed from: h, reason: collision with root package name */
    public String f167740h;

    /* JADX WARN: Removed duplicated region for block: B:27:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void L6() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 302
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wallet.balance.ui.WalletBalanceFetchPwdInputUI.L6():void");
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public void cleanUiData(int i16) throws Throwable {
        if (i16 == 0) {
            finish();
        } else if (i16 == 1) {
            L6();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        super.onCreate(bundle);
        setContentViewVisibility(4);
        this.f167737e = getInput().getString("key_pwd_cash_title");
        this.f167738f = getInput().getString("key_pwd_cash_money");
        this.f167740h = getInput().getString("key_report_session_id");
        Object[] objArr = new Object[2];
        String str = this.f167738f;
        if (str == null) {
            str = "";
        }
        objArr[0] = str;
        String str2 = this.f167737e;
        objArr[1] = str2 != null ? str2 : "";
        m2.j("MicroMsg.WalletBalanceFetchPwdInputUI", "hy: money : %s, title : %s", objArr);
        if (!((x8.K0(this.f167737e) || x8.K0(this.f167738f)) ? false : true)) {
            tw4.e1.m(getContext(), R.string.ks_, 0, new a(this));
        } else {
            yo3.l.INSTANCE.Ac();
            L6();
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        return false;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, w95.f
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var, boolean z16) {
        super.onSceneEnd(i16, i17, str, n1Var, z16);
        if (n1Var instanceof re4.b) {
            setAuthState(false);
        }
    }
}
