package com.tencent.mm.plugin.wallet_core.ui;

import android.os.Bundle;
import android.text.SpannableString;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.model.Authen;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.plugin.wallet_core.model.ElementQuery;
import com.tencent.mm.plugin.wallet_core.ui.view.SwitchPhoneItemGroupView;
import com.tencent.mm.plugin.wallet_core.ui.view.SwitchPhoneItemView;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import wq4.h60;
import wq4.lc;

@tw4.a(19)
/* loaded from: classes10.dex */
public class WalletSwitchVerifyPhoneUI extends WalletBaseUI {

    /* renamed from: h */
    public static final /* synthetic */ int f170070h = 0;

    /* renamed from: e */
    public SwitchPhoneItemGroupView f170071e;

    /* renamed from: f */
    public List f170072f;

    /* renamed from: g */
    public boolean f170073g = false;

    public final void L6() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletSwitchVerifyPhoneUI", "directToNext()", null);
        Authen authen = (Authen) getInput().getParcelable("key_authen");
        Bankcard bankcard = (Bankcard) getInput().getParcelable("key_bankcard");
        if (authen == null || bankcard == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WalletSwitchVerifyPhoneUI", "authen or bankcard is null", null);
            return;
        }
        ElementQuery elementQueryA = ((pb0.a3) bv4.n0.c(pb0.a3.class)).f326223d.a(bankcard.field_bankcardType);
        getInput().putParcelable("elemt_query", elementQueryA);
        authen.f169526g = bankcard.field_bankcardType;
        authen.f169527h = bankcard.field_bindSerial;
        bankcard.field_bankPhone = elementQueryA.f169630v;
        getInput().putBoolean("key_balance_change_phone_need_confirm_phone", true);
        getInput().putBoolean("key_is_changing_balance_phone_num", true);
        getInput().putInt("key_err_code", 418);
        com.tencent.mm.wallet_core.a.d(this, getInput());
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d8h;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        SwitchPhoneItemGroupView switchPhoneItemGroupView = (SwitchPhoneItemGroupView) findViewById(R.id.kub);
        this.f170071e = switchPhoneItemGroupView;
        switchPhoneItemGroupView.setOnItemSelectListener(new z8(this));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean needConfirmFinish() {
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        overridePendingTransition(R.anim.df, R.anim.p);
        super.onCreate(bundle);
        setMMTitle(getString(R.string.l03));
        initView();
        boolean z16 = getInput().getBoolean("key_block_bind_new_card", false);
        this.f170073g = z16;
        if (!z16) {
            SwitchPhoneItemView switchPhoneItemView = new SwitchPhoneItemView(getContext(), 0);
            switchPhoneItemView.setTag(-1);
            switchPhoneItemView.a(getString(R.string.kzz), null);
            this.f170071e.a(switchPhoneItemView, -1);
        }
        if (getProcess() != null && getProcess().e().equals("PayProcess") && getInput().getInt("key_can_verify_tail", 0) == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletSwitchVerifyPhoneUI", "show verify id card item", null);
            String string = getString(R.string.kmg);
            SwitchPhoneItemView switchPhoneItemView2 = new SwitchPhoneItemView(getContext(), R.layout.d8f);
            switchPhoneItemView2.setTag(-2);
            switchPhoneItemView2.a(string, null);
            this.f170071e.a(switchPhoneItemView2, -1);
        }
        addSceneEndListener(1667);
        addSceneEndListener(461);
        addSceneEndListener(d51.i.CTRL_INDEX);
        doSceneProgress(new jf4.h(getPayReqKey()));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        removeSceneEndListener(1667);
        removeSceneEndListener(461);
        removeSceneEndListener(d51.i.CTRL_INDEX);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        SpannableString spannableString;
        if (i16 == 0 && i17 == 0) {
            if (n1Var instanceof jf4.h) {
                jf4.h hVar = (jf4.h) n1Var;
                LinkedList linkedList = hVar.f279691f.f404587f;
                this.f170072f = linkedList;
                if (linkedList != null) {
                    Collections.sort(linkedList, new a9(this));
                }
                h60 h60Var = hVar.f279691f.f404588g;
                if (h60Var != null) {
                    getInput().putString("key_true_name", h60Var.f400559d);
                    getInput().putString("key_cre_name", h60Var.f400561f);
                    getInput().putString("key_cre_type", h60Var.f400560e);
                }
                List list = this.f170072f;
                if (list == null || list.isEmpty()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletSwitchVerifyPhoneUI", "empty mobile info", null);
                    return true;
                }
                int size = this.f170072f.size();
                while (true) {
                    size--;
                    if (size < 0) {
                        return true;
                    }
                    lc lcVar = (lc) this.f170072f.get(size);
                    if (com.tencent.mm.sdk.platformtools.x8.K0(lcVar.f403938d) || !lcVar.f403938d.equals("cft")) {
                        SwitchPhoneItemView switchPhoneItemView = new SwitchPhoneItemView(getContext(), 0);
                        switchPhoneItemView.setTag(Integer.valueOf(size));
                        switchPhoneItemView.a(lcVar.f403939e, getString(R.string.l06));
                        this.f170071e.a(switchPhoneItemView, 0);
                    } else {
                        SwitchPhoneItemView switchPhoneItemView2 = new SwitchPhoneItemView(getContext(), 0);
                        String string = getString(R.string.l00, lcVar.f403942h, (com.tencent.mm.sdk.platformtools.x8.K0(lcVar.f403943i) || !lcVar.f403943i.equals("1")) ? getString(R.string.l01) : getString(R.string.l02), lcVar.f403944m);
                        if (this.f170073g) {
                            spannableString = new SpannableString(string);
                        } else {
                            String string2 = getString(R.string.l05);
                            b4 b4Var = new b4(this);
                            String str2 = string + "\uff0c";
                            b4Var.f170115e = getResources().getColor(R.color.ff);
                            SpannableString spannableString2 = new SpannableString(str2 + string2);
                            spannableString2.setSpan(b4Var, str2.length(), str2.length() + string2.length(), 33);
                            b4Var.f170114d = new b9(this, lcVar);
                            spannableString = spannableString2;
                        }
                        switchPhoneItemView2.setTag(Integer.valueOf(size));
                        switchPhoneItemView2.a(lcVar.f403939e, spannableString);
                        this.f170071e.a(switchPhoneItemView2, 0);
                    }
                }
            } else if (n1Var instanceof jf4.z) {
                L6();
            }
        }
        return false;
    }
}
