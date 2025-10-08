package com.tencent.mm.plugin.wallet.wecoin.ui;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.lifecycle.c1;
import androidx.lifecycle.k1;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.wallet.wecoin.model.WecoinEncashKVData;
import com.tencent.mm.pluginsdk.ui.span.w0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.ui.oj;
import com.tencent.mm.wallet_core.keyboard.WcPayKeyboard;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.a0;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import com.tencent.mm.wallet_core.ui.z;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import df4.n;
import ef4.a1;
import ef4.b1;
import ef4.d1;
import ef4.e1;
import ef4.f1;
import ef4.g1;
import ef4.l1;
import ef4.s0;
import ef4.t0;
import ef4.u0;
import ef4.v0;
import ef4.x0;
import ef4.z0;
import eo.h;
import ie0.a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oq4.l;
import w90.e;
import wq4.mz6;
import x90.x;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/wallet/wecoin/ui/WeCoinEncashView;", "Lcom/tencent/mm/wallet_core/ui/WalletBaseUI;", "<init>", "()V", "plugin-wxpay_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public class WeCoinEncashView extends WalletBaseUI {

    /* renamed from: w */
    public static WeakReference f169132w = new WeakReference(null);

    /* renamed from: e */
    public TextView f169133e;

    /* renamed from: f */
    public ViewGroup f169134f;

    /* renamed from: g */
    public WalletFormView f169135g;

    /* renamed from: h */
    public TextView f169136h;

    /* renamed from: i */
    public ScrollView f169137i;

    /* renamed from: m */
    public n f169138m;

    /* renamed from: n */
    public CharSequence f169139n;

    /* renamed from: o */
    public boolean f169140o;

    /* renamed from: q */
    public int f169142q;

    /* renamed from: r */
    public ViewGroup f169143r;

    /* renamed from: s */
    public TextView f169144s;

    /* renamed from: t */
    public TextView f169145t;

    /* renamed from: u */
    public String f169146u;

    /* renamed from: p */
    public final int f169141p = a3.f181960a.getResources().getColor(R.color.FG_1);

    /* renamed from: v */
    public final Runnable f169147v = new s0(this);

    public final void M6(boolean z16) {
        m2.j("MicroMsg.WeCoinEncashView", "check enable: %s", Boolean.valueOf(z16));
        if (z16 && this.f169140o) {
            this.mWcKeyboard.e(true);
        } else {
            this.mWcKeyboard.e(false);
        }
    }

    public final void N6(mz6 mz6Var) {
        m2.j("MicroMsg.WeCoinEncashView", "startCheckPwdUI, params " + mz6Var, null);
        g0.INSTANCE.y(1581, 93);
        if (mz6Var == null) {
            n nVar = this.f169138m;
            if (nVar != null) {
                nVar.A3("", null, 0, this);
                return;
            } else {
                o.o("mViewModel");
                throw null;
            }
        }
        Intent intent = new Intent();
        intent.putExtra("appId", mz6Var.f405281d);
        intent.putExtra("timeStamp", mz6Var.f405284g);
        intent.putExtra("nonceStr", mz6Var.f405286i);
        intent.putExtra("packageExt", mz6Var.f405282e);
        intent.putExtra("signtype", mz6Var.f405283f);
        intent.putExtra("paySignature", mz6Var.f405285h);
        intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 1);
        l.o(this, "wallet_core", ".ui.WalletCheckPwdUI", intent, 3001, false);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cc;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        TextView tipsTv;
        setBackBtn(new a1(this));
        setActionbarColor(getResources().getColor(R.color.a07));
        hideActionbarLine();
        View viewFindViewById = findViewById(R.id.hdp);
        o.f(viewFindViewById, "findViewById(...)");
        this.f169135g = (WalletFormView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.dg_);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f169133e = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.j8i);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f169134f = (ViewGroup) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.ohf);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f169136h = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.ixe);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f169137i = (ScrollView) viewFindViewById5;
        WalletFormView walletFormView = this.f169135g;
        if (walletFormView == null) {
            o.o("mInputMoneyText");
            throw null;
        }
        walletFormView.getTitleTv().setText("\u00a5");
        TextView textView = this.f169136h;
        if (textView == null) {
            o.o("mTotalBalanceWithdrawTip");
            throw null;
        }
        textView.setText("");
        TextView textView2 = this.f169136h;
        if (textView2 == null) {
            o.o("mTotalBalanceWithdrawTip");
            throw null;
        }
        textView2.setClickable(true);
        TextView textView3 = this.f169136h;
        if (textView3 == null) {
            o.o("mTotalBalanceWithdrawTip");
            throw null;
        }
        textView3.setOnTouchListener(new w0(this));
        oj.o0(((TextView) findViewById(R.id.iu9)).getPaint(), 0.8f);
        setMMTitle(R.string.kf5);
        this.f169142q = 1;
        View viewFindViewById6 = findViewById(R.id.cpq);
        o.f(viewFindViewById6, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewFindViewById6;
        this.f169143r = viewGroup;
        viewGroup.setOnClickListener(new b1(this));
        View viewFindViewById7 = findViewById(R.id.cpr);
        o.f(viewFindViewById7, "findViewById(...)");
        this.f169144s = (TextView) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.cps);
        o.f(viewFindViewById8, "findViewById(...)");
        this.f169145t = (TextView) viewFindViewById8;
        WcPayKeyboard wcPayKeyboard = (WcPayKeyboard) findViewById(R.id.pok);
        this.mWcKeyboard = wcPayKeyboard;
        ViewGroup.LayoutParams layoutParams = wcPayKeyboard.getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.addRule(12);
        this.mWcKeyboard.setLayoutParams(layoutParams2);
        WalletFormView walletFormView2 = this.f169135g;
        if (walletFormView2 == null) {
            o.o("mInputMoneyText");
            throw null;
        }
        setWPKeyboard(walletFormView2.getContentEt(), false, false);
        n nVar = this.f169138m;
        if (nVar == null) {
            o.o("mViewModel");
            throw null;
        }
        String str = nVar.f211014h;
        String str2 = (str == null || str.length() == 0) ^ true ? str : null;
        if (str2 != null && (tipsTv = this.mWcKeyboard.getTipsTv()) != null) {
            tipsTv.setText(((e) ((x) n0.c(x.class))).hb(this, str2, 14, false, 1, null));
            tipsTv.setMovementMethod(LinkMovementMethod.getInstance());
            tipsTv.setTypeface(null, 0);
            WcPayKeyboard wcPayKeyboard2 = this.mWcKeyboard;
            wcPayKeyboard2.f200459t.setVisibility(0);
            wcPayKeyboard2.s();
        }
        this.mWcKeyboard.setActionText(getString(R.string.kf5));
        if (h.b(27)) {
            WalletFormView walletFormView3 = this.f169135g;
            if (walletFormView3 == null) {
                o.o("mInputMoneyText");
                throw null;
            }
            walletFormView3.p();
        }
        ViewGroup viewGroup2 = this.f169134f;
        if (viewGroup2 == null) {
            o.o("mainContent");
            throw null;
        }
        viewGroup2.setOnTouchListener(new z0(this));
        M6(false);
        WalletFormView walletFormView4 = this.f169135g;
        if (walletFormView4 == null) {
            o.o("mInputMoneyText");
            throw null;
        }
        walletFormView4.b(new d1(this));
        setTenpayKBStateListener(new e1(this));
        g1 g1Var = new g1(this);
        WalletFormView walletFormView5 = this.f169135g;
        if (walletFormView5 == null) {
            o.o("mInputMoneyText");
            throw null;
        }
        walletFormView5.getContentEt().setOnEditorActionListener(new f1(g1Var));
        long longExtra = getIntent().getLongExtra("wecoin_income_balance", 0L);
        if (longExtra > 0) {
            String string = getString(R.string.l9m, Double.valueOf(ff4.h.c(longExtra + "", "100", 2)));
            o.f(string, "getString(...)");
            int length = string.length();
            SpannableString spannableString = new SpannableString(string + ' ' + getString(R.string.l9n));
            spannableString.setSpan(new a0((z) new l1(this, longExtra), true), length, spannableString.length(), 18);
            this.f169139n = spannableString;
            TextView textView4 = this.f169136h;
            if (textView4 == null) {
                o.o("mTotalBalanceWithdrawTip");
                throw null;
            }
            textView4.setText(spannableString);
        }
        View viewFindViewById9 = findViewById(R.id.pf5);
        if (viewFindViewById9 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            a.d(viewFindViewById9, arrayList.toArray(), "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinEncashView", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById9.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(viewFindViewById9, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinEncashView", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewFindViewById10 = findViewById(R.id.bek);
        if (viewFindViewById10 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        a.d(viewFindViewById10, arrayList2.toArray(), "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinEncashView", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById10.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(viewFindViewById10, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinEncashView", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean isHandleAutoShowNormalStWcKb() {
        this.mWcKeyboard.o();
        return this.mWcKeyboard.o();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        m2.j("MicroMsg.WeCoinEncashView", "onActivityResult() requestCode:%s, resultCode:%s", Integer.valueOf(i16), Integer.valueOf(i17));
        super.onActivityResult(i16, i17, intent);
        if (i16 == 3001) {
            if (i17 != -1) {
                if (i17 == 0) {
                    n nVar = this.f169138m;
                    if (nVar == null) {
                        o.o("mViewModel");
                        throw null;
                    }
                    nVar.C3(5);
                    g0.INSTANCE.y(1581, 94);
                    return;
                }
                return;
            }
            String stringExtra = intent != null ? intent.getStringExtra("token") : null;
            this.f169146u = stringExtra;
            if (stringExtra == null || stringExtra.length() == 0) {
                n nVar2 = this.f169138m;
                if (nVar2 == null) {
                    o.o("mViewModel");
                    throw null;
                }
                nVar2.C3(5);
                g0.INSTANCE.y(1581, 94);
                return;
            }
            g0.INSTANCE.y(1581, 95);
            String str = this.f169146u;
            if (str != null) {
                n nVar3 = this.f169138m;
                if (nVar3 != null) {
                    nVar3.A3(str, null, 0, this);
                } else {
                    o.o("mViewModel");
                    throw null;
                }
            }
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        c1 c1VarA = k1.a(this, new df4.o(getIntent().getByteArrayExtra("WECOIN_TAX_CUT_ENTRANCE_INFO"), getIntent().getIntExtra("WECOIN_BUSINESS_ID", 1))).a(n.class);
        o.f(c1VarA, "get(...)");
        n nVar = (n) c1VarA;
        nVar.f211015i = this;
        this.f169138m = nVar;
        nVar.f211011e = getIntent().getIntExtra("WECOIN_ENCASH_SCENE", 0);
        n nVar2 = this.f169138m;
        if (nVar2 == null) {
            o.o("mViewModel");
            throw null;
        }
        nVar2.f211012f = getIntent().getIntExtra("WECOIN_ENCASH_BIZ_TYPE", 0);
        n nVar3 = this.f169138m;
        if (nVar3 == null) {
            o.o("mViewModel");
            throw null;
        }
        nVar3.f211013g = getIntent().getStringExtra("WECOIN_ENCASH_BIZ_ACCT_ID");
        n nVar4 = this.f169138m;
        if (nVar4 == null) {
            o.o("mViewModel");
            throw null;
        }
        nVar4.f211014h = getIntent().getStringExtra("WECOIN_ENCASH_KEYBOARD_TIPS");
        StringBuilder sb6 = new StringBuilder("initModel encashScene:");
        n nVar5 = this.f169138m;
        if (nVar5 == null) {
            o.o("mViewModel");
            throw null;
        }
        sb6.append(nVar5.f211011e);
        sb6.append(", biz_type:");
        n nVar6 = this.f169138m;
        if (nVar6 == null) {
            o.o("mViewModel");
            throw null;
        }
        sb6.append(nVar6.f211012f);
        sb6.append(", biz_acct_id:");
        n nVar7 = this.f169138m;
        if (nVar7 == null) {
            o.o("mViewModel");
            throw null;
        }
        sb6.append(nVar7.f211013g);
        sb6.append(", keyboardTips:");
        n nVar8 = this.f169138m;
        if (nVar8 == null) {
            o.o("mViewModel");
            throw null;
        }
        sb6.append(nVar8.f211014h);
        m2.j("MicroMsg.WeCoinEncashView", sb6.toString(), null);
        initView();
        n nVar9 = this.f169138m;
        if (nVar9 == null) {
            o.o("mViewModel");
            throw null;
        }
        nVar9.f211024u.observe(this, new t0(this));
        n nVar10 = this.f169138m;
        if (nVar10 == null) {
            o.o("mViewModel");
            throw null;
        }
        nVar10.f211016m.observe(this, new u0(this));
        n nVar11 = this.f169138m;
        if (nVar11 == null) {
            o.o("mViewModel");
            throw null;
        }
        nVar11.f211017n.observe(this, new v0(this));
        n nVar12 = this.f169138m;
        if (nVar12 == null) {
            o.o("mViewModel");
            throw null;
        }
        nVar12.f211018o.observe(this, new ef4.w0(this));
        n nVar13 = this.f169138m;
        if (nVar13 == null) {
            o.o("mViewModel");
            throw null;
        }
        nVar13.f211019p.observe(this, new x0(this));
        n nVar14 = this.f169138m;
        if (nVar14 != null) {
            nVar14.f211023t = (WecoinEncashKVData) getIntent().getParcelableExtra("wecoin_enter_encash_business_kv_data");
        } else {
            o.o("mViewModel");
            throw null;
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        x3.l(this.f169147v);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.widget.dialog.i
    public void onDialogDismiss(Dialog dialog) {
        m2.j("MicroMsg.WeCoinEncashView", "onDialogDismiss()", null);
        if (this.f169142q == 2 && isHandleAutoShowNormalStWcKb()) {
            x3.i(this.f169147v, 300L);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent event) {
        o.g(event, "event");
        WcPayKeyboard wcPayKeyboard = this.mWcKeyboard;
        if (wcPayKeyboard == null || !wcPayKeyboard.onKeyUp(i16, event)) {
            return super.onKeyUp(i16, event);
        }
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        m2.j("MicroMsg.WeCoinEncashView", "onPause()", null);
        if (this.mWcKeyboard.p()) {
            return;
        }
        this.f169142q = 3;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m2.j("MicroMsg.WeCoinEncashView", "onResume()", null);
        if (this.f169142q == 3 && isHandleAutoShowNormalStWcKb()) {
            x3.i(this.f169147v, 300L);
        }
        this.f169142q = 2;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        return true;
    }
}
