package com.tencent.mm.plugin.collect.ui;

import android.app.Dialog;
import android.content.Intent;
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
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import ep1.t1;
import ep1.z1;
import hp1.a0;
import hp1.b0;
import hp1.c0;
import hp1.d0;
import hp1.e0;
import hp1.f0;
import hp1.g0;
import hp1.h0;
import hp1.i0;
import hp1.j0;
import hp1.t;
import hp1.v;
import hp1.x;
import hp1.z;
import java.util.HashSet;
import tw4.e1;
import w90.e;
import xf4.l;
import z95.p;

/* loaded from: classes10.dex */
public class CollectCreateQRCodeNewUI extends WalletBaseUI {

    /* renamed from: e, reason: collision with root package name */
    public WalletFormView f90960e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f90961f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f90962g;

    /* renamed from: i, reason: collision with root package name */
    public WcPayKeyboard f90964i;

    /* renamed from: h, reason: collision with root package name */
    public String f90963h = "";

    /* renamed from: m, reason: collision with root package name */
    public int f90965m = 0;

    /* renamed from: n, reason: collision with root package name */
    public final Runnable f90966n = new a0(this);

    public static void L6(CollectCreateQRCodeNewUI collectCreateQRCodeNewUI, String str) {
        collectCreateQRCodeNewUI.getClass();
        m2.j("MicroMsg.CollectCreateQRCodeNewUI", "showErrorDialog,errMsg:%s", str);
        r1 r1Var = new r1(collectCreateQRCodeNewUI.getContext());
        r1Var.t("");
        r1Var.g(str);
        r1Var.a(true);
        r1Var.m(R.string.l_e);
        r1Var.l(new z(collectCreateQRCodeNewUI));
        r1Var.o();
    }

    public static void M6(CollectCreateQRCodeNewUI collectCreateQRCodeNewUI) {
        collectCreateQRCodeNewUI.getClass();
        m2.j("MicroMsg.CollectCreateQRCodeNewUI", "onClick() edit desc", null);
        collectCreateQRCodeNewUI.hideTenpayKB();
        collectCreateQRCodeNewUI.hideWcKb();
        l.b(collectCreateQRCodeNewUI, collectCreateQRCodeNewUI.getString(R.string.b9y), collectCreateQRCodeNewUI.f90963h, "", true, 32, new v(collectCreateQRCodeNewUI), new x(collectCreateQRCodeNewUI));
    }

    public final void N6() {
        if (x8.K0(this.f90963h)) {
            String string = getString(R.string.b9y);
            com.tencent.mm.wallet_core.ui.r1.y0(this.f90961f, string, 0, string.length(), new com.tencent.mm.wallet_core.ui.a0((com.tencent.mm.wallet_core.ui.z) new t(this), true), getContext());
            this.f90961f.setVisibility(0);
            this.f90962g.setVisibility(8);
            return;
        }
        String string2 = getString(R.string.b_0);
        String string3 = getString(R.string.b9z, this.f90963h, string2);
        ((e) ((x90.x) n0.c(x90.x.class))).getClass();
        SpannableString spannableStringI = com.tencent.mm.pluginsdk.ui.span.a0.i(this, string3);
        com.tencent.mm.wallet_core.ui.r1.y0(this.f90962g, spannableStringI.toString(), spannableStringI.length() - string2.length(), spannableStringI.length(), new com.tencent.mm.wallet_core.ui.a0((com.tencent.mm.wallet_core.ui.z) new j0(this), true), getContext());
        this.f90961f.setVisibility(8);
        this.f90962g.setVisibility(0);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44748z7;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f90960e = (WalletFormView) findViewById(R.id.f42346jq4);
        EditText editText = (EditText) findViewById(R.id.pbn);
        ((TextView) findViewById(R.id.f43810pf5)).setTextSize(1, 56.0f);
        editText.setTextSize(1, 56.0f);
        p.g(this.f90960e);
        com.tencent.mm.wallet_core.ui.r1.x0(this.f90960e.getContentEt());
        String stringExtra = getIntent().getStringExtra("key_currency_unit");
        if (x8.K0(stringExtra)) {
            this.f90960e.getTitleTv().setText(c2.b());
        } else {
            this.f90960e.getTitleTv().setText(stringExtra);
        }
        this.f90960e.b(new d0(this));
        this.f90960e.r(7, 2);
        this.f90962g = (TextView) findViewById(R.id.f40456c34);
        this.f90961f = (TextView) findViewById(R.id.f40454c32);
        N6();
        WcPayKeyboard wcPayKeyboard = (WcPayKeyboard) findViewById(R.id.pok);
        this.f90964i = wcPayKeyboard;
        wcPayKeyboard.h();
        this.f90964i.setActionText(getString(R.string.b9t));
        this.f90960e.getContentEt().setOnEditorActionListener(new f0(this, new e0(this)));
        ((RelativeLayout.LayoutParams) this.f90964i.getLayoutParams()).addRule(12);
        this.f90964i.e(false);
        setWPKeyboard(this.f90960e.getContentEt(), true, false);
        this.f90960e.setmContentAbnormalMoneyCheck(true);
        this.f90960e.post(new g0(this));
        setMMTitle(R.string.b9w);
        setBackBtn(new h0(this));
        ((ScrollView) findViewById(R.id.root_view)).setOnTouchListener(new i0(this));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        addSceneEndListener(1335);
        initView();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        removeSceneEndListener(1335);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.widget.dialog.i
    public void onDialogDismiss(Dialog dialog) {
        m2.j("MicroMsg.CollectCreateQRCodeNewUI", "onDialogDismiss()", null);
        x3.i(this.f90966n, 300L);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        m2.j("MicroMsg.CollectCreateQRCodeNewUI", "onPause()", null);
        if (this.f90964i.p()) {
            return;
        }
        this.f90965m = 3;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m2.j("MicroMsg.CollectCreateQRCodeNewUI", "onResume()", null);
        if (this.f90965m == 3 && isHandleAutoShowNormalStWcKb()) {
            showNormalStWcKb();
        }
        this.f90965m = 2;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.CollectCreateQRCodeNewUI", "errType: %s \uff0cerrCode\uff1a%s, errMsg\uff1a%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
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
                m2.e("MicroMsg.CollectCreateQRCodeNewUI", "net error: %s", t1Var);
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
                        e1.z(getContext(), t1Var.f222844g, t1Var.f222847m, t1Var.f222849o, t1Var.f222848n, new b0(this, t1Var), new c0(this));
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
