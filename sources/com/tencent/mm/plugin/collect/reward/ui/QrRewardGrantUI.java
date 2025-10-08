package com.tencent.mm.plugin.collect.reward.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.F2fPayCheckEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.wallet_core.ui.WalletTextView;
import com.tencent.mm.wallet_core.ui.WcPayBannerView;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import com.tencent.mm.wallet_core.ui.r1;
import dl.i9;
import java.lang.ref.WeakReference;
import rd5.t0;
import rd5.u0;
import wq4.fl4;

/* loaded from: classes10.dex */
public class QrRewardGrantUI extends QrRewardBaseUI {
    public static final /* synthetic */ int L = 0;
    public String A;
    public String B;
    public String C;
    public String D;
    public String E;
    public String F;
    public int G;
    public String H;
    public String I;

    /* renamed from: J */
    public fl4 f90792J;
    public final IListener K = new AnonymousClass8(com.tencent.mm.app.b0.f50648d);

    /* renamed from: e */
    public CdnImageView f90793e;

    /* renamed from: f */
    public TextView f90794f;

    /* renamed from: g */
    public TextView f90795g;

    /* renamed from: h */
    public WalletTextView f90796h;

    /* renamed from: i */
    public LinearLayout f90797i;

    /* renamed from: m */
    public WalletFormView f90798m;

    /* renamed from: n */
    public MMEditText f90799n;

    /* renamed from: o */
    public Button f90800o;

    /* renamed from: p */
    public RadioButton f90801p;

    /* renamed from: q */
    public WcPayBannerView f90802q;

    /* renamed from: r */
    public int f90803r;

    /* renamed from: s */
    public int f90804s;

    /* renamed from: t */
    public String f90805t;

    /* renamed from: u */
    public String f90806u;

    /* renamed from: v */
    public String f90807v;

    /* renamed from: w */
    public String f90808w;

    /* renamed from: x */
    public String f90809x;

    /* renamed from: y */
    public String f90810y;

    /* renamed from: z */
    public int f90811z;

    /* renamed from: com.tencent.mm.plugin.collect.reward.ui.QrRewardGrantUI$8 */
    public class AnonymousClass8 extends IListener<F2fPayCheckEvent> {
        public AnonymousClass8(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1822922800;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            F2fPayCheckEvent f2fPayCheckEvent = (F2fPayCheckEvent) iEvent;
            i9 i9Var = f2fPayCheckEvent.f51572g;
            if (i9Var.f213135c) {
                m2.f("MicroMsg.QrRewardGrantUI", "F2fPayCheckEvent is from kinda", null);
                i9 i9Var2 = f2fPayCheckEvent.f51572g;
                if (i9Var2.f213136d == 1) {
                    QrRewardGrantUI qrRewardGrantUI = QrRewardGrantUI.this;
                    String str = i9Var2.f213133a;
                    String str2 = i9Var2.f213134b;
                    int i16 = QrRewardGrantUI.L;
                    qrRewardGrantUI.R6(str, str2);
                    QrRewardGrantUI.this.setResult(-1);
                    u0 u0Var = t0.f344539d;
                    j jVar = new j(this);
                    t0 t0Var = (t0) u0Var;
                    t0Var.getClass();
                    t0Var.z(jVar, 100L, false);
                }
            } else {
                QrRewardGrantUI qrRewardGrantUI2 = QrRewardGrantUI.this;
                String str3 = i9Var.f213133a;
                String str4 = i9Var.f213134b;
                int i17 = QrRewardGrantUI.L;
                qrRewardGrantUI2.R6(str3, str4);
            }
            return false;
        }
    }

    public static boolean L6(QrRewardGrantUI qrRewardGrantUI, int i16) {
        boolean z16;
        boolean z17;
        if (qrRewardGrantUI.f90804s == 1) {
            z16 = false;
            z17 = true;
        } else if (i16 <= 0.0d) {
            z17 = false;
            z16 = true;
        } else if (i16 <= qrRewardGrantUI.G) {
            qrRewardGrantUI.f90798m.setContentTextColorRes(R.color.a0c);
            z16 = false;
            z17 = true;
        } else {
            qrRewardGrantUI.f90798m.setContentTextColorRes(R.color.a9);
            z17 = false;
            z16 = false;
        }
        if (z17) {
            if (qrRewardGrantUI.f90795g.isShown()) {
                qrRewardGrantUI.f90795g.startAnimation(AnimationUtils.loadAnimation(qrRewardGrantUI, R.anim.cs));
                qrRewardGrantUI.f90795g.setVisibility(8);
            }
            qrRewardGrantUI.f90800o.setEnabled(true);
        } else {
            if (!z16 && !qrRewardGrantUI.f90795g.isShown()) {
                qrRewardGrantUI.f90795g.startAnimation(AnimationUtils.loadAnimation(qrRewardGrantUI, R.anim.c8));
                qrRewardGrantUI.f90795g.setVisibility(0);
            }
            qrRewardGrantUI.f90800o.setEnabled(false);
        }
        return z17;
    }

    public static void M6(QrRewardGrantUI qrRewardGrantUI) {
        qrRewardGrantUI.getClass();
        m2.j("MicroMsg.QrRewardGrantUI", "start pay", null);
        PayInfo payInfo = new PayInfo();
        payInfo.f181654m = qrRewardGrantUI.f90806u;
        payInfo.f181649e = 48;
        payInfo.f181651g = qrRewardGrantUI.f90811z;
        Bundle bundle = new Bundle();
        bundle.putString("extinfo_key_1", qrRewardGrantUI.A);
        bundle.putString("extinfo_key_2", qrRewardGrantUI.B);
        bundle.putString("extinfo_key_3", qrRewardGrantUI.f90805t);
        bundle.putString("extinfo_key_7", qrRewardGrantUI.f90799n.getText().toString().replace("\n", ""));
        bundle.putString("extinfo_key_27", qrRewardGrantUI.I);
        bundle.putString("extinfo_key_28", qrRewardGrantUI.H);
        int intExtra = qrRewardGrantUI.getIntent().getIntExtra("key_chat_type", 0);
        int intExtra2 = qrRewardGrantUI.getIntent().getIntExtra("key_send_type", 0);
        bundle.putInt("chat_type", intExtra);
        bundle.putInt("send_type", intExtra2);
        payInfo.f181662u = bundle;
        if (qrRewardGrantUI.mKindaEnable) {
            ((mq4.p) bv4.n0.c(mq4.p.class)).startSNSPay(qrRewardGrantUI, payInfo);
        } else {
            mq4.z.e(qrRewardGrantUI, payInfo, 1);
        }
    }

    public static void O6(QrRewardGrantUI qrRewardGrantUI) {
        String strReplace = qrRewardGrantUI.f90799n.getText().toString().replace("\n", "");
        boolean zIsChecked = qrRewardGrantUI.f90801p.isChecked();
        m2.j("MicroMsg.QrRewardGrantUI", "do place order, amt: %s, amtType: %s, payer desc: %s showPayInfo %s", Integer.valueOf(qrRewardGrantUI.f90803r), Integer.valueOf(qrRewardGrantUI.f90804s), strReplace, Integer.valueOf(zIsChecked ? 1 : 0));
        fp1.g gVar = new fp1.g(qrRewardGrantUI.f90803r, qrRewardGrantUI.f90804s, qrRewardGrantUI.A, qrRewardGrantUI.f90805t, strReplace, qrRewardGrantUI.f90811z, qrRewardGrantUI.C, qrRewardGrantUI.f90809x, qrRewardGrantUI.D, qrRewardGrantUI.E, qrRewardGrantUI.F, zIsChecked ? 1 : 0);
        gVar.f232562g = new WeakReference(qrRewardGrantUI);
        if (!qrRewardGrantUI.mKindaEnable) {
            qrRewardGrantUI.doSceneProgress(gVar);
        } else {
            qrRewardGrantUI.showLoading();
            qrRewardGrantUI.doSceneProgress(gVar, false);
        }
    }

    public final void R6(String str, String str2) {
        m2.j("MicroMsg.QrRewardGrantUI", "do pay check", null);
        if (x8.K0(this.f90806u)) {
            this.f90806u = str;
        }
        if (x8.K0(this.f90808w)) {
            this.f90808w = str2;
        }
        doSceneProgress(new fp1.f(this.f90806u, this.f90807v, this.f90808w, this.f90803r, this.f90809x, this.f90810y), false);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cbk;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Throwable {
        this.f90793e = (CdnImageView) findViewById(R.id.lfp);
        this.f90794f = (TextView) findViewById(R.id.lfq);
        this.f90796h = (WalletTextView) findViewById(R.id.lfu);
        this.f90797i = (LinearLayout) findViewById(R.id.lft);
        this.f90798m = (WalletFormView) findViewById(R.id.lfr);
        this.f90799n = (MMEditText) findViewById(R.id.lfs);
        this.f90800o = (Button) findViewById(R.id.lfv);
        if (oj.C()) {
            this.f90800o.setBackground(getContext().getResources().getDrawable(R.drawable.cvz));
        } else {
            this.f90800o.setBackground(getContext().getResources().getDrawable(R.drawable.avz));
        }
        this.f90795g = (TextView) findViewById(R.id.lfo);
        WcPayBannerView wcPayBannerView = (WcPayBannerView) findViewById(R.id.pga);
        this.f90802q = wcPayBannerView;
        wcPayBannerView.a();
        RadioButton radioButton = (RadioButton) findViewById(R.id.lht);
        this.f90801p = radioButton;
        radioButton.setChecked(true);
        this.f90795g.setText(getString(R.string.hpe, "" + Math.round(this.G / 100.0f)));
        if (x8.K0(this.I)) {
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ma(this.f90793e, this.A, 0.03f);
        } else {
            int iD = com.tencent.mm.sdk.platformtools.j.d(this, 50.0f);
            this.f90793e.setRoundCorner(true);
            this.f90793e.b(this.I, iD, iD, R.drawable.bhm);
        }
        String strK = x8.K0(this.H) ? r1.K(r1.z(this.A), 10) : this.H;
        TextView textView = this.f90794f;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        String string = getString(R.string.hp1, strK);
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(this, string));
        if (this.f90804s == 2) {
            m2.j("MicroMsg.QrRewardGrantUI", "edit layout", null);
            setEditFocusListener(this.f90798m, 2, false);
            this.f90798m.b(new b(this));
            this.f90798m.setVisibility(0);
            this.f90797i.setVisibility(8);
            this.f90798m.p();
            this.f90800o.setEnabled(false);
        } else {
            this.f90796h.setText(r1.o(this.f90803r / 100.0d));
            this.f90798m.setVisibility(8);
            this.f90797i.setVisibility(0);
        }
        this.f90800o.setOnClickListener(new c(this));
        findViewById(R.id.lhu).setOnClickListener(new d(this));
        this.f90801p.setOnCheckedChangeListener(new e(this));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 != 1) {
            super.onActivityResult(i16, i17, intent);
        } else if (i17 == -1) {
            setResult(-1);
            if (intent != null) {
                R6(intent.getStringExtra("key_reqKey"), intent.getStringExtra("key_trans_id"));
            }
            finish();
        }
    }

    @Override // com.tencent.mm.plugin.collect.reward.ui.QrRewardBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        super.onCreate(bundle);
        addSceneEndListener(1336);
        this.K.alive();
        setMMTitle(R.string.hp0);
        this.f90803r = getIntent().getIntExtra("key_money_amt", 20000);
        this.f90804s = getIntent().getIntExtra("key_amt_type", 0);
        this.f90805t = getIntent().getStringExtra("key_qrcode_desc");
        this.f90811z = getIntent().getIntExtra("key_channel", 0);
        this.f90809x = getIntent().getStringExtra("key_rcvr_open_id");
        this.A = getIntent().getStringExtra("key_rcvr_name");
        this.B = getIntent().getStringExtra("key_rcvr_true_name");
        this.C = getIntent().getStringExtra("key_scan_id");
        this.D = getIntent().getStringExtra("key_web_url");
        this.E = getIntent().getStringExtra("key_sxtend_1");
        this.F = getIntent().getStringExtra("key_sxtend_2");
        this.G = getIntent().getIntExtra("key_max_amt", 20000);
        this.H = getIntent().getStringExtra("key_receiver_nickname");
        this.I = getIntent().getStringExtra("key_photo_url");
        String stringExtra = getIntent().getStringExtra("key_notice_item");
        if (!x8.K0(stringExtra)) {
            fl4 fl4Var = new fl4();
            try {
                fl4Var.parseFrom(dg4.a.a(stringExtra));
                this.f90792J = fl4Var;
            } catch (Exception e16) {
                m2.n("MicroMsg.QrRewardGrantUI", e16, "", new Object[0]);
            }
        }
        m2.j("MicroMsg.QrRewardGrantUI", "amtType: %s, channel: %s, maxAmt: %s", Integer.valueOf(this.f90804s), Integer.valueOf(this.f90811z), Integer.valueOf(this.G));
        initView();
        this.f90802q.setBannerData(this.f90792J);
        com.tencent.mm.wallet_core.b.a().getClass();
        this.mKindaEnable = true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        removeSceneEndListener(1336);
        this.K.dead();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (!(n1Var instanceof fp1.g)) {
            return true;
        }
        fp1.g gVar = (fp1.g) n1Var;
        gVar.N(new i(this, gVar));
        gVar.M(new f(this, gVar));
        if (!gVar.f232563h) {
            return true;
        }
        m2.e("MicroMsg.QrRewardGrantUI", "net error: %s", gVar);
        if (!this.mKindaEnable) {
            return true;
        }
        hideLoading();
        return true;
    }
}
