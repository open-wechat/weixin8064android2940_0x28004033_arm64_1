package com.tencent.mm.plugin.wallet_core.ui;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.method.KeyListener;
import android.view.KeyEvent;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.model.Authen;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.plugin.wallet_core.model.ElementQuery;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.wallet_core.ui.MMScrollView;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import java.util.Objects;

/* loaded from: classes10.dex */
public class WalletCardImportUI extends WalletBaseUI implements z95.i0, TextView.OnEditorActionListener {
    public static final /* synthetic */ int M = 0;
    public CheckBox F;
    public CheckBox G;
    public String H;
    public String I;

    /* renamed from: J */
    public String f169909J;

    /* renamed from: e */
    public Button f169910e;

    /* renamed from: f */
    public TextView f169911f;

    /* renamed from: g */
    public WalletFormView f169912g;

    /* renamed from: h */
    public WalletFormView f169913h;

    /* renamed from: i */
    public WalletFormView f169914i;

    /* renamed from: m */
    public WalletFormView f169915m;

    /* renamed from: n */
    public WalletFormView f169916n;

    /* renamed from: o */
    public WalletFormView f169917o;

    /* renamed from: p */
    public WalletFormView f169918p;

    /* renamed from: q */
    public WalletFormView f169919q;

    /* renamed from: r */
    public WalletFormView f169920r;

    /* renamed from: s */
    public WalletFormView f169921s;

    /* renamed from: t */
    public WalletFormView f169922t;

    /* renamed from: u */
    public WalletFormView f169923u;

    /* renamed from: v */
    public WalletFormView f169924v;

    /* renamed from: w */
    public WalletFormView f169925w;

    /* renamed from: x */
    public MMScrollView f169926x;

    /* renamed from: y */
    public WalletFormView f169927y;

    /* renamed from: z */
    public final com.tencent.mm.sdk.platformtools.q3 f169928z = new com.tencent.mm.sdk.platformtools.q3();
    public ElementQuery A = new ElementQuery();
    public Authen B = new Authen();
    public Orders C = null;
    public PayInfo D = null;
    public Bankcard E = null;
    public int K = 1;
    public final BaseAdapter L = new d3(this);

    public final boolean L6() {
        boolean z16 = this.F.isChecked();
        if (z16) {
            this.f169910e.setEnabled(true);
            this.f169910e.setClickable(true);
        } else {
            this.f169910e.setEnabled(false);
            this.f169910e.setClickable(false);
        }
        return z16;
    }

    public final void M6() {
        if (L6()) {
            com.tencent.mm.plugin.wallet_core.utils.a1.e();
            this.B = new Authen();
            getInput().putBoolean("key_is_follow_bank_username", this.G.isChecked());
            Bankcard bankcard = this.E;
            if (bankcard == null || com.tencent.mm.sdk.platformtools.x8.K0(bankcard.R2)) {
                String string = getInput().getString("key_card_id");
                if (this.f169927y.getVisibility() == 0) {
                    string = this.f169927y.getText();
                }
                this.B.f169538v = (PayInfo) getInput().getParcelable("key_pay_info");
                Authen authen = this.B;
                authen.f169532p = string;
                authen.f169526g = this.A.f169627s;
                authen.f169530n = this.K;
                authen.f169525f = getInput().getString("key_pwd1");
                if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f169914i.getText())) {
                    this.B.f169533q = this.f169914i.getText();
                }
                this.B.f169531o = this.f169918p.getText();
                this.B.f169539w = this.f169919q.getText();
                this.B.f169540x = this.f169920r.getText();
                Authen authen2 = this.B;
                authen2.f169541y = this.H;
                authen2.f169542z = this.I;
                authen2.A = this.f169909J;
                authen2.B = this.f169922t.getText();
                this.B.C = this.f169923u.getText();
                this.B.D = this.f169924v.getText();
                this.B.E = this.f169925w.getText();
                getInput().putString("key_mobile", com.tencent.mm.wallet_core.ui.r1.g0(this.B.f169531o));
                getInput().putBoolean("key_is_oversea", this.A.I == 2);
                this.B.f169529m = this.f169917o.getText();
                this.B.f169528i = this.f169915m.getText();
                this.B.f169534r = this.f169913h.getText();
                Objects.toString(this.B.f169538v);
                int i16 = this.A.I;
            } else {
                Authen authen3 = this.B;
                Bankcard bankcard2 = this.E;
                authen3.F = bankcard2.R2;
                authen3.f169527h = bankcard2.field_bindSerial;
                authen3.f169526g = bankcard2.field_bankcardType;
                authen3.f169530n = bankcard2.Q2;
                authen3.f169525f = getInput().getString("key_pwd1");
                this.B.f169535s = getInput().getString("kreq_token");
            }
            com.tencent.mm.wallet_core.a.g(this);
            if (getNetController().d(this.B, this.C)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCardElmentUI", "process controller deal with!!!", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletCardElmentUI", "error process in the tenpay!!", null);
            }
        }
    }

    public final boolean N6(WalletFormView walletFormView, String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            walletFormView.setVisibility(8);
            return false;
        }
        KeyListener keyListener = walletFormView.getKeyListener();
        walletFormView.setKeyListener(null);
        walletFormView.setEnabled(false);
        walletFormView.setClickable(false);
        walletFormView.setText(str);
        walletFormView.setKeyListener(keyListener);
        walletFormView.setVisibility(0);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x0124  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void O6() {
        /*
            Method dump skipped, instructions count: 466
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wallet_core.ui.WalletCardImportUI.O6():void");
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean getCancelable() {
        return false;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d5t;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        WalletFormView walletFormView = (WalletFormView) findViewById(R.id.pbb);
        this.f169927y = walletFormView;
        z95.p.a(walletFormView);
        WalletFormView walletFormView2 = (WalletFormView) findViewById(R.id.jms);
        this.f169918p = walletFormView2;
        z95.p.f(this, walletFormView2);
        WalletFormView walletFormView3 = (WalletFormView) findViewById(R.id.k3n);
        this.f169915m = walletFormView3;
        z95.p.h(this, walletFormView3);
        this.f169916n = (WalletFormView) findViewById(R.id.pby);
        WalletFormView walletFormView4 = (WalletFormView) findViewById(R.id.h83);
        this.f169917o = walletFormView4;
        z95.p.e(walletFormView4);
        this.f169912g = (WalletFormView) findViewById(R.id.pbk);
        WalletFormView walletFormView5 = (WalletFormView) findViewById(R.id.cpz);
        this.f169914i = walletFormView5;
        z95.p.c(this, walletFormView5);
        WalletFormView walletFormView6 = (WalletFormView) findViewById(R.id.cqm);
        this.f169913h = walletFormView6;
        z95.p.d(this, walletFormView6);
        this.f169911f = (TextView) findViewById(R.id.pek);
        this.f169919q = (WalletFormView) findViewById(R.id.g6v);
        this.f169920r = (WalletFormView) findViewById(R.id.ht8);
        this.f169921s = (WalletFormView) findViewById(R.id.a4d);
        this.f169922t = (WalletFormView) findViewById(R.id.mo);
        this.f169923u = (WalletFormView) findViewById(R.id.ku3);
        this.f169924v = (WalletFormView) findViewById(R.id.l0a);
        WalletFormView walletFormView7 = (WalletFormView) findViewById(R.id.d_j);
        this.f169925w = walletFormView7;
        if (walletFormView7 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CommonHintViewConfig", "hy: param error", null);
        } else {
            walletFormView7.setLogicDelegate(new z95.f());
        }
        this.F = (CheckBox) findViewById(R.id.nu);
        this.G = (CheckBox) findViewById(R.id.np);
        this.f169910e = (Button) findViewById(R.id.kao);
        MMScrollView mMScrollView = (MMScrollView) findViewById(R.id.pf3);
        this.f169926x = mMScrollView;
        mMScrollView.a(mMScrollView, mMScrollView);
        this.f169926x.setOnSizeChangeListener(new u2(this));
        this.f169915m.setOnInputValidChangeListener(this);
        this.f169927y.setOnInputValidChangeListener(this);
        this.f169916n.setOnInputValidChangeListener(this);
        this.f169917o.setOnInputValidChangeListener(this);
        this.f169918p.setOnInputValidChangeListener(this);
        this.f169914i.setOnInputValidChangeListener(this);
        this.f169913h.setOnInputValidChangeListener(this);
        this.f169919q.setOnInputValidChangeListener(this);
        this.f169920r.setOnInputValidChangeListener(this);
        this.f169921s.setOnInputValidChangeListener(this);
        this.f169922t.setOnInputValidChangeListener(this);
        this.f169923u.setOnInputValidChangeListener(this);
        this.f169924v.setOnInputValidChangeListener(this);
        this.f169925w.setOnInputValidChangeListener(this);
        this.f169915m.setOnEditorActionListener(this);
        this.f169927y.setOnEditorActionListener(this);
        this.f169916n.setOnEditorActionListener(this);
        this.f169917o.setOnEditorActionListener(this);
        this.f169918p.setOnEditorActionListener(this);
        this.f169914i.setOnEditorActionListener(this);
        this.f169913h.setOnEditorActionListener(this);
        this.f169919q.setOnEditorActionListener(this);
        this.f169920r.setOnEditorActionListener(this);
        this.f169921s.setOnEditorActionListener(this);
        this.f169922t.setOnEditorActionListener(this);
        this.f169923u.setOnEditorActionListener(this);
        this.f169924v.setOnEditorActionListener(this);
        this.f169925w.setOnEditorActionListener(this);
        this.f169912g.setOnClickListener(new v2(this));
        this.f169916n.setOnClickListener(new w2(this));
        this.F.setChecked(true);
        this.F.setOnCheckedChangeListener(new x2(this));
        this.G.setChecked(true);
        findViewById(R.id.nn).setOnClickListener(new z2(this));
        this.f169921s.setOnClickListener(new a3(this));
        this.f169910e.setOnClickListener(new b3(this));
        O6();
        L6();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCardElmentUI", "onAcvityResult requestCode:" + i16, null);
        if (i17 != -1) {
            return;
        }
        if (i16 == 1) {
            this.A = (ElementQuery) intent.getParcelableExtra("elemt_query");
            O6();
        } else if (i16 == 2) {
            String stringExtra = intent.getStringExtra("CountryName");
            String stringExtra2 = intent.getStringExtra("Country");
            this.H = stringExtra + "|" + stringExtra2;
            String stringExtra3 = intent.getStringExtra("ProviceName");
            String stringExtra4 = intent.getStringExtra("CityName");
            if (!com.tencent.mm.sdk.platformtools.x8.K0(intent.getStringExtra("Contact_City"))) {
                this.I = stringExtra3 + "|" + intent.getStringExtra("Contact_Province");
                this.f169909J = stringExtra4 + "|" + intent.getStringExtra("Contact_City");
                this.f169921s.setText(stringExtra + " " + stringExtra4);
            } else if (com.tencent.mm.sdk.platformtools.x8.K0(intent.getStringExtra("Contact_Province"))) {
                this.f169909J = this.H;
                this.f169921s.setText(stringExtra);
            } else {
                this.f169909J = stringExtra3 + "|" + intent.getStringExtra("Contact_Province");
                this.f169921s.setText(stringExtra + " " + stringExtra3);
            }
            if ("US".equals(stringExtra2) || "CA".equals(stringExtra2) || this.A.F) {
                this.f169924v.setVisibility(0);
            } else {
                this.f169924v.setVisibility(8);
            }
        }
        L6();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.klf);
        this.A = (ElementQuery) getInput().getParcelable("elemt_query");
        this.C = (Orders) getInput().getParcelable("key_orders");
        this.D = (PayInfo) getInput().getParcelable("key_pay_info");
        this.E = (Bankcard) getInput().getParcelable("key_import_bankcard");
        if (this.D == null) {
            this.D = new PayInfo();
        }
        Objects.toString(this.D);
        initView();
        this.f169926x.pageScroll(33);
        com.tencent.mm.plugin.wallet_core.utils.a1.d(this, getInput(), 3);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, android.app.Activity
    public Dialog onCreateDialog(int i16) {
        if (i16 != 1) {
            return super.onCreateDialog(i16);
        }
        com.tencent.mm.ui.widget.dialog.h2 h2Var = new com.tencent.mm.ui.widget.dialog.h2(this, R.style.pf);
        h2Var.setContentView(R.layout.d6z);
        ListView listView = (ListView) h2Var.findViewById(R.id.mf);
        listView.setAdapter((ListAdapter) this.L);
        listView.setOnItemClickListener(new c3(this));
        return h2Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        if (i16 != 5) {
            M6();
            return false;
        }
        M6();
        return true;
    }

    @Override // z95.i0
    public void onInputValidChange(boolean z16) {
        L6();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (i16 != 0 || i17 != 0) {
            return false;
        }
        Bundle input = getInput();
        Objects.toString(this.D);
        if (!(n1Var instanceof jf4.e0)) {
            return false;
        }
        input.putBoolean("intent_bind_end", true);
        com.tencent.mm.wallet_core.a.d(this, input);
        tw4.e1.S(this, getString(R.string.kft));
        return true;
    }
}
