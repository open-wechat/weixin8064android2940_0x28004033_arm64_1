package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.os.Bundle;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;

@tw4.a(3)
/* loaded from: classes10.dex */
public class WalletLqtCheckPwdInputDialogUI extends WalletBaseUI {

    /* renamed from: e */
    public String f167918e = "";

    /* renamed from: f */
    public String f167919f = "";

    /* renamed from: g */
    public String f167920g;

    public final void L6() {
        this.f167919f = com.tencent.mm.wallet_core.ui.r1.m(x8.F(this.f167919f, 0.0d));
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putString("sp_name", this.f167918e);
        iTransmitKvDataCreate.putString(oa.b.PRICE, this.f167919f);
        ((mq4.p) bv4.n0.c(mq4.p.class)).startUseCase("verifyPwdPay", iTransmitKvDataCreate, new h0(this));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public void cleanUiData(int i16) {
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
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentViewVisibility(4);
        this.f167918e = getIntent().getStringExtra("lqt_fetch_pwd_title");
        this.f167919f = getIntent().getStringExtra("lqt_fetch_pwd_money");
        String stringExtra = getIntent().getStringExtra("lqt_redeem_listid");
        this.f167920g = stringExtra;
        Object[] objArr = new Object[3];
        String str = this.f167919f;
        if (str == null) {
            str = "";
        }
        objArr[0] = str;
        String str2 = this.f167918e;
        objArr[1] = str2 != null ? str2 : "";
        objArr[2] = stringExtra;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtCheckPwdInputDialogUI", "hy: money : %s, title : %s, redeemListId: %s", objArr);
        if (!((x8.K0(this.f167918e) || x8.K0(this.f167919f)) ? false : true)) {
            tw4.e1.m(getContext(), R.string.ks_, 0, new g0(this));
            return;
        }
        getWindow().setBackgroundDrawableResource(R.color.a9e);
        yo3.l.INSTANCE.Ac();
        L6();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        return false;
    }
}
