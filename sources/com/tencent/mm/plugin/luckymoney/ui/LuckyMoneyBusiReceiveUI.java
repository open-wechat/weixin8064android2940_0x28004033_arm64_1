package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.animation.TranslateAnimation;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.id_verify.util.RealnameGuideHelper;
import com.tencent.mm.plugin.wallet_payu.pay.ui.WalletPayUPayUI;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

@tw4.a(3)
@p55.d(0)
/* loaded from: classes10.dex */
public class LuckyMoneyBusiReceiveUI extends LuckyMoneyBaseUI {
    public static final /* synthetic */ int K = 0;
    public CheckBox A;
    public int E;
    public com.tencent.mm.plugin.luckymoney.model.f5 H;
    public RealnameGuideHelper I;

    /* renamed from: h, reason: collision with root package name */
    public ImageView f137317h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f137318i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f137319m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f137320n;

    /* renamed from: o, reason: collision with root package name */
    public Button f137321o;

    /* renamed from: p, reason: collision with root package name */
    public ImageView f137322p;

    /* renamed from: q, reason: collision with root package name */
    public ImageView f137323q;

    /* renamed from: r, reason: collision with root package name */
    public View f137324r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f137325s;

    /* renamed from: t, reason: collision with root package name */
    public View f137326t;

    /* renamed from: u, reason: collision with root package name */
    public ImageView f137327u;

    /* renamed from: v, reason: collision with root package name */
    public TextView f137328v;

    /* renamed from: w, reason: collision with root package name */
    public View f137329w;

    /* renamed from: x, reason: collision with root package name */
    public TextView f137330x;

    /* renamed from: y, reason: collision with root package name */
    public Button f137331y;

    /* renamed from: z, reason: collision with root package name */
    public TextView f137332z;
    public com.tencent.mm.ui.widget.dialog.r3 B = null;
    public String C = null;
    public String D = null;
    public int F = 0;
    public int G = 0;

    /* renamed from: J, reason: collision with root package name */
    public boolean f137316J = false;

    public void M6() {
        this.B = tw4.e1.P(getContext(), null, getString(R.string.ggc), true, true, new h0(this));
        int i16 = this.E;
        if (i16 == 3) {
            doSceneProgress(new com.tencent.mm.plugin.luckymoney.model.d5(getIntent().getStringExtra("appId"), getIntent().getStringExtra("timeStamp"), getIntent().getStringExtra("nonceStr"), getIntent().getStringExtra("packageExt"), getIntent().getStringExtra("signtype"), getIntent().getStringExtra("paySignature"), getIntent().getStringExtra("url"), 3), false);
        } else if (i16 == 4) {
            doSceneProgress(new com.tencent.mm.plugin.luckymoney.model.d5(getIntent().getStringExtra("appId"), getIntent().getStringExtra("timeStamp"), getIntent().getStringExtra("nonceStr"), getIntent().getStringExtra("packageExt"), getIntent().getStringExtra("signtype"), getIntent().getStringExtra("paySignature"), 4, getIntent().getStringExtra("key_wxapi_sign"), getIntent().getStringExtra("key_wxapi_package_name")), false);
        } else {
            try {
                String str = this.C;
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                if (str == null) {
                    str = "";
                }
                this.D = Uri.parse(str).getQueryParameter("sendid");
            } catch (Exception unused) {
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(this.D)) {
                finish();
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LuckyMoneyBusiReceiveUI", "sendid null & finish", null);
            } else {
                doSceneProgress(new com.tencent.mm.plugin.luckymoney.model.f5(this.D, this.C, this.E, getIntent().getStringExtra("packageExt")), false);
            }
        }
        N6(0, "");
    }

    public final void N6(int i16, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBusiReceiveUI", "markResult resultCode:%d errMsg:%s", Integer.valueOf(i16), str);
        Intent intent = new Intent();
        intent.putExtra("key_result_errmsg", str);
        setResult(i16, intent);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        if (this.f137316J) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBusiReceiveUI", "finish from normalBusiLuckyMoney", null);
            overridePendingTransition(R.anim.f34749eq, 0);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f45279bu3;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f137326t = findViewById(R.id.iy_);
        this.f137317h = (ImageView) findViewById(R.id.iyd);
        this.f137318i = (TextView) findViewById(R.id.iye);
        this.f137320n = (TextView) findViewById(R.id.iya);
        this.f137319m = (TextView) findViewById(R.id.iyi);
        this.f137321o = (Button) findViewById(R.id.iyb);
        this.f137322p = (ImageView) findViewById(R.id.j6h);
        this.f137323q = (ImageView) findViewById(R.id.iyl);
        this.f137324r = findViewById(R.id.iy9);
        this.f137325s = (TextView) findViewById(R.id.iy8);
        this.f137327u = (ImageView) findViewById(R.id.iym);
        this.f137328v = (TextView) findViewById(R.id.iyk);
        this.f137329w = findViewById(R.id.iyf);
        this.f137330x = (TextView) findViewById(R.id.iyg);
        this.f137331y = (Button) findViewById(R.id.iyn);
        this.f137332z = (TextView) findViewById(R.id.iyc);
        this.A = (CheckBox) findViewById(R.id.iyo);
        this.f137323q.setOnClickListener(new i0(this));
        setContentViewVisibility(8);
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 != 1) {
            if (i16 == 2) {
                N6(i17, intent != null ? intent.getStringExtra("key_result_errmsg") : "");
                finish();
            }
        } else if (i17 == -1 && intent != null) {
            String stringExtra = intent.getStringExtra("Select_Conv_User");
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11701, 12, 0, 0, 0, 3, stringExtra);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
                doSceneProgress(new com.tencent.mm.plugin.luckymoney.model.a6(stringExtra, this.D, 1, "v1.0"));
            }
        }
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.C = getIntent().getStringExtra("key_native_url");
        this.E = getIntent().getIntExtra("key_way", 5);
        this.G = getIntent().getIntExtra("key_static_from_scene", 0);
        StringBuilder sb6 = new StringBuilder("nativeurl=");
        String str = this.C;
        if (str == null) {
            str = "";
        }
        sb6.append(str);
        sb6.append(", mWay=");
        sb6.append(this.E);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBusiReceiveUI", sb6.toString(), null);
        M6();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11701, 10, 0, 0, 0, 1);
        initView();
        addSceneEndListener(980);
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.B;
        if (r3Var != null && r3Var.isShowing()) {
            this.B.dismiss();
        }
        removeSceneEndListener(980);
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        if (intent == null || !intent.hasExtra("key_is_realname_verify_process")) {
            return;
        }
        if (intent.getIntExtra("realname_verify_process_ret", 0) == -1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBusiReceiveUI", "new intent from realname verify process succ", null);
            M6();
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBusiReceiveUI", "new intent from realname verify process cancel", null);
            N6(-1, "");
            finish();
        }
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) throws ClassNotFoundException {
        boolean z16;
        com.tencent.mm.plugin.luckymoney.model.d0 d0Var;
        com.tencent.mm.plugin.luckymoney.model.d0 d0Var2;
        int i18;
        com.tencent.mm.plugin.luckymoney.model.d0 d0Var3;
        if (n1Var instanceof com.tencent.mm.plugin.luckymoney.model.f5) {
            if (i16 == 0 && i17 == 0) {
                this.H = (com.tencent.mm.plugin.luckymoney.model.f5) n1Var;
                rf4.k1 k1Var = new rf4.k1();
                k1Var.field_mNativeUrl = this.C;
                com.tencent.mm.plugin.luckymoney.model.f5 f5Var = this.H;
                k1Var.field_hbType = f5Var.f136644y;
                k1Var.field_hbStatus = f5Var.f136636q;
                k1Var.field_receiveStatus = f5Var.f136637r;
                ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ba().replace(k1Var);
                com.tencent.mm.plugin.luckymoney.model.f5 f5Var2 = this.H;
                this.D = f5Var2.f136631i;
                this.F = f5Var2.f136644y;
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var.c(13050, Integer.valueOf(this.G), 1, this.H.f136642w);
                if (com.tencent.mm.plugin.luckymoney.model.z4.v() && (d0Var3 = this.H.B) != null && d0Var3.f136554d != 1) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBusiReceiveUI", "is not atomic luckymoney, go to LuckyMoneyBusiReceiveUIV2", null);
                    this.f137316J = true;
                    Intent intent = getIntent();
                    if (intent == null) {
                        intent = new Intent();
                    }
                    intent.putExtra("key_sendid", this.D);
                    intent.putExtra("key_type", this.F);
                    intent.putExtra("key_lucky_money_busi_receive_resp", this.H.f136645z);
                    intent.setClass(getContext(), WalletPayUPayUI.class);
                    startActivityForResult(intent, 2);
                    setContentViewVisibility(8);
                    return true;
                }
                this.f137316J = false;
                if (this.H.f136637r == 2) {
                    N6(-1, "");
                    doSceneProgress(new com.tencent.mm.plugin.luckymoney.model.i5(this.D, 11, 0, this.C, "v1.0"), false);
                } else {
                    com.tencent.mm.ui.widget.dialog.r3 r3Var = this.B;
                    if (r3Var != null && r3Var.isShowing()) {
                        this.B.hide();
                    }
                    com.tencent.mm.plugin.luckymoney.model.z4.u(this.f137317h, this.H.f136633n, null, true);
                    com.tencent.mm.plugin.luckymoney.model.z4.E(getContext(), this.f137318i, this.H.f136635p);
                    com.tencent.mm.plugin.luckymoney.model.z4.u(this.f137327u, this.H.f136639t, null, false);
                    com.tencent.mm.plugin.luckymoney.model.f5 f5Var3 = this.H;
                    if (f5Var3.f136637r == 1 || (i18 = f5Var3.f136636q) == 4 || i18 == 5 || i18 == 1) {
                        g0Var.c(11701, 11, 0, 0, 0, 3);
                        this.f137319m.setVisibility(4);
                        this.f137320n.setText(this.H.f136638s);
                        this.f137321o.setVisibility(8);
                        this.f137322p.setVisibility(8);
                        if (this.F == 1) {
                            this.f137328v.setOnClickListener(new k0(this));
                            this.f137328v.setVisibility(0);
                        } else {
                            this.f137328v.setVisibility(8);
                        }
                    } else {
                        if (!com.tencent.mm.sdk.platformtools.x8.K0(f5Var3.f136642w)) {
                            com.tencent.mm.plugin.luckymoney.model.f5 f5Var4 = this.H;
                            String str2 = f5Var4.f136642w;
                            if (f5Var4.f136643x == 1) {
                                this.A.setVisibility(8);
                            } else {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBusiReceiveUI", "show checkbox for " + this.H.f136642w, null);
                                if (this.H.f136640u == 1) {
                                    this.A.setChecked(true);
                                } else {
                                    this.A.setChecked(false);
                                }
                                this.A.setText(this.H.f136641v);
                            }
                        }
                        this.f137321o.setOnClickListener(new j0(this));
                        if (com.tencent.mm.sdk.platformtools.x8.K0(this.H.f136638s)) {
                            this.f137319m.setVisibility(8);
                        } else {
                            this.f137319m.setText(this.H.f136638s);
                        }
                        if (com.tencent.mm.sdk.platformtools.x8.K0(this.H.f136634o)) {
                            this.f137320n.setVisibility(8);
                        } else {
                            this.f137320n.setText(this.H.f136634o);
                        }
                    }
                    com.tencent.mm.plugin.luckymoney.model.z4.B(this.f137326t, null);
                    View contentView = getContentView();
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(contentView, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    contentView.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(contentView, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                return true;
            }
        } else if (n1Var instanceof com.tencent.mm.plugin.luckymoney.model.e5) {
            this.f137321o.setVisibility(0);
            com.tencent.mm.plugin.luckymoney.model.z4.H(this.f137322p);
            if (i16 == 0 && i17 == 0) {
                N6(-1, "");
                com.tencent.mm.plugin.luckymoney.model.e5 e5Var = (com.tencent.mm.plugin.luckymoney.model.e5) n1Var;
                rf4.k1 k1Var2 = new rf4.k1();
                k1Var2.field_mNativeUrl = this.C;
                com.tencent.mm.plugin.luckymoney.model.z0 z0Var = e5Var.f136597t;
                k1Var2.field_hbType = z0Var.f137021d;
                k1Var2.field_receiveAmount = z0Var.f137031q;
                k1Var2.field_receiveTime = System.currentTimeMillis();
                com.tencent.mm.plugin.luckymoney.model.z0 z0Var2 = e5Var.f136597t;
                k1Var2.field_hbStatus = z0Var2.f137022e;
                k1Var2.field_receiveStatus = z0Var2.A;
                if (k1Var2.field_receiveAmount > 0) {
                    ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ba().replace(k1Var2);
                }
                if (com.tencent.mm.plugin.wallet_core.utils.k0.d(e5Var.f136599v)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBusiReceiveUI", "should intercept", null);
                    setContentViewVisibility(8);
                    new com.tencent.mm.plugin.wallet_core.utils.k0(this).b(e5Var.f136599v, new l0(this));
                    return true;
                }
                if (e5Var.f136590m != 2) {
                    this.f137319m.setVisibility(4);
                    this.f137320n.setText(e5Var.f136591n);
                    this.f137321o.setVisibility(8);
                    this.f137322p.setVisibility(8);
                    if (this.F != 1) {
                        this.f137328v.setVisibility(8);
                        return true;
                    }
                    this.f137328v.setOnClickListener(new r0(this, e5Var));
                    this.f137328v.setVisibility(0);
                    return true;
                }
                if (e5Var.f136594q <= 1 || !((d0Var = e5Var.f136595r) == null || d0Var.f136554d == 1)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBusiReceiveUI", "can not atomic go detail", null);
                    Intent intent2 = new Intent();
                    intent2.putExtra("key_sendid", e5Var.f136588h);
                    intent2.putExtra("key_static_from_scene", this.G);
                    RealnameGuideHelper realnameGuideHelper = e5Var.f136598u;
                    if (realnameGuideHelper != null) {
                        intent2.putExtra("key_realname_guide_helper", realnameGuideHelper);
                    }
                    try {
                        intent2.putExtra("key_detail_info", e5Var.f136597t.toByteArray());
                        intent2.putExtra("key_jump_from", 2);
                    } catch (IOException e16) {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LuckyMoneyBusiReceiveUI", "luckyMoneyDetail.toByteArray() fail! " + e16.getLocalizedMessage(), null);
                    }
                    if (((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("PlayCoinSound", 0) > 0) {
                        z16 = true;
                        intent2.putExtra("play_sound", true);
                    } else {
                        z16 = true;
                    }
                    oq4.l.j(getContext(), "luckymoney", ".ui.LuckyMoneyBusiDetailUI", intent2, null);
                    finish();
                    return z16;
                }
                View viewFindViewById = findViewById(R.id.iyj);
                TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, -viewFindViewById.getHeight());
                translateAnimation.setDuration(400L);
                translateAnimation.setFillAfter(true);
                translateAnimation.setAnimationListener(new m0(this, viewFindViewById));
                viewFindViewById.startAnimation(translateAnimation);
                this.f137325s.setText(com.tencent.mm.wallet_core.ui.r1.o(e5Var.f136593p / 100.0d));
                this.f137318i.setText(e5Var.f136589i);
                this.f137319m.setVisibility(8);
                this.f137320n.setVisibility(8);
                View view = this.f137324r;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.f137321o.setVisibility(8);
                this.f137322p.setVisibility(8);
                this.f137331y.setText(!com.tencent.mm.sdk.platformtools.x8.K0(e5Var.f136596s) ? e5Var.f136596s : getString(R.string.gnx));
                this.f137332z.setVisibility(0);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11701, 12, 0, 0, 0, 1);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBusiReceiveUI", "totalNum:" + e5Var.f136594q, null);
                if (e5Var.f136594q > 1 || ((d0Var2 = e5Var.f136595r) != null && d0Var2.f136554d == 1)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBusiReceiveUI", "can atomic", null);
                    this.I = e5Var.f136598u;
                    this.f137331y.setOnClickListener(new p0(this, e5Var));
                } else {
                    this.f137331y.setOnClickListener(new q0(this));
                }
                this.f137331y.setVisibility(0);
                return true;
            }
            if (i17 == 416) {
                com.tencent.mm.ui.widget.dialog.r3 r3Var2 = this.B;
                if (r3Var2 != null && r3Var2.isShowing()) {
                    this.B.hide();
                }
                Bundle bundle = new Bundle();
                bundle.putString("realname_verify_process_jump_activity", ".ui.LuckyMoneyBusiReceiveUI");
                bundle.putString("realname_verify_process_jump_plugin", "luckymoney");
                this.f137321o.setBackgroundResource(R.drawable.c3t);
                return com.tencent.mm.plugin.luckymoney.model.z4.d(this, i17, str, n1Var, bundle, false, new f0(this), new g0(this), 1005);
            }
        } else {
            if (n1Var instanceof com.tencent.mm.plugin.luckymoney.model.a6) {
                if (i16 != 0 || i17 != 0) {
                    tw4.e1.S(this, str);
                    return true;
                }
                tw4.e1.S(this, getString(R.string.fw6));
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11701, 12, 0, 0, 0, 4);
                finish();
                return true;
            }
            if (n1Var instanceof com.tencent.mm.plugin.luckymoney.model.d5) {
                if (i16 == 0 && i17 == 0) {
                    doSceneProgress(new com.tencent.mm.plugin.luckymoney.model.f5(this.D, this.C, this.E, getIntent().getStringExtra("packageExt")));
                    return true;
                }
            } else if (n1Var instanceof com.tencent.mm.plugin.luckymoney.model.i5) {
                com.tencent.mm.ui.widget.dialog.r3 r3Var3 = this.B;
                if (r3Var3 != null && r3Var3.isShowing()) {
                    this.B.hide();
                }
                if (i16 == 0 && i17 == 0) {
                    com.tencent.mm.plugin.luckymoney.model.i5 i5Var = (com.tencent.mm.plugin.luckymoney.model.i5) n1Var;
                    Intent intent3 = new Intent();
                    intent3.setClass(getContext(), LuckyMoneyBusiDetailUI.class);
                    try {
                        intent3.putExtra("key_detail_info", i5Var.f136698h.toByteArray());
                        intent3.putExtra("key_jump_from", 2);
                    } catch (IOException e17) {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LuckyMoneyBusiReceiveUI", "luckyMoneyDetail.toByteArray() fail! " + e17.getLocalizedMessage(), null);
                    }
                    intent3.putExtra("key_native_url", this.C);
                    intent3.putExtra("key_sendid", this.D);
                    intent3.putExtra("key_static_from_scene", this.G);
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(intent3);
                    Collections.reverse(arrayList3);
                    ie0.a.d(this, arrayList3.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    startActivity((Intent) arrayList3.get(0));
                    ie0.a.f(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    finish();
                    return true;
                }
            }
        }
        if (i16 == 0 && i17 == 0) {
            return false;
        }
        N6(2, str);
        return false;
    }
}
