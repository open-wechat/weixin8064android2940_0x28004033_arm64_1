package com.tencent.mm.plugin.wallet.pwd.ui;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.Window;
import android.widget.ScrollView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.StartWalletLockUIEvent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.formview.EditHintPasswdView;
import dl.ox;
import java.util.HashSet;

/* loaded from: classes10.dex */
public class WalletLockCheckPwdUI extends WalletBaseUI {

    /* renamed from: o */
    public static final /* synthetic */ int f168889o = 0;

    /* renamed from: e */
    public ScrollView f168890e;

    /* renamed from: f */
    public EditHintPasswdView f168891f;

    /* renamed from: g */
    public jf4.x f168892g;

    /* renamed from: h */
    public TextView f168893h;

    /* renamed from: i */
    public TextView f168894i;

    /* renamed from: m */
    public int f168895m = -1;

    /* renamed from: n */
    public String f168896n;

    public final void L6(int i16, int i17) {
        Intent intent = new Intent();
        intent.putExtra("key_err_code", i17);
        setResult(i16, intent);
        finish();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public void cleanUiData(int i16) {
        super.cleanUiData(i16);
        this.f168891f.a();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d5z;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        setResult(i17, intent);
        finish();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLockCheckPwdUI", "onBackPressed", null);
        L6(-1, 4);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setActionbarColor(getResources().getColor(R.color.aaw));
        setMMTitle("");
        hideActionbarLine();
        this.f168895m = getIntent().getIntExtra("key_wallet_lock_type", -1);
        this.f168896n = getIntent().getStringExtra("action");
        this.f168891f = (EditHintPasswdView) findViewById(R.id.hdh);
        this.f168893h = (TextView) findViewById(R.id.pes);
        this.f168894i = (TextView) findViewById(R.id.pen);
        this.f168890e = (ScrollView) findViewById(R.id.pgr);
        com.tencent.mm.wallet_core.ui.r1.d(this.f168893h);
        this.f168893h.setText(R.string.l1s);
        String stringExtra = getIntent().getStringExtra("key_wallet_lock_input_new_fp_tips");
        int i16 = this.f168895m;
        if (i16 == 2) {
            if (this.f168896n.equals("action.touchlock_verify_by_paypwd")) {
                this.f168893h.setText(R.string.l1s);
            } else {
                this.f168893h.setText(R.string.l21);
            }
            if (this.f168896n.equals("action.touchlock_need_verify_paypwd") && !x8.K0(stringExtra)) {
                this.f168894i.setText(stringExtra);
            }
        } else if (i16 == 1) {
            this.f168893h.setText(R.string.l1s);
        }
        this.f168891f.setOnInputValidListener(new d1(this));
        setTenpayKBStateListener(new f1(this));
        hideKeyboardPushDownBtn();
        setEditFocusListener(this.f168891f, 0, false);
        showTenpayKB();
        setBackBtn(new c1(this));
        int i17 = Build.VERSION.SDK_INT;
        Window window = getWindow();
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(getResources().getColor(R.color.aaw));
        window.getDecorView().setSystemUiVisibility(8192);
        getContentView().setFitsSystemWindows(true);
        if (com.tencent.mm.wallet_core.ui.r1.S()) {
            getWindow().addFlags(8192);
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_android_revert_overlay_hidden, false) || i17 < 31) {
                return;
            }
            try {
                if (u3.j.a(getContext(), "android.permission.HIDE_OVERLAY_WINDOWS") == 0) {
                    getWindow().setHideOverlayWindows(true);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLockCheckPwdUI", "no permission", null);
                    ql3.f.INSTANCE.kvStat(28867, "100");
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WalletLockCheckPwdUI", e16, "", new Object[0]);
            }
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onProgressFinish() {
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        EditHintPasswdView editHintPasswdView = this.f168891f;
        if (editHintPasswdView != null) {
            editHintPasswdView.a();
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLockCheckPwdUI", "WalletLockCheckPwdUI errType: %d, errCode: %d, errMsg: %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (n1Var instanceof jf4.x) {
            jf4.x xVar = (jf4.x) n1Var;
            if (i16 == 0 && i17 == 0) {
                if ("next_action.switch_on_pattern".equals(getIntent().getStringExtra("next_action"))) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLockCheckPwdUI", "start to open wallet lock after check pwd", null);
                    Intent intent = new Intent();
                    intent.putExtra("action", "action.switch_on_pattern");
                    intent.putExtra("next_action", "next_action.switch_on_pattern");
                    intent.putExtra("token", xVar.f279756e);
                    intent.putExtra("type", xVar.f279757f);
                    intent.putExtra("key_wallet_lock_type", this.f168895m);
                    intent.setPackage(com.tencent.mm.sdk.platformtools.a3.f181961b);
                    if (this.f168895m == 2) {
                        intent.putExtra("key_pay_passwd", this.f168891f.getText());
                    }
                    StartWalletLockUIEvent startWalletLockUIEvent = new StartWalletLockUIEvent();
                    ox oxVar = startWalletLockUIEvent.f52200g;
                    oxVar.f213795b = intent;
                    oxVar.f213794a = this;
                    oxVar.f213796c = 1;
                    startWalletLockUIEvent.e();
                } else {
                    String str2 = xVar.f279756e;
                    String str3 = xVar.f279757f;
                    Intent intent2 = new Intent();
                    intent2.putExtra("key_err_code", 0);
                    intent2.putExtra("key_token", str2);
                    intent2.putExtra("key_type", str3);
                    setResult(-1, intent2);
                    finish();
                }
                return true;
            }
            if (i16 == 1000 && i17 == 3) {
                Intent intent3 = new Intent();
                intent3.putExtra("key_err_code", -1);
                intent3.putExtra("key_token", (String) null);
                intent3.putExtra("key_type", (String) null);
                setResult(-1, intent3);
                finish();
                return true;
            }
        } else {
            if (n1Var instanceof xe4.v) {
                if (i16 == 0 && i17 == 0) {
                    L6(-1, 0);
                } else {
                    L6(-1, -1);
                }
                return true;
            }
            if (n1Var instanceof xe4.e) {
                if (i16 == 0 && i17 == 0) {
                    L6(-1, 0);
                } else {
                    L6(-1, -1);
                }
            }
        }
        return false;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(com.tencent.mm.plugin.wallet_core.utils.v.class);
    }
}
