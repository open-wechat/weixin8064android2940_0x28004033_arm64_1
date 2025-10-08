package com.tencent.mm.plugin.luckymoney.ui;

import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.emoji.view.BaseEmojiView;
import com.tencent.mm.plugin.gif.MMAnimateView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;

@tw4.a(3)
/* loaded from: classes10.dex */
public class LuckyMoneyNewYearReceiveUI extends LuckyMoneyBaseUI {
    public static final /* synthetic */ int R = 0;
    public ImageView B;
    public ImageView C;
    public MMAnimateView D;
    public ImageView E;
    public View F;
    public BaseEmojiView G;
    public String I;
    public com.tencent.mm.storage.i8 K;
    public int L;
    public boolean M;
    public IEmojiInfo N;
    public String P;
    public final com.tencent.mm.feature.emoji.api.q5 Q;

    /* renamed from: h, reason: collision with root package name */
    public String f137642h;

    /* renamed from: i, reason: collision with root package name */
    public View f137643i;

    /* renamed from: m, reason: collision with root package name */
    public LuckyMoneyAutoScrollView f137644m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f137645n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f137646o;

    /* renamed from: p, reason: collision with root package name */
    public ImageView f137647p;

    /* renamed from: q, reason: collision with root package name */
    public TextView f137648q;

    /* renamed from: r, reason: collision with root package name */
    public LinearLayout f137649r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f137650s;

    /* renamed from: t, reason: collision with root package name */
    public ImageView f137651t;

    /* renamed from: u, reason: collision with root package name */
    public LinearLayout f137652u;

    /* renamed from: v, reason: collision with root package name */
    public LinearLayout f137653v;

    /* renamed from: w, reason: collision with root package name */
    public MMAnimateView f137654w;

    /* renamed from: x, reason: collision with root package name */
    public TextView f137655x;

    /* renamed from: y, reason: collision with root package name */
    public LinearLayout f137656y;

    /* renamed from: z, reason: collision with root package name */
    public TextView f137657z;
    public com.tencent.mm.ui.widget.dialog.r3 A = null;
    public int H = 0;

    /* renamed from: J, reason: collision with root package name */
    public String f137641J = "";

    public LuckyMoneyNewYearReceiveUI() {
        new com.tencent.mm.sdk.platformtools.q3();
        this.M = false;
        this.Q = new ne(this);
    }

    public final void M6(int i16) {
        StringBuilder sb6;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUI", "dealMessageInfo() localReceiveStatus:%s newStatus:%s", Integer.valueOf(this.L), Integer.valueOf(i16));
        com.tencent.mm.storage.i8 i8Var = this.K;
        if (i8Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUI", "dealMessageInfo() mEmojiInfo == null", null);
            return;
        }
        int i17 = this.L;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (i17 == i16) {
            return;
        }
        if (i17 == 2) {
            return;
        }
        try {
            StringBuilder sb7 = new StringBuilder(i8Var.j());
            StringBuilder sb8 = new StringBuilder();
            int iIndexOf = sb7.indexOf("<localreceivestatus>");
            if (iIndexOf <= 0 || iIndexOf >= sb7.length()) {
                int iIndexOf2 = sb7.indexOf("<emoji>");
                if (iIndexOf2 <= 0 || iIndexOf2 >= sb7.length()) {
                    int iIndexOf3 = sb7.indexOf("<wcpayinfo>");
                    sb8.append("<emoji><localreceivestatus>");
                    sb8.append(i16);
                    sb8.append("</localreceivestatus></emoji>");
                    StringBuilder sb9 = new StringBuilder(sb7.substring(0, iIndexOf3));
                    String strTrim = sb7.substring(iIndexOf3).trim();
                    sb9.append((CharSequence) sb8);
                    sb9.append(strTrim);
                    sb6 = sb9;
                } else {
                    sb8.append("<localreceivestatus>");
                    sb8.append(i16);
                    sb8.append("</localreceivestatus>");
                    int i18 = iIndexOf2 + 7;
                    sb6 = new StringBuilder(sb7.substring(0, i18));
                    String strTrim2 = sb7.substring(i18).trim();
                    sb6.append((CharSequence) sb8);
                    sb6.append(strTrim2);
                }
            } else {
                sb6 = new StringBuilder(sb7.substring(0, iIndexOf + 20));
                String strSubstring = sb7.substring(iIndexOf + 21);
                sb6.append(i16);
                sb6.append(strSubstring);
            }
            this.K.g1(sb6.toString());
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().sb(this.K.getMsgId(), this.K);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUI", "dealMessageInfo() success msgXml:%s", sb6);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUI", "dealMessageInfo() Exception:%s", e16.getMessage());
        }
    }

    public final void N6(int i16, int i17, String str, String str2, String str3) {
        doSceneProgress(new com.tencent.mm.plugin.luckymoney.model.s5(i16, i17, str, str2, com.tencent.mm.plugin.luckymoney.model.z4.l(), nt0.w1.m(), getIntent().getStringExtra("key_username"), "v1.0", str3), false);
    }

    public final void O6(boolean z16) {
        if (!z16) {
            this.f137656y.setVisibility(0);
            this.f137656y.setOnClickListener(new me(this));
            this.f137657z.setText(getString(R.string.gnf));
        } else {
            this.f137656y.setVisibility(0);
            ((RelativeLayout.LayoutParams) this.f137656y.getLayoutParams()).addRule(3, R.id.j4h);
            this.f137657z.setText(getString(R.string.gng));
            this.f137656y.setOnClickListener(new we(this));
        }
    }

    public final void P6() {
        this.f137655x.setVisibility(8);
        IEmojiInfo iEmojiInfoAa = ((com.tencent.mm.feature.emoji.r1) ((com.tencent.mm.feature.emoji.api.g6) bv4.n0.c(com.tencent.mm.feature.emoji.api.g6.class))).aa(this.f137641J);
        this.N = iEmojiInfoAa;
        if (iEmojiInfoAa == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUI", "showExpression() mEmojiInfo == null ", null);
            return;
        }
        if (com.tencent.mm.vfs.w6.l(iEmojiInfoAa.X0()) > 0 || this.N.k() || this.N.N1()) {
            this.G.setVisibility(0);
            this.G.setEmojiInfo(this.N);
            return;
        }
        this.G.setVisibility(8);
        this.f137653v.setVisibility(0);
        this.f137654w.setImageResource(R.raw.lucky_money_newyear_creat_loading);
        ((com.tencent.mm.feature.emoji.b0) ((com.tencent.mm.feature.emoji.api.s5) bv4.n0.c(com.tencent.mm.feature.emoji.api.s5.class))).Ia(this.Q);
        ((com.tencent.mm.feature.emoji.b0) ((com.tencent.mm.feature.emoji.api.s5) bv4.n0.c(com.tencent.mm.feature.emoji.api.s5.class))).Ca(this.N);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.buu;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setActionbarColor(-839716110);
        this.f137643i = findViewById(R.id.j4i);
        this.f137644m = (LuckyMoneyAutoScrollView) findViewById(R.id.j4e);
        this.f137645n = (TextView) findViewById(R.id.f42153iy4);
        this.f137646o = (TextView) findViewById(R.id.j4p);
        this.f137647p = (ImageView) findViewById(R.id.j4f);
        this.f137649r = (LinearLayout) findViewById(R.id.j4n);
        this.f137650s = (TextView) findViewById(R.id.j4l);
        this.f137651t = (ImageView) findViewById(R.id.j4m);
        this.f137648q = (TextView) findViewById(R.id.j4o);
        this.f137652u = (LinearLayout) findViewById(R.id.j4k);
        this.D = (MMAnimateView) findViewById(R.id.kpp);
        this.E = (ImageView) findViewById(R.id.j3p);
        this.F = findViewById(R.id.j3m);
        this.G = (BaseEmojiView) findViewById(R.id.j3f);
        this.f137655x = (TextView) findViewById(R.id.f42186j42);
        this.f137653v = (LinearLayout) findViewById(R.id.j3r);
        this.f137654w = (MMAnimateView) findViewById(R.id.f42089im5);
        this.f137656y = (LinearLayout) findViewById(R.id.iyp);
        this.f137657z = (TextView) findViewById(R.id.iyq);
        this.f137655x.setOnClickListener(new oe(this));
        ImageView imageView = (ImageView) findViewById(R.id.j46);
        this.B = imageView;
        imageView.setOnClickListener(new pe(this));
        ImageView imageView2 = (ImageView) findViewById(R.id.f42189j45);
        this.C = imageView2;
        imageView2.setOnClickListener(new qe(this));
        setContentViewVisibility(8);
        this.A = tw4.e1.P(getContext(), null, getString(R.string.ggc), true, true, new re(this));
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.I = getIntent().getStringExtra("key_username");
        this.f137641J = getIntent().getStringExtra("key_emoji_md5");
        this.K = sn0.g0.ch(this.I, getIntent().getLongExtra("key_msgid", 0L));
        this.L = getIntent().getIntExtra("key_msg_newyear_localreceivestatus", 0);
        this.P = getIntent().getStringExtra("key_native_url");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUI", "emojiMd5:" + this.f137641J, null);
        String str = this.P;
        if (str == null) {
            str = "";
        }
        Uri uri = Uri.parse(str);
        try {
            this.f137642h = uri.getQueryParameter("sendid");
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUI", "onCreate() Exception:%s", e16.getMessage());
        }
        initView();
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f137642h)) {
            finish();
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LuckyMoneyNewYearReceiveUI", "sendid null & finish", null);
            return;
        }
        doSceneProgress(new com.tencent.mm.plugin.luckymoney.model.y5(1, com.tencent.mm.sdk.platformtools.x8.O(uri.getQueryParameter("channelid"), 1), this.f137642h, this.P, 1, "v1.0", ""), false);
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.A;
        if (r3Var != null) {
            r3Var.show();
        }
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.A;
        if (r3Var != null && r3Var.isShowing()) {
            this.A.dismiss();
        }
        ((com.tencent.mm.feature.emoji.b0) ((com.tencent.mm.feature.emoji.api.s5) bv4.n0.c(com.tencent.mm.feature.emoji.api.s5.class))).Ia(null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.M) {
            finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        int i18;
        com.tencent.mm.plugin.luckymoney.model.y5 y5Var;
        int i19;
        int i26;
        int i27;
        int i28;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUI", "onSceneEnd() errType:" + i16 + " errCode:" + i17 + " errMsg:" + str + " netsceneType:" + n1Var.getType(), null);
        if (!(n1Var instanceof com.tencent.mm.plugin.luckymoney.model.y5)) {
            if (!(n1Var instanceof com.tencent.mm.plugin.luckymoney.model.s5)) {
                return false;
            }
            com.tencent.mm.ui.widget.dialog.r3 r3Var = this.A;
            if (r3Var != null && r3Var.isShowing()) {
                this.A.dismiss();
            }
            if (i16 != 0 || i17 != 0) {
                if (i17 != 416) {
                    tw4.e1.F(this, TextUtils.isEmpty(str) ? getString(R.string.l0g) : str, null, false, new ve(this));
                    return true;
                }
                com.tencent.mm.ui.widget.dialog.r3 r3Var2 = this.A;
                if (r3Var2 != null && r3Var2.isShowing()) {
                    this.A.dismiss();
                }
                this.M = true;
                Bundle bundle = new Bundle();
                bundle.putString("realname_verify_process_jump_activity", ".ui.LuckyMoneyNewYearReceiveUI");
                bundle.putString("realname_verify_process_jump_plugin", "luckymoney");
                return com.tencent.mm.plugin.luckymoney.model.z4.d(this, i17, str, n1Var, bundle, true, null, null, 1004);
            }
            com.tencent.mm.plugin.luckymoney.model.s5 s5Var = (com.tencent.mm.plugin.luckymoney.model.s5) n1Var;
            if (com.tencent.mm.plugin.wallet_core.utils.k0.d(s5Var.f136893u)) {
                setContentViewVisibility(4);
                com.tencent.mm.plugin.wallet_core.utils.k0 k0Var = new com.tencent.mm.plugin.wallet_core.utils.k0(this);
                k0Var.f170877a = true;
                k0Var.b(s5Var.f136893u, new com.tencent.mm.plugin.wallet_core.utils.a0(k0Var));
                return true;
            }
            int i29 = s5Var.f136889q;
            this.H = i29;
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (!(i29 == 1)) {
                View view = this.F;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearReceiveUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearReceiveUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.E.setVisibility(0);
            }
            com.tencent.mm.plugin.luckymoney.model.z0 z0Var = s5Var.f136883h;
            this.f137650s.setText(z0Var.f137023f);
            String strO = com.tencent.mm.wallet_core.ui.r1.o(s5Var.f136883h.f137031q / 100.0d);
            this.f137644m.setContentDescription(strO);
            this.f137644m.setFinalText(strO);
            LuckyMoneyAutoScrollView luckyMoneyAutoScrollView = this.f137644m;
            luckyMoneyAutoScrollView.f137283y = new ue(this, s5Var);
            com.tencent.mm.sdk.platformtools.x3.h(new j(luckyMoneyAutoScrollView));
            if (z0Var.f137022e == 4 && !TextUtils.isEmpty(s5Var.f136883h.f137023f)) {
                this.f137651t.setVisibility(8);
            }
            O6(false);
            setContentViewVisibility(0);
            com.tencent.mm.plugin.luckymoney.model.z4.B(this.f137643i, null);
            M6(2);
            this.D.setImageResource(R.raw.lucky_money_newyear_particle);
            return true;
        }
        if (i16 != 0 || i17 != 0) {
            com.tencent.mm.ui.widget.dialog.r3 r3Var3 = this.A;
            if (r3Var3 != null && r3Var3.isShowing()) {
                this.A.dismiss();
            }
            return false;
        }
        com.tencent.mm.plugin.luckymoney.model.y5 y5Var2 = (com.tencent.mm.plugin.luckymoney.model.y5) n1Var;
        this.H = y5Var2.K;
        if (y5Var2.f137017x == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUI", "is Sender hb!", null);
            if (y5Var2.f137012s != 4) {
                this.f137652u.setVisibility(8);
            }
            com.tencent.mm.ui.widget.dialog.r3 r3Var4 = this.A;
            if (r3Var4 != null && r3Var4.isShowing()) {
                this.A.dismiss();
            }
            if (y5Var2.f137012s != 5) {
                String strO2 = com.tencent.mm.wallet_core.ui.r1.o(y5Var2.f137011r / 100.0d);
                this.f137644m.setContentDescription(strO2);
                this.f137644m.setFinalText(strO2);
                this.f137644m.a();
                com.tencent.mm.plugin.luckymoney.model.z4.E(getContext(), this.f137646o, y5Var2.f137016w);
                this.f137649r.setVisibility(8);
                this.f137652u.setVisibility(0);
                if (y5Var2.f137012s == 4) {
                    ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ga(this.f137647p, this.I);
                    M6(2);
                } else {
                    this.f137647p.setVisibility(8);
                }
                this.f137648q.setText(y5Var2.f137014u);
                this.f137648q.setTextSize(1, 16.0f);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f137652u.getLayoutParams();
                layoutParams.bottomMargin = is4.a.b(this, 82);
                this.f137652u.setLayoutParams(layoutParams);
                this.f137652u.invalidate();
                this.D.setImageResource(R.raw.lucky_money_newyear_particle);
            } else {
                View viewFindViewById = findViewById(R.id.j4g);
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearReceiveUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearReceiveUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ((TextView) findViewById(R.id.j4h)).setText(y5Var2.f137014u);
                ((TextView) findViewById(R.id.j4h)).setVisibility(0);
                ((TextView) findViewById(R.id.j4h)).setTextSize(24.0f);
                O6(true);
                M6(1);
            }
            setContentViewVisibility(0);
            com.tencent.mm.plugin.luckymoney.model.z4.B(this.f137643i, null);
            this.B.setVisibility(0);
            this.C.setVisibility(8);
            y5Var = y5Var2;
            i19 = 0;
            i18 = 5;
            i26 = 1;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUI", "is receiver hb!", null);
            if (!TextUtils.isEmpty(getIntent().getStringExtra("key_username"))) {
                ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ga(this.f137647p, getIntent().getStringExtra("key_username"));
            } else if (!TextUtils.isEmpty(y5Var2.f137010q)) {
                com.tencent.mm.plugin.luckymoney.model.z4.b(this.f137647p, y5Var2.f137010q, y5Var2.f137019z);
            }
            this.f137648q.setTextSize(1, 16.0f);
            com.tencent.mm.plugin.luckymoney.model.z4.E(getContext(), this.f137648q, y5Var2.f137008o + getString(R.string.f48266gm5));
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f137652u.getLayoutParams();
            layoutParams2.bottomMargin = is4.a.b(this, 30);
            this.f137652u.setLayoutParams(layoutParams2);
            this.f137652u.invalidate();
            this.f137652u.setVisibility(0);
            this.f137649r.setVisibility(8);
            if (y5Var2.f137013t != 0 || (i27 = y5Var2.f137012s) == 4 || i27 == 5 || i27 == 1) {
                i18 = 5;
                y5Var = y5Var2;
                i19 = 0;
                com.tencent.mm.ui.widget.dialog.r3 r3Var5 = this.A;
                if (r3Var5 != null && r3Var5.isShowing()) {
                    this.A.dismiss();
                }
                if (y5Var.f137012s != 5) {
                    String strO3 = com.tencent.mm.wallet_core.ui.r1.o(y5Var.f137011r / 100.0d);
                    this.f137644m.setContentDescription(strO3);
                    this.f137644m.setFinalText(strO3);
                    this.f137644m.a();
                    com.tencent.mm.plugin.luckymoney.model.z4.E(getContext(), this.f137646o, y5Var.f137016w);
                    M6(2);
                    this.D.setImageResource(R.raw.lucky_money_newyear_particle);
                    O6(false);
                } else {
                    this.f137656y.setVisibility(8);
                    View viewFindViewById2 = findViewById(R.id.j4g);
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal3 = je0.c.f279565a;
                    arrayList3.add(8);
                    Collections.reverse(arrayList3);
                    ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearReceiveUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearReceiveUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    ((TextView) findViewById(R.id.j4h)).setText(y5Var.f137014u);
                    ((TextView) findViewById(R.id.j4h)).setVisibility(0);
                    ((TextView) findViewById(R.id.j4h)).setTextSize(24.0f);
                    M6(1);
                }
                setContentViewVisibility(0);
                com.tencent.mm.plugin.luckymoney.model.z4.B(this.f137643i, null);
            } else {
                if ("0".equals(y5Var2.C)) {
                    com.tencent.mm.plugin.luckymoney.model.e4 e4Var = this.f137284e;
                    String str2 = y5Var2.D;
                    String str3 = y5Var2.E;
                    String str4 = y5Var2.F;
                    String str5 = y5Var2.G;
                    se seVar = new se(this, y5Var2);
                    qf4.q qVar = new qf4.q();
                    qVar.f336548e = new WeakReference(this);
                    qVar.f336549f = new WeakReference(e4Var);
                    WeakReference weakReference = qVar.f336548e;
                    if (weakReference == null || weakReference.get() == null) {
                        i18 = 5;
                        y5Var = y5Var2;
                        i28 = 0;
                    } else {
                        qVar.f336547d = seVar;
                        String str6 = str2 + str3;
                        com.tencent.mm.plugin.wallet_core.ui.b4 b4Var = new com.tencent.mm.plugin.wallet_core.ui.b4(this);
                        b4Var.f170114d = new qf4.g(qVar, 1005, str4, this);
                        ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
                        SpannableString spannableStringI = com.tencent.mm.pluginsdk.ui.span.a0.i(this, str6);
                        SpannableString spannableString = new SpannableString(spannableStringI);
                        spannableString.setSpan(b4Var, spannableStringI.length() - str3.length(), spannableStringI.length(), 33);
                        TextView textView = new TextView(this);
                        textView.setText(spannableString);
                        textView.setTextSize(0, is4.a.h(this, R.dimen.f36665h2));
                        textView.setTextColor(getResources().getColorStateList(R.color.a0c));
                        textView.setMovementMethod(LinkMovementMethod.getInstance());
                        com.tencent.mm.wallet_core.ui.r1.t0(0, 1, com.tencent.mm.sdk.platformtools.x8.i1(), 1005);
                        i18 = 5;
                        y5Var = y5Var2;
                        i28 = 0;
                        qVar.f336550g = tw4.e1.q(this, "", textView, str5, getString(R.string.f46319sg), new qf4.h(qVar, 1005), new qf4.i(qVar, 1005));
                    }
                } else {
                    i18 = 5;
                    y5Var = y5Var2;
                    i28 = 0;
                    N6(y5Var.f137004h, y5Var.f137005i, y5Var.f137006m, y5Var.f137007n, y5Var.P);
                }
                i19 = i28;
            }
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) this.f137649r.getLayoutParams();
            layoutParams3.topMargin = getResources().getDimensionPixelOffset(R.dimen.a5_);
            this.f137649r.setLayoutParams(layoutParams3);
            this.f137649r.invalidate();
            i26 = 1;
            this.f137650s.setTextSize(1, 12.0f);
            this.B.setVisibility(8);
            this.C.setVisibility(i19);
        }
        int i36 = y5Var.f137012s;
        boolean z17 = (i36 == i18 || i36 == i26) ? i19 : 1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUI", "receiveScene.hbStatus is " + y5Var.f137012s + ", isValidStatus is " + z17, null);
        int i37 = this.H;
        boolean z18 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        int i38 = ((i37 == 1 ? 1 : i19) == 0 || com.tencent.mm.sdk.platformtools.x8.K0(this.f137641J)) ? i19 : 1;
        if (i38 == 0 || z17 == 0) {
            View view2 = this.F;
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view2, arrayList4.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearReceiveUI", "updateView", "(Lcom/tencent/mm/plugin/luckymoney/model/NetSceneReceiveLuckyMoney;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList4.get(i19)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearReceiveUI", "updateView", "(Lcom/tencent/mm/plugin/luckymoney/model/NetSceneReceiveLuckyMoney;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.E.setVisibility(i19);
        } else {
            View view3 = this.F;
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal5 = je0.c.f279565a;
            arrayList5.add(Integer.valueOf(i19));
            Collections.reverse(arrayList5);
            ie0.a.d(view3, arrayList5.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearReceiveUI", "updateView", "(Lcom/tencent/mm/plugin/luckymoney/model/NetSceneReceiveLuckyMoney;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList5.get(i19)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearReceiveUI", "updateView", "(Lcom/tencent/mm/plugin/luckymoney/model/NetSceneReceiveLuckyMoney;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.E.setVisibility(8);
            P6();
        }
        if (i38 == 0 || z17 == 0) {
            this.f137646o.setTextSize(1, 21.0f);
            this.f137645n.setTextSize(1, 18.0f);
            this.f137644m.c(getResources().getDimensionPixelOffset(R.dimen.a59), getResources().getDimensionPixelOffset(R.dimen.a57));
            this.f137644m.invalidate();
            return true;
        }
        this.f137646o.setTextSize(1, 21.0f);
        this.f137645n.setTextSize(1, 15.0f);
        this.f137644m.c(getResources().getDimensionPixelOffset(R.dimen.a58), getResources().getDimensionPixelOffset(R.dimen.a56));
        LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) this.f137644m.getLayoutParams();
        layoutParams4.topMargin = getResources().getDimensionPixelOffset(R.dimen.f37360a50);
        this.f137644m.setLayoutParams(layoutParams4);
        this.f137644m.invalidate();
        return true;
    }
}
