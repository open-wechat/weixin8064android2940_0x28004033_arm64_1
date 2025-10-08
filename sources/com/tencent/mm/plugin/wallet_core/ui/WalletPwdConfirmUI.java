package com.tencent.mm.plugin.wallet_core.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.ScrollView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.WalletPwdConfirmDoSecondaryProgressCallbackEvent;
import com.tencent.mm.autogen.events.WalletPwdConfirmDoSecondaryProgressEvent;
import com.tencent.mm.autogen.events.WalletRealNameResultNotifyEvent;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.formview.EditHintPasswdView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

@tw4.a(1)
/* loaded from: classes10.dex */
public class WalletPwdConfirmUI extends WalletBaseUI {

    /* renamed from: e, reason: collision with root package name */
    public EditHintPasswdView f170043e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f170044f;

    /* renamed from: g, reason: collision with root package name */
    public PayInfo f170045g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f170046h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f170047i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f170048m = false;

    /* renamed from: n, reason: collision with root package name */
    public int f170049n = 1;

    /* renamed from: o, reason: collision with root package name */
    public final IListener f170050o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f170051p;

    /* renamed from: q, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.e4 f170052q;

    /* renamed from: r, reason: collision with root package name */
    public final IListener f170053r;

    public WalletPwdConfirmUI() {
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f170050o = new IListener<WalletRealNameResultNotifyEvent>(b0Var) { // from class: com.tencent.mm.plugin.wallet_core.ui.WalletPwdConfirmUI.1
            {
                this.__eventId = 323604482;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                WalletPwdConfirmUI walletPwdConfirmUI = WalletPwdConfirmUI.this;
                walletPwdConfirmUI.f170050o.dead();
                int i16 = ((WalletRealNameResultNotifyEvent) iEvent).f52314g.f214693a;
                if (i16 != -1 && i16 != 0) {
                    return false;
                }
                com.tencent.mm.sdk.platformtools.m2.j("WalletPwdConfirmUI", "WalletPwdConfirmUI finish", null);
                walletPwdConfirmUI.finish();
                return false;
            }
        };
        this.f170051p = false;
        this.f170052q = new com.tencent.mm.sdk.platformtools.e4(new i7(this), false);
        this.f170053r = new IListener<WalletPwdConfirmDoSecondaryProgressCallbackEvent>(b0Var) { // from class: com.tencent.mm.plugin.wallet_core.ui.WalletPwdConfirmUI.7
            {
                this.__eventId = -1940712853;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                if (((WalletPwdConfirmDoSecondaryProgressCallbackEvent) iEvent) instanceof WalletPwdConfirmDoSecondaryProgressCallbackEvent) {
                    WalletPwdConfirmUI walletPwdConfirmUI = WalletPwdConfirmUI.this;
                    walletPwdConfirmUI.f170051p = false;
                    walletPwdConfirmUI.L6();
                }
                return false;
            }
        };
    }

    public final void L6() {
        Bundle input = getInput();
        input.putBoolean("intent_bind_end", true);
        com.tencent.mm.wallet_core.a.d(this, input);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean getCancelable() {
        return false;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d8c;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f170046h = (TextView) findViewById(R.id.pes);
        this.f170047i = (TextView) findViewById(R.id.pen);
        com.tencent.mm.wallet_core.ui.r1.d(this.f170046h);
        if (getProcess() != null) {
            "ModifyPwdProcess".equals(getProcess().e());
        }
        this.f170047i.setText(R.string.kzp);
        this.f170044f = (TextView) findViewById(R.id.hdj);
        if (com.tencent.mm.sdk.platformtools.x8.J0(getTips(0))) {
            this.f170044f.setText(R.string.f46412v5);
        } else {
            this.f170044f.setText(R.string.kzs);
        }
        this.f170044f.setVisibility(0);
        this.f170044f.setOnClickListener(new f7(this));
        this.f170044f.setEnabled(false);
        this.f170044f.setClickable(false);
        EditHintPasswdView editHintPasswdView = (EditHintPasswdView) findViewById(R.id.hdh);
        this.f170043e = editHintPasswdView;
        z95.p.b(editHintPasswdView);
        this.f170043e.setEditTextMaxLength(6);
        if (this.f170048m) {
            this.f170043e.setEncrType(this.f170049n);
        }
        this.f170043e.setOnInputValidListener(new g7(this));
        View viewFindViewById = findViewById(R.id.aiq);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/wallet_core/ui/WalletPwdConfirmUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/wallet_core/ui/WalletPwdConfirmUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        hideKeyboardPushDownBtn();
        setEditFocusListener(this.f170043e, 0, false);
        showTenpayKB();
        setTenpayKBStateListener(new h7(this, (ScrollView) findViewById(R.id.root_view)));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean needConfirmFinish() {
        return !(getProcess() instanceof com.tencent.mm.plugin.wallet_core.id_verify.a);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setActionbarColor(getContext().getResources().getColor(R.color.aaw));
        hideActionbarLine();
        setMMTitle("");
        this.f170045g = (PayInfo) getInput().getParcelable("key_pay_info");
        Bundle input = getInput();
        if (input != null) {
            boolean z16 = input.getBoolean("isNeedSm2Encrypt", false);
            this.f170048m = z16;
            if (z16) {
                int i16 = input.getInt("Sm2EncryptType", 1);
                this.f170049n = i16;
                com.tencent.mm.sdk.platformtools.m2.j("Micromsg.WalletPwdConfirmUI", "pwd encrypt type need smc, type:%d", Integer.valueOf(i16));
            }
        }
        initView();
        com.tencent.mm.plugin.wallet_core.utils.a1.d(this, getInput(), 6);
        setBackBtn(new e7(this));
        if (com.tencent.mm.wallet_core.ui.r1.S()) {
            getWindow().addFlags(8192);
        }
        this.f170050o.alive();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f170050o.dead();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f170053r.dead();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onProgressFinish() {
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        this.f170043e.requestFocus();
        super.onResume();
        this.f170053r.alive();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (i16 != 0 || i17 != 0) {
            return false;
        }
        getInput().putString("key_pwd1", this.f170043e.getText());
        if (n1Var instanceof jf4.e0) {
            if (!this.f170051p) {
                L6();
            }
        } else if (com.tencent.mm.wallet_core.a.g(this) == null || !com.tencent.mm.wallet_core.a.g(this).t(this, null)) {
            com.tencent.mm.wallet_core.a.d(this, getInput());
        } else {
            PayInfo payInfo = this.f170045g;
            doSceneForceProgress(new jf4.e0(payInfo != null ? payInfo.f181654m : "", 22));
            WalletPwdConfirmDoSecondaryProgressEvent walletPwdConfirmDoSecondaryProgressEvent = new WalletPwdConfirmDoSecondaryProgressEvent();
            if (com.tencent.mm.sdk.event.d.f181880d.c(WalletPwdConfirmDoSecondaryProgressEvent.class)) {
                this.f170051p = true;
                walletPwdConfirmDoSecondaryProgressEvent.e();
            }
            this.f170052q.c(10000L, 10000L);
        }
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(com.tencent.mm.plugin.wallet_core.utils.t.class);
    }
}
