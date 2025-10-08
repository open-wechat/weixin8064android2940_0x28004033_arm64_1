package com.tencent.mm.plugin.collect.ui;

import android.app.Dialog;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import ap1.a;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.r1;
import com.tencent.mm.wallet_core.keyboard.WcPayKeyboard;
import com.tencent.mm.wallet_core.model.c2;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.a0;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import com.tencent.mm.wallet_core.ui.z;
import ep1.t1;
import ep1.z1;
import hp1.a3;
import hp1.b3;
import hp1.c3;
import hp1.f3;
import hp1.g3;
import hp1.h3;
import hp1.i3;
import hp1.j3;
import hp1.k3;
import hp1.r2;
import hp1.t2;
import hp1.v2;
import hp1.x2;
import hp1.y2;
import hp1.z2;
import java.util.HashSet;
import tw4.e1;
import w90.e;
import x90.x;
import xf4.l;
import z95.p;

/* loaded from: classes10.dex */
public class WalletCollectQrCodeSettingUI extends WalletBaseUI {

    /* renamed from: e, reason: collision with root package name */
    public WalletFormView f91010e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f91011f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f91012g;

    /* renamed from: i, reason: collision with root package name */
    public WcPayKeyboard f91014i;

    /* renamed from: h, reason: collision with root package name */
    public String f91013h = "";

    /* renamed from: m, reason: collision with root package name */
    public int f91015m = 0;

    /* renamed from: n, reason: collision with root package name */
    public final Runnable f91016n = new y2(this);

    public static void L6(WalletCollectQrCodeSettingUI walletCollectQrCodeSettingUI, String str) {
        walletCollectQrCodeSettingUI.getClass();
        m2.j("MicroMsg.WalletCollectQrCodeSettingUI", "showErrorDialog,errMsg:%s", str);
        r1 r1Var = new r1(walletCollectQrCodeSettingUI.getContext());
        r1Var.t("");
        r1Var.g(str);
        r1Var.a(true);
        r1Var.m(R.string.l_e);
        r1Var.l(new x2(walletCollectQrCodeSettingUI));
        r1Var.o();
    }

    public static void M6(WalletCollectQrCodeSettingUI walletCollectQrCodeSettingUI, String str) {
        r1 r1Var = new r1(walletCollectQrCodeSettingUI.getContext());
        if (x8.K0(str)) {
            str = walletCollectQrCodeSettingUI.getContext().getString(R.string.l0g);
        }
        r1Var.g(str);
        r1Var.l(new z2(walletCollectQrCodeSettingUI));
        r1Var.n(walletCollectQrCodeSettingUI.getContext().getString(R.string.ke6));
        r1Var.o();
    }

    public static void N6(WalletCollectQrCodeSettingUI walletCollectQrCodeSettingUI) {
        walletCollectQrCodeSettingUI.getClass();
        m2.j("MicroMsg.WalletCollectQrCodeSettingUI", "onClick() edit desc", null);
        walletCollectQrCodeSettingUI.hideTenpayKB();
        walletCollectQrCodeSettingUI.hideWcKb();
        l.b(walletCollectQrCodeSettingUI, walletCollectQrCodeSettingUI.getString(R.string.b9y), walletCollectQrCodeSettingUI.f91013h, "", true, 32, new t2(walletCollectQrCodeSettingUI), new v2(walletCollectQrCodeSettingUI));
    }

    public final void O6() {
        if (x8.K0(this.f91013h)) {
            String string = getString(R.string.b9y);
            com.tencent.mm.wallet_core.ui.r1.y0(this.f91011f, string, 0, string.length(), new a0((z) new r2(this), true), getContext());
            this.f91011f.setVisibility(0);
            this.f91012g.setVisibility(8);
            return;
        }
        String string2 = getString(R.string.b_0);
        String string3 = getString(R.string.b9z, this.f91013h, string2);
        ((e) ((x) n0.c(x.class))).getClass();
        SpannableString spannableStringI = com.tencent.mm.pluginsdk.ui.span.a0.i(this, string3);
        com.tencent.mm.wallet_core.ui.r1.y0(this.f91012g, spannableStringI.toString(), spannableStringI.length() - string2.length(), spannableStringI.length(), new a0((z) new k3(this), true), getContext());
        this.f91011f.setVisibility(8);
        this.f91012g.setVisibility(0);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44748z7;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f91010e = (WalletFormView) findViewById(R.id.f42346jq4);
        EditText editText = (EditText) findViewById(R.id.pbn);
        ((TextView) findViewById(R.id.f43810pf5)).setTextSize(1, 56.0f);
        editText.setTextSize(1, 56.0f);
        if (Build.VERSION.SDK_INT >= 29) {
            editText.setTextCursorDrawable(R.drawable.f38100ps);
        }
        p.g(this.f91010e);
        com.tencent.mm.wallet_core.ui.r1.x0(this.f91010e.getContentEt());
        String stringExtra = getIntent().getStringExtra("key_currency_unit");
        if (x8.K0(stringExtra)) {
            this.f91010e.getTitleTv().setText(c2.b());
        } else {
            this.f91010e.getTitleTv().setText(stringExtra);
        }
        this.f91010e.b(new c3(this));
        this.f91010e.r(7, 2);
        this.f91012g = (TextView) findViewById(R.id.f40456c34);
        this.f91011f = (TextView) findViewById(R.id.f40454c32);
        O6();
        WcPayKeyboard wcPayKeyboard = (WcPayKeyboard) findViewById(R.id.pok);
        this.f91014i = wcPayKeyboard;
        wcPayKeyboard.h();
        this.f91014i.setActionText(getString(R.string.b9t));
        this.f91010e.getContentEt().setOnEditorActionListener(new g3(this, new f3(this)));
        ((RelativeLayout.LayoutParams) this.f91014i.getLayoutParams()).addRule(12);
        this.f91014i.e(false);
        setWPKeyboard(this.f91010e.getContentEt(), true, false);
        this.f91010e.setmContentAbnormalMoneyCheck(true);
        this.f91010e.post(new h3(this));
        setMMTitle(R.string.b9w);
        setBackBtn(new i3(this));
        ((ScrollView) findViewById(R.id.root_view)).setOnTouchListener(new j3(this));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        addSceneEndListener(1335);
        addSceneEndListener(1660);
        initView();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        removeSceneEndListener(1335);
        removeSceneEndListener(1660);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.widget.dialog.i
    public void onDialogDismiss(Dialog dialog) {
        m2.j("MicroMsg.WalletCollectQrCodeSettingUI", "onDialogDismiss()", null);
        x3.i(this.f91016n, 300L);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        m2.j("MicroMsg.WalletCollectQrCodeSettingUI", "onPause()", null);
        if (this.f91014i.p()) {
            return;
        }
        this.f91015m = 3;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m2.j("MicroMsg.WalletCollectQrCodeSettingUI", "onResume()", null);
        if (this.f91015m == 3 && isHandleAutoShowNormalStWcKb()) {
            showNormalStWcKb();
        }
        this.f91015m = 2;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.WalletCollectQrCodeSettingUI", "errType: %s \uff0cerrCode\uff1a%s, errMsg\uff1a%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (n1Var instanceof z1) {
            if (i16 == 0 && i17 == 0) {
                z1 z1Var = (z1) n1Var;
                Intent intent = new Intent();
                intent.putExtra("ftf_pay_url", z1Var.f222929d);
                intent.putExtra("key_error_level", z1Var.f222933h);
                intent.putExtra("ftf_fixed_fee", z1Var.f222930e);
                intent.putExtra("ftf_fixed_fee_type", z1Var.f222931f);
                intent.putExtra("ftf_fixed_desc", z1Var.f222932g);
                setResult(-1, intent);
                hideVKB();
                finish();
                return true;
            }
        } else if (n1Var instanceof t1) {
            t1 t1Var = (t1) n1Var;
            if (i16 != 0 || i17 != 0) {
                m2.e("MicroMsg.WalletCollectQrCodeSettingUI", "net error: %s", t1Var);
            } else {
                if (t1Var.f222843f == 0) {
                    Intent intent2 = new Intent();
                    intent2.putExtra("ftf_pay_url", t1Var.f222845h);
                    intent2.putExtra("ftf_fixed_fee", t1Var.f222857w / 100.0d);
                    intent2.putExtra("ftf_fixed_desc", t1Var.f222858x);
                    intent2.putExtra("key_currency_unit", t1Var.f222853s);
                    setResult(-1, intent2);
                    hideVKB();
                    finish();
                    return true;
                }
                int i18 = t1Var.f222846i;
                if (i18 == 0) {
                    e1.E(getContext(), t1Var.f222844g, t1Var.f222847m, false);
                    return true;
                }
                if (i18 == 1) {
                    if (!x8.K0(t1Var.f222848n) && !x8.K0(t1Var.f222849o)) {
                        e1.z(getContext(), t1Var.f222844g, t1Var.f222847m, t1Var.f222849o, t1Var.f222848n, new a3(this, t1Var), new b3(this));
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(a.class);
    }
}
