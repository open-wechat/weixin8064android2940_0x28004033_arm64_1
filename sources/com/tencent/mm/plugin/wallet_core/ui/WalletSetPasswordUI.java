package com.tencent.mm.plugin.wallet_core.ui;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.ScrollView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.WalletRealNameResultNotifyEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.formview.EditHintPasswdView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

@tw4.a(1)
/* loaded from: classes10.dex */
public class WalletSetPasswordUI extends WalletBaseUI {

    /* renamed from: e */
    public EditHintPasswdView f170064e;

    /* renamed from: f */
    public TextView f170065f;

    /* renamed from: g */
    public TextView f170066g;

    /* renamed from: h */
    public ScrollView f170067h;

    /* renamed from: i */
    public final IListener f170068i = new IListener<WalletRealNameResultNotifyEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.wallet_core.ui.WalletSetPasswordUI.1
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 323604482;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            WalletSetPasswordUI walletSetPasswordUI = WalletSetPasswordUI.this;
            walletSetPasswordUI.f170068i.dead();
            int i16 = ((WalletRealNameResultNotifyEvent) iEvent).f52314g.f214693a;
            if (i16 != -1 && i16 != 0) {
                return false;
            }
            com.tencent.mm.sdk.platformtools.m2.j("WalletSetPasswordUI", "WalletSetPasswordUI finish", null);
            walletSetPasswordUI.finish();
            return false;
        }
    };

    /* renamed from: com.tencent.mm.plugin.wallet_core.ui.WalletSetPasswordUI$1 */
    public class AnonymousClass1 extends IListener<WalletRealNameResultNotifyEvent> {
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 323604482;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            WalletSetPasswordUI walletSetPasswordUI = WalletSetPasswordUI.this;
            walletSetPasswordUI.f170068i.dead();
            int i16 = ((WalletRealNameResultNotifyEvent) iEvent).f52314g.f214693a;
            if (i16 != -1 && i16 != 0) {
                return false;
            }
            com.tencent.mm.sdk.platformtools.m2.j("WalletSetPasswordUI", "WalletSetPasswordUI finish", null);
            walletSetPasswordUI.finish();
            return false;
        }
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
        this.f170067h = (ScrollView) findViewById(R.id.root_view);
        this.f170065f = (TextView) findViewById(R.id.pes);
        this.f170066g = (TextView) findViewById(R.id.pen);
        com.tencent.mm.wallet_core.ui.r1.d(this.f170065f);
        if (getInput().getBoolean("key_is_forgot_process", false) && !com.tencent.mm.sdk.platformtools.x8.K0(getInput().getString("key_identity")) && getInput().getInt("key_id_type", -1) != -1 && !com.tencent.mm.sdk.platformtools.x8.K0(getInput().getString("key_true_name"))) {
            this.f170066g.setVisibility(4);
        }
        if ((getProcess() == null || !"ModifyPwdProcess".equals(getProcess().e())) && getProcess() != null && "ResetPwdProcessByToken".equals(getProcess().e())) {
            String string = getInput().getString("key_pwd_title");
            String string2 = getInput().getString("key_pwd_desc");
            if (!com.tencent.mm.sdk.platformtools.x8.K0(string)) {
                this.f170065f.setText(string);
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(string2)) {
                this.f170066g.setText(string2);
                this.f170066g.setVisibility(0);
            }
        }
        if (getInput().getInt("key_err_code", 0) == -1002) {
            this.f170066g.setTextColor(getResources().getColor(R.color.ac));
            this.f170066g.setText(nt0.w1.J() ? getString(R.string.kzr) : getString(R.string.kzq));
            getInput().putInt("key_err_code", 0);
        }
        EditHintPasswdView editHintPasswdView = (EditHintPasswdView) findViewById(R.id.hdh);
        this.f170064e = editHintPasswdView;
        z95.p.b(editHintPasswdView);
        View viewFindViewById = findViewById(R.id.aiq);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/wallet_core/ui/WalletSetPasswordUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/wallet_core/ui/WalletSetPasswordUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f170064e.setOnInputValidListener(new w8(this));
        setTenpayKBStateListener(new y8(this));
        hideKeyboardPushDownBtn();
        setEditFocusListener(this.f170064e, 0, false);
        showTenpayKB();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean needConfirmFinish() {
        return !(getProcess() instanceof com.tencent.mm.plugin.wallet_core.id_verify.a);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        overridePendingTransition(R.anim.ea, R.anim.e6);
        setActionbarColor(getContext().getResources().getColor(R.color.aaw));
        hideActionbarLine();
        setMMTitle("");
        initView();
        com.tencent.mm.plugin.wallet_core.utils.a1.d(this, getInput(), 5);
        setBackBtn(new v8(this));
        if (com.tencent.mm.wallet_core.ui.r1.S()) {
            getWindow().addFlags(8192);
            if (!((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_android_revert_overlay_hidden, false) && Build.VERSION.SDK_INT >= 31) {
                try {
                    if (u3.j.a(getContext(), "android.permission.HIDE_OVERLAY_WINDOWS") == 0) {
                        getWindow().setHideOverlayWindows(true);
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("WalletSetPasswordUI", "no permission", null);
                        ql3.f.INSTANCE.kvStat(28867, "100");
                    }
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("WalletSetPasswordUI", e16, "", new Object[0]);
                    return;
                }
            }
        }
        this.f170068i.alive();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f170068i.dead();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        this.f170064e.requestFocus();
        super.onResume();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        return false;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(com.tencent.mm.plugin.wallet_core.utils.t.class);
    }
}
