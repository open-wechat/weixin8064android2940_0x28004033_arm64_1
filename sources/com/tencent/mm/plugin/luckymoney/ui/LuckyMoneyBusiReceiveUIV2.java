package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.id_verify.util.RealnameGuideHelper;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.em3;
import wq4.fm3;

@tw4.a(3)
@p55.d(0)
/* loaded from: classes10.dex */
public class LuckyMoneyBusiReceiveUIV2 extends LuckyMoneyBaseUI {
    public static final String I = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.l0g);
    public long A;
    public com.tencent.mm.plugin.luckymoney.model.f5 D;
    public ImageView E;
    public TextView F;
    public int G;
    public ImageView H;

    /* renamed from: h, reason: collision with root package name */
    public View f137333h;

    /* renamed from: i, reason: collision with root package name */
    public ViewGroup f137334i;

    /* renamed from: m, reason: collision with root package name */
    public LinearLayout f137335m;

    /* renamed from: n, reason: collision with root package name */
    public View f137336n;

    /* renamed from: o, reason: collision with root package name */
    public ImageView f137337o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f137338p;

    /* renamed from: q, reason: collision with root package name */
    public TextView f137339q;

    /* renamed from: r, reason: collision with root package name */
    public TextView f137340r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f137341s;

    /* renamed from: t, reason: collision with root package name */
    public Button f137342t;

    /* renamed from: u, reason: collision with root package name */
    public WeImageView f137343u;

    /* renamed from: v, reason: collision with root package name */
    public ImageView f137344v;

    /* renamed from: x, reason: collision with root package name */
    public String f137346x;

    /* renamed from: z, reason: collision with root package name */
    public int f137348z;

    /* renamed from: w, reason: collision with root package name */
    public String f137345w = null;

    /* renamed from: y, reason: collision with root package name */
    public String f137347y = null;
    public int B = 0;
    public int C = 0;

    public final void M6() throws Throwable {
        boolean z16;
        int i16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBusiReceiveUIV2", "do receive hb", null);
        O6();
        com.tencent.mm.plugin.luckymoney.model.f5 f5Var = this.D;
        if (f5Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyBusiReceiveUIV2", "ReceiveScene == null", null);
            N6(0, "");
            return;
        }
        if (f5Var.f136637r == 2) {
            doSceneProgress(new com.tencent.mm.plugin.luckymoney.model.i5(this.f137347y, 11, 0, this.f137345w, "v1.0"), false);
            return;
        }
        com.tencent.mm.plugin.luckymoney.model.z4.u(this.f137337o, f5Var.f136633n, null, true);
        com.tencent.mm.plugin.luckymoney.model.z4.E(getContext(), this.f137338p, this.D.f136635p);
        com.tencent.mm.plugin.luckymoney.model.f5 f5Var2 = this.D;
        if (f5Var2.f136637r == 1 || (i16 = f5Var2.f136636q) == 4 || i16 == 5 || i16 == 1) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11701, 11, 0, 0, 0, 3);
            this.f137342t.setVisibility(8);
            this.f137344v.setVisibility(8);
            if (com.tencent.mm.sdk.platformtools.x8.K0(this.D.f136638s)) {
                this.f137340r.setVisibility(8);
            } else {
                this.f137340r.setText(this.D.f136638s);
                this.f137340r.setVisibility(0);
                this.f137340r.setSingleLine(false);
            }
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f137336n.getLayoutParams();
            layoutParams.bottomMargin = com.tencent.mm.sdk.platformtools.j.d(getContext(), 30.0f);
            this.f137336n.setLayoutParams(layoutParams);
            z16 = true;
        } else {
            if (!com.tencent.mm.sdk.platformtools.x8.K0(f5Var2.f136638s)) {
                this.f137339q.setText(this.D.f136638s);
                this.f137339q.setVisibility(0);
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(this.D.f136634o)) {
                com.tencent.mm.plugin.luckymoney.model.z4.E(getContext(), this.f137340r, this.D.f136634o);
                this.f137340r.setVisibility(0);
                this.f137339q.setVisibility(8);
            }
            this.f137342t.setOnClickListener(new x0(this));
            z16 = false;
        }
        if (nt0.w1.s().equals(this.f137346x) || (this.B == 1 && z16)) {
            if (this.B == 1) {
                this.f137341s.setText(R.string.f48250gk1);
            }
            View view = this.f137336n;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUIV2", "doReceiveHB", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUIV2", "doReceiveHB", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f137336n.setOnClickListener(new y0(this));
        } else {
            View view2 = this.f137336n;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUIV2", "doReceiveHB", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUIV2", "doReceiveHB", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        String stringExtra = getIntent().getStringExtra("key_receive_envelope_url");
        String stringExtra2 = getIntent().getStringExtra("key_receive_envelope_md5");
        String stringExtra3 = getIntent().getStringExtra("key_receive_envelope_widget_url");
        String stringExtra4 = getIntent().getStringExtra("key_receive_envelope_widget_md5");
        if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f137335m.getLayoutParams();
            layoutParams2.topMargin = com.tencent.mm.sdk.platformtools.j.d(getContext(), 118.0f);
            this.f137335m.setLayoutParams(layoutParams2);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBusiReceiveUIV2", "has envelopeUrl", null);
            em3 em3Var = new em3();
            fm3 fm3Var = new fm3();
            em3Var.f398299g = fm3Var;
            fm3Var.f399169f = stringExtra;
            fm3Var.f399172i = stringExtra2;
            fm3Var.f399175o = stringExtra3;
            fm3Var.f399176p = stringExtra4;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBusiReceiveUIV2", "render envelope", null);
            ((com.tencent.mm.plugin.luckymoney.model.r2) ((i13.f) bv4.n0.c(i13.f.class))).Fa(this.E, em3Var, null, 0, 0, 0);
            this.E.setVisibility(0);
            if (this.G == 2) {
                this.F.setVisibility(0);
            } else {
                this.F.setVisibility(8);
            }
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) this.f137335m.getLayoutParams();
            layoutParams3.topMargin = com.tencent.mm.sdk.platformtools.j.d(getContext(), 88.0f);
            this.f137335m.setLayoutParams(layoutParams3);
            com.tencent.mm.plugin.luckymoney.model.z4.D(this.f137340r);
            com.tencent.mm.plugin.luckymoney.model.z4.D(this.f137339q);
            com.tencent.mm.plugin.luckymoney.model.z4.D(this.f137338p);
            fm3 fm3Var2 = em3Var.f398299g;
            i13.h.a(2, fm3Var2 != null ? fm3Var2.f399169f : "");
            if (com.tencent.mm.sdk.platformtools.x8.K0(em3Var.f398299g.f399175o) || com.tencent.mm.sdk.platformtools.x8.K0(em3Var.f398299g.f399176p)) {
                this.H.setVisibility(8);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f137343u.getLayoutParams();
                if (marginLayoutParams != null) {
                    marginLayoutParams.topMargin = is4.a.b(getContext(), 24);
                    this.f137343u.setLayoutParams(marginLayoutParams);
                }
            } else {
                this.H.post(new z0(this));
                ((com.tencent.mm.plugin.luckymoney.model.r2) ((i13.f) bv4.n0.c(i13.f.class))).Ia(this.H, em3Var, null, 0, 0);
                this.H.setVisibility(0);
                com.tencent.mm.plugin.luckymoney.model.z4.A(this.H);
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f137343u.getLayoutParams();
                if (marginLayoutParams2 != null) {
                    marginLayoutParams2.topMargin = 0;
                    this.f137343u.setLayoutParams(marginLayoutParams2);
                }
            }
        }
        if (com.tencent.mm.ui.oj.C()) {
            this.f137334i.setBackgroundResource(R.color.BW_0_Alpha_0_8);
            com.tencent.mm.ui.oj.m0(this, getResources().getColor(R.color.BW_0_Alpha_0_8));
        } else {
            this.f137334i.setBackgroundResource(R.color.f36183x8);
            com.tencent.mm.ui.oj.m0(this, getResources().getColor(R.color.f36183x8));
        }
        View contentView = getContentView();
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(contentView, arrayList3.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUIV2", "setActivityBg", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        contentView.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(contentView, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUIV2", "setActivityBg", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.f137333h;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(view3, arrayList4.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUIV2", "doReceiveHB", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUIV2", "doReceiveHB", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        com.tencent.mm.plugin.luckymoney.model.z4.A(this.f137333h);
    }

    public final void N6(int i16, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBusiReceiveUIV2", "finishByResult resultCode: %d  errMsg:%s", Integer.valueOf(i16), str);
        Intent intent = new Intent();
        intent.putExtra("key_result_errmsg", str);
        setResult(i16, intent);
        finish();
    }

    public final void O6() {
        Button button = this.f137342t;
        if (button == null) {
            return;
        }
        xc3.r.INSTANCE.yb(button.getId());
        String strN = com.tencent.mm.sdk.platformtools.k2.n(com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0), com.tencent.mm.sdk.platformtools.a3.f181960a);
        if (strN == null || strN.length() <= 0 || !(strN.equals("zh_CN") || strN.equals("zh_TW") || strN.equals("zh_HK"))) {
            this.f137342t.setBackgroundResource(R.drawable.amv);
            this.f137342t.setText(R.string.gmm);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bv6;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f137333h = findViewById(R.id.j69);
        this.f137334i = (ViewGroup) findViewById(R.id.j66);
        this.f137335m = (LinearLayout) findViewById(R.id.j6u);
        this.f137337o = (ImageView) findViewById(R.id.j67);
        this.f137338p = (TextView) findViewById(R.id.j68);
        this.f137339q = (TextView) findViewById(R.id.j6_);
        this.f137340r = (TextView) findViewById(R.id.j6c);
        this.f137341s = (TextView) findViewById(R.id.j6d);
        this.f137336n = findViewById(R.id.j6e);
        this.f137342t = (Button) findViewById(R.id.j6g);
        this.f137344v = (ImageView) findViewById(R.id.j6h);
        WeImageView weImageView = (WeImageView) findViewById(R.id.j6f);
        this.f137343u = weImageView;
        weImageView.setEnableColorFilter(false);
        this.f137343u.setImageResource(R.drawable.alt);
        this.f137343u.setOnClickListener(new s0(this));
        this.E = (ImageView) findViewById(R.id.j5v);
        this.F = (TextView) findViewById(R.id.j6i);
        this.H = (ImageView) findViewById(R.id.j5z);
        this.f137339q.setLines(2);
        androidx.core.widget.a0.c(this.f137339q, 1);
        View contentView = getContentView();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(contentView, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUIV2", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        contentView.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(contentView, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUIV2", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        fixStatusbar(true);
        this.f137285f = false;
        overridePendingTransition(0, 0);
        setTheme(R.style.f49921m2);
        super.onCreate(bundle);
        setActionbarColor(getResources().getColor(R.color.a9e));
        this.f137345w = getIntent().getStringExtra("key_native_url");
        this.A = getIntent().getLongExtra("key_msgid", 0L);
        this.f137348z = getIntent().getIntExtra("key_way", 5);
        this.C = getIntent().getIntExtra("key_static_from_scene", 0);
        this.f137346x = getIntent().getStringExtra("key_username");
        this.f137347y = getIntent().getStringExtra("key_sendid");
        this.B = getIntent().getIntExtra("key_type", 0);
        this.G = getIntent().getIntExtra("key_material_flag", 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBusiReceiveUIV2", "mSendId\uff1a%s, nativeurl\uff1a%s  mWay\uff1a%s mSenderName\uff1a%s", this.f137347y, this.f137345w, Integer.valueOf(this.f137348z), this.f137346x);
        String stringExtra = getIntent().getStringExtra("key_lucky_money_busi_receive_resp");
        if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyBusiReceiveUIV2", "respStr is null", null);
            N6(0, "");
        } else {
            try {
                this.D = com.tencent.mm.plugin.luckymoney.model.t4.c(new JSONObject(stringExtra));
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyBusiReceiveUIV2", "parse failed :%s", e16.toString());
                N6(0, "");
            }
            com.tencent.mm.plugin.luckymoney.model.f5 f5Var = this.D;
            f5Var.f136630h = this.f137345w;
            f5Var.f136632m = this.f137348z;
            f5Var.f136631i = this.f137347y;
        }
        initView();
        M6();
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) throws Throwable {
        if (intent == null || !intent.hasExtra("key_is_realname_verify_process")) {
            return;
        }
        if (intent.getIntExtra("realname_verify_process_ret", 0) == -1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBusiReceiveUIV2", "new intent from realname verify process\uff1asucc", null);
            M6();
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBusiReceiveUIV2", "new intent from realname verify process\uff1acancel", null);
            N6(-1, "");
        }
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        String str2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBusiReceiveUIV2", "onsceneend, errtype: %s, errcode: %s, errMsg: %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        boolean z16 = n1Var instanceof com.tencent.mm.plugin.luckymoney.model.f5;
        String str3 = I;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBusiReceiveUIV2", "do receive hb resp", null);
            str2 = str3;
        } else {
            str2 = str3;
            if (n1Var instanceof com.tencent.mm.plugin.luckymoney.model.e5) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBusiReceiveUIV2", "do open hb resp", null);
                this.f137342t.setVisibility(0);
                com.tencent.mm.plugin.luckymoney.model.z4.H(this.f137344v);
                this.f137342t.setClickable(true);
                O6();
                if (i16 != 0 || i17 != 0) {
                    if (i17 != 416) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyBusiReceiveUIV2", "do open hb fail", Integer.valueOf(i16), Integer.valueOf(i17));
                        tw4.e1.S(this, !com.tencent.mm.sdk.platformtools.x8.K0(str) ? str : str2);
                        N6(2, !com.tencent.mm.sdk.platformtools.x8.K0(str) ? str : str2);
                        return true;
                    }
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyBusiReceiveUIV2", "go to real name", null);
                    Bundle bundle = new Bundle();
                    bundle.putString("realname_verify_process_jump_activity", ".pay.ui.WalletPayUPayUI");
                    bundle.putString("realname_verify_process_jump_plugin", "wallet_payu");
                    this.f137342t.setBackgroundResource(R.drawable.c3t);
                    return com.tencent.mm.plugin.luckymoney.model.z4.d(this, i17, str, n1Var, bundle, false, new v0(this), new w0(this), 1005);
                }
                uo.a(getContext(), R.string.f48248gj5);
                com.tencent.mm.plugin.luckymoney.model.e5 e5Var = (com.tencent.mm.plugin.luckymoney.model.e5) n1Var;
                rf4.k1 k1Var = new rf4.k1();
                k1Var.field_mNativeUrl = this.f137345w;
                com.tencent.mm.plugin.luckymoney.model.z0 z0Var = e5Var.f136597t;
                k1Var.field_hbType = z0Var.f137021d;
                k1Var.field_receiveAmount = z0Var.f137031q;
                k1Var.field_receiveTime = System.currentTimeMillis();
                com.tencent.mm.plugin.luckymoney.model.z0 z0Var2 = e5Var.f136597t;
                k1Var.field_hbStatus = z0Var2.f137022e;
                k1Var.field_receiveStatus = z0Var2.A;
                if (k1Var.field_receiveAmount > 0) {
                    ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ba().replace(k1Var);
                }
                if (com.tencent.mm.plugin.wallet_core.utils.k0.d(e5Var.f136599v)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBusiReceiveUIV2", "should intercept", null);
                    setContentViewVisibility(8);
                    new com.tencent.mm.plugin.wallet_core.utils.k0(this).b(e5Var.f136599v, new t0(this));
                    return true;
                }
                if (e5Var.f136590m == 2) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBusiReceiveUIV2", "go luckymoney detail - open", null);
                    Intent intent = getIntent();
                    if (intent == null) {
                        intent = new Intent();
                    }
                    intent.setClass(getContext(), LuckyMoneyBeforeDetailUI.class);
                    intent.putExtra("key_lucky_money_can_received", true);
                    i13.g.b(this.f137347y, e5Var.f136597t);
                    intent.putExtra("key_jump_from", 2);
                    intent.putExtra("key_native_url", this.f137345w);
                    intent.putExtra("key_sendid", e5Var.f136588h);
                    intent.putExtra("key_static_from_scene", this.C);
                    intent.putExtra("key_hb_kind", 2);
                    if (((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("PlayCoinSound", 0) > 0) {
                        intent.putExtra("play_sound", true);
                    }
                    RealnameGuideHelper realnameGuideHelper = e5Var.f136598u;
                    if (realnameGuideHelper != null) {
                        intent.putExtra("key_realname_guide_helper", realnameGuideHelper);
                    }
                    intent.putExtra("key_username", this.f137346x);
                    intent.putExtra("key_from_username", getIntent().getStringExtra("key_from_username"));
                    intent.putExtra("key_msgid", this.A);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11701, 12, 0, 0, 0, 1);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent);
                    Collections.reverse(arrayList);
                    ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUIV2", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    startActivity((Intent) arrayList.get(0));
                    ie0.a.f(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUIV2", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    N6(-1, "");
                    return true;
                }
                this.f137342t.setBackgroundResource(R.drawable.caz);
                this.f137342t.setText(R.string.gmj);
                this.f137342t.setOnClickListener(null);
                this.f137342t.setVisibility(8);
                this.f137344v.setVisibility(8);
                if (com.tencent.mm.sdk.platformtools.x8.K0(e5Var.f136597t.L)) {
                    this.f137339q.setVisibility(8);
                } else {
                    this.f137339q.setText(e5Var.f136597t.L);
                    this.f137339q.setVisibility(0);
                }
                this.f137340r.setText(e5Var.f136597t.f137023f);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f137336n.getLayoutParams();
                layoutParams.bottomMargin = com.tencent.mm.sdk.platformtools.j.d(getContext(), 30.0f);
                this.f137336n.setLayoutParams(layoutParams);
                if (!nt0.w1.s().equals(this.f137346x) && this.B != 1) {
                    View view = this.f137336n;
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUIV2", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUIV2", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    return true;
                }
                View view2 = this.f137336n;
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUIV2", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUIV2", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.f137336n.setOnClickListener(new u0(this, e5Var));
                return true;
            }
            if (n1Var instanceof com.tencent.mm.plugin.luckymoney.model.i5) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBusiReceiveUIV2", "do detail hb resp", null);
                if (i16 != 0 || i17 != 0) {
                    tw4.e1.S(this, !com.tencent.mm.sdk.platformtools.x8.K0(str) ? str : str2);
                    N6(2, !com.tencent.mm.sdk.platformtools.x8.K0(str) ? str : str2);
                    return true;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBusiReceiveUIV2", "go luckymoney detail - detail", null);
                com.tencent.mm.plugin.luckymoney.model.i5 i5Var = (com.tencent.mm.plugin.luckymoney.model.i5) n1Var;
                i13.g.b(this.f137347y, i5Var.f136698h);
                Intent intent2 = getIntent();
                if (intent2 == null) {
                    intent2 = new Intent();
                }
                intent2.setClass(getContext(), LuckyMoneyBeforeDetailUI.class);
                intent2.putExtra("key_lucky_money_can_received", true);
                intent2.putExtra("key_jump_from", 2);
                intent2.putExtra("key_native_url", this.f137345w);
                intent2.putExtra("key_sendid", this.f137347y);
                intent2.putExtra("key_anim_slide", true);
                intent2.putExtra("key_username", this.f137346x);
                String stringExtra = getIntent().getStringExtra("key_from_username");
                com.tencent.mm.plugin.luckymoney.model.z0 z0Var3 = i5Var.f136698h;
                if (z0Var3 != null && !com.tencent.mm.sdk.platformtools.x8.K0(z0Var3.Q)) {
                    stringExtra = i5Var.f136698h.Q;
                }
                intent2.putExtra("key_from_username", stringExtra);
                intent2.putExtra("key_way", this.f137348z);
                intent2.putExtra("key_msgid", this.A);
                intent2.putExtra("key_static_from_scene", this.C);
                intent2.putExtra("key_hb_kind", 2);
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(intent2);
                Collections.reverse(arrayList4);
                ie0.a.d(this, arrayList4.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUIV2", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                startActivity((Intent) arrayList4.get(0));
                ie0.a.f(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUIV2", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                N6(-1, "");
                return true;
            }
        }
        if (i16 == 0 && i17 == 0) {
            return false;
        }
        tw4.e1.S(this, !com.tencent.mm.sdk.platformtools.x8.K0(str) ? str : str2);
        N6(2, !com.tencent.mm.sdk.platformtools.x8.K0(str) ? str : str2);
        return false;
    }
}
