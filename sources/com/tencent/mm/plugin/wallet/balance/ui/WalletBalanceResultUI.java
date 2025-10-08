package com.tencent.mm.plugin.wallet.balance.ui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.WalletGetUserInfoEvent;
import com.tencent.mm.plugin.wallet_core.id_verify.util.RealnameGuideHelper;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;

@tw4.a(19)
/* loaded from: classes10.dex */
public class WalletBalanceResultUI extends WalletBaseUI {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f167798i = 0;

    /* renamed from: e, reason: collision with root package name */
    public TextView f167799e;

    /* renamed from: f, reason: collision with root package name */
    public Button f167800f;

    /* renamed from: g, reason: collision with root package name */
    public Orders f167801g;

    /* renamed from: h, reason: collision with root package name */
    public Bankcard f167802h;

    public static void L6(WalletBalanceResultUI walletBalanceResultUI) {
        if (!walletBalanceResultUI.getInput().containsKey("key_realname_guide_helper")) {
            walletBalanceResultUI.M6();
            return;
        }
        RealnameGuideHelper realnameGuideHelper = (RealnameGuideHelper) walletBalanceResultUI.getInput().getParcelable("key_realname_guide_helper");
        if (realnameGuideHelper != null) {
            Bundle bundle = new Bundle();
            bundle.putString("realname_verify_process_jump_activity", ".balance.ui.WalletBalanceResultUI");
            bundle.putString("realname_verify_process_jump_plugin", "wallet");
            realnameGuideHelper.a(walletBalanceResultUI, bundle, new f1(walletBalanceResultUI), null);
            walletBalanceResultUI.getInput().remove("key_realname_guide_helper");
        }
    }

    public final void M6() {
        int i16 = getInput().getInt("key_pay_flag", 0);
        String string = getInput().getString("key_pwd1");
        String string2 = getInput().getString("key_verify_code");
        PayInfo payInfo = (PayInfo) getInput().getParcelable("key_pay_info");
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_bindcard_after_save_balance, 1);
        if (payInfo == null || iSa != 1) {
            next();
        } else if (this.f167802h == null) {
            doSceneProgress(new ie4.c(i16, string, string2, payInfo.f181654m, payInfo.f181649e, "0"));
        } else {
            doSceneProgress(new ie4.c(i16, string, string2, payInfo.f181654m, payInfo.f181649e, "1"), false);
            next();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d5a;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f167799e = (TextView) findViewById(R.id.pg8);
        this.f167800f = (Button) findViewById(R.id.pg7);
        Orders orders = this.f167801g;
        if (orders == null) {
            finish();
            return;
        }
        this.f167799e.setText(com.tencent.mm.wallet_core.ui.r1.n(orders.f169646h, orders.f169649m));
        this.f167800f.setOnClickListener(new d1(this));
        setBackBtn(new e1(this));
        this.f167802h = (Bankcard) getInput().getParcelable("key_bankcard");
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public void next() {
        if (getNetController().d(this.f167801g)) {
            return;
        }
        super.next();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f167801g = (Orders) getInput().getParcelable("key_orders");
        initView();
        setMMTitle("");
        setActionbarColor(getResources().getColor(R.color.aaw));
        hideActionbarLine();
        showHomeBtn(false);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (!(n1Var instanceof ie4.c)) {
            return false;
        }
        if (!((ie4.c) n1Var).f269607d) {
            return true;
        }
        if (i16 == 0 && i17 == 0) {
            rf4.x1 x1VarDa = me4.f1.aa().da();
            x1VarDa.getClass();
            x1VarDa.f345177o = x8.i1();
            WalletGetUserInfoEvent walletGetUserInfoEvent = new WalletGetUserInfoEvent();
            walletGetUserInfoEvent.f52299g.f213374a = 15;
            walletGetUserInfoEvent.f181874d = new g1(this);
            walletGetUserInfoEvent.e();
        }
        next();
        return true;
    }
}
