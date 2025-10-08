package com.tencent.mm.plugin.wallet.pay.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.ui.r7;
import com.tencent.mm.plugin.wallet_core.ui.s7;
import com.tencent.mm.plugin.wallet_core.ui.v7;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import java.util.ArrayList;
import java.util.Collections;
import nt0.w1;
import wq4.p96;

@tw4.a(7)
/* loaded from: classes10.dex */
public class WalletPayCustomUI extends WalletBaseUI {

    /* renamed from: e, reason: collision with root package name */
    public p96 f168671e;

    /* renamed from: f, reason: collision with root package name */
    public String f168672f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f168673g = "";

    /* renamed from: h, reason: collision with root package name */
    public boolean f168674h = false;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentViewVisibility(8);
        this.f168673g = getIntent().getStringExtra("INTENT_PAYFEE");
        this.f168672f = getIntent().getStringExtra("INTENT_TITLE");
        this.f168674h = getIntent().getIntExtra("INTENT_CAN_TOUCH", 0) == 1;
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("INTENT_TOKENMESS");
        p96 p96Var = new p96();
        this.f168671e = p96Var;
        try {
            p96Var.parseFrom(byteArrayExtra);
        } catch (Exception e16) {
            m2.n("MicroMsg.WalletPayCustomUI", e16, "", new Object[0]);
        }
        p96 p96Var2 = this.f168671e;
        m2.j("MicroMsg.WalletPayCustomUI", "mTokeMess packageex:%s busi_id:%s sign:%s can_use_touch %s mPayFee %s mTitle %s", p96Var2.f407207d, p96Var2.f407211h, p96Var2.f407208e, Boolean.valueOf(this.f168674h), this.f168673g, this.f168672f);
        String str = this.f168672f;
        String str2 = this.f168673g;
        boolean z16 = this.f168674h;
        u uVar = new u(this);
        v vVar = new v(this);
        w wVar = new w(this);
        int i16 = v7.P;
        if (isFinishing()) {
            return;
        }
        v7 v7Var = new v7(this, R.style.f50318wh);
        Button button = v7Var.f170640e;
        if (button != null) {
            v7Var.f170656x = null;
            button.setOnClickListener(new r7(v7Var));
        }
        ImageView imageView = v7Var.f170641f;
        if (imageView != null) {
            v7Var.f170657y = vVar;
            imageView.setVisibility(0);
            v7Var.f170641f.setOnClickListener(new s7(v7Var, vVar));
        }
        v7Var.setOnCancelListener(vVar);
        v7Var.setCancelable(true);
        v7Var.f170644i.setText(str);
        if (TextUtils.isEmpty(str2)) {
            v7Var.f170646n.setVisibility(8);
        } else {
            v7Var.f170646n.setVisibility(0);
            v7Var.f170646n.setText(str2);
        }
        View view = v7Var.f170652t;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/wallet_core/ui/WalletPwdCustomDialog", "showBankcardDes", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/wallet_core/ui/WalletPwdCustomDialog", "showBankcardDes", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        v7Var.f170655w = wVar;
        if (TextUtils.isEmpty("")) {
            m2.j("MicroMsg.WalletPwdCustomDialog", "ChargeFee is null", null);
            v7Var.f170653u.setVisibility(8);
        } else {
            v7Var.f170653u.setVisibility(0);
            v7Var.f170653u.setText("");
        }
        v7Var.f170650r = uVar;
        v7Var.F = z16;
        if (!w1.J()) {
            v7Var.l();
        }
        v7Var.show();
        tw4.e1.a(this, v7Var);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        m2.j("MicroMsg.WalletPayCustomUI", "errorType %s errCode %s, errmsg %s, scene %s", Integer.valueOf(i16), Integer.valueOf(i17), str, n1Var);
        if (!(n1Var instanceof jf4.c0)) {
            return false;
        }
        if (i16 == 0 && i17 == 0) {
            Intent intent = new Intent();
            intent.putExtra("INTENT_RESULT_TOKEN", ((jf4.c0) n1Var).f279656d);
            intent.putExtras(getIntent());
            setResult(-1, intent);
        }
        finish();
        return false;
    }
}
