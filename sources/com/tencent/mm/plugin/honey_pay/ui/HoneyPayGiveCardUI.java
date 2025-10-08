package com.tencent.mm.plugin.honey_pay.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.wallet_core.ui.d7;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.pluginsdk.ui.span.w0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.wallet_core.model.c2;
import com.tencent.mm.wallet_core.ui.WcPayBannerView;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import com.tencent.mm.wallet_core.ui.r1;
import com.tenpay.android.wechat.TenpaySecureEditText;
import dy2.h;
import ey2.c0;
import ey2.d0;
import ey2.e0;
import ey2.f0;
import ey2.g0;
import ey2.h0;
import ey2.i0;
import ey2.j0;
import ey2.k0;
import ey2.n0;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.HashSet;
import rt.z;
import w90.e;
import wq4.fl4;
import x90.x;

/* loaded from: classes10.dex */
public class HoneyPayGiveCardUI extends HoneyPayBaseUI {
    public int A;
    public fl4 B;
    public String C;

    /* renamed from: g, reason: collision with root package name */
    public ScrollView f133849g;

    /* renamed from: h, reason: collision with root package name */
    public WalletFormView f133850h;

    /* renamed from: i, reason: collision with root package name */
    public ImageView f133851i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f133852m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f133853n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f133854o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f133855p;

    /* renamed from: q, reason: collision with root package name */
    public TextView f133856q;

    /* renamed from: r, reason: collision with root package name */
    public CdnImageView f133857r;

    /* renamed from: s, reason: collision with root package name */
    public MMEditText f133858s;

    /* renamed from: t, reason: collision with root package name */
    public WcPayBannerView f133859t;

    /* renamed from: u, reason: collision with root package name */
    public long f133860u = 100000;

    /* renamed from: v, reason: collision with root package name */
    public long f133861v = 0;

    /* renamed from: w, reason: collision with root package name */
    public String f133862w;

    /* renamed from: x, reason: collision with root package name */
    public String f133863x;

    /* renamed from: y, reason: collision with root package name */
    public String f133864y;

    /* renamed from: z, reason: collision with root package name */
    public String f133865z;

    public static boolean M6(HoneyPayGiveCardUI honeyPayGiveCardUI) {
        if (x8.K0(honeyPayGiveCardUI.f133850h.getText())) {
            honeyPayGiveCardUI.N6(false);
            honeyPayGiveCardUI.O6(false);
            honeyPayGiveCardUI.f133854o.setEnabled(false);
            return false;
        }
        int iK0 = r1.k0(honeyPayGiveCardUI.f133850h.getText(), "100");
        long j16 = iK0;
        if (j16 < honeyPayGiveCardUI.f133861v) {
            honeyPayGiveCardUI.O6(true);
            honeyPayGiveCardUI.f133854o.setEnabled(false);
            return false;
        }
        if (j16 > honeyPayGiveCardUI.f133860u) {
            honeyPayGiveCardUI.N6(true);
            honeyPayGiveCardUI.f133854o.setEnabled(false);
            return false;
        }
        if (iK0 == 0) {
            honeyPayGiveCardUI.f133854o.setEnabled(false);
            return false;
        }
        honeyPayGiveCardUI.N6(false);
        honeyPayGiveCardUI.O6(false);
        honeyPayGiveCardUI.f133854o.setEnabled(true);
        return true;
    }

    public final void N6(boolean z16) {
        if (!z16 || this.f133853n.isShown()) {
            if (z16 || !this.f133853n.isShown()) {
                return;
            }
            this.f133853n.startAnimation(AnimationUtils.loadAnimation(this, R.anim.f34681cs));
            this.f133853n.setVisibility(8);
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(c2.b());
        sb6.append(r1.i("" + this.f133860u, "100", 2, RoundingMode.HALF_UP).toString());
        String string = sb6.toString();
        if (x8.K0(this.C)) {
            this.f133853n.setText(getString(R.string.fx9, string));
        } else {
            this.f133853n.setText(this.C);
        }
        this.f133853n.startAnimation(AnimationUtils.loadAnimation(this, R.anim.f34661c8));
        this.f133853n.setVisibility(0);
        TextView textView = (TextView) ((n0) component(n0.class)).findViewById(R.id.h3v);
        textView.announceForAccessibility(textView.getText());
    }

    public final void O6(boolean z16) {
        if (!z16 || this.f133853n.isShown()) {
            if (z16 || !this.f133853n.isShown()) {
                return;
            }
            this.f133853n.startAnimation(AnimationUtils.loadAnimation(this, R.anim.f34681cs));
            this.f133853n.setVisibility(8);
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(c2.b());
        sb6.append(r1.j("" + this.f133861v, "100", 2, RoundingMode.HALF_UP));
        this.f133853n.setText(getString(R.string.fxc, sb6.toString()));
        this.f133853n.startAnimation(AnimationUtils.loadAnimation(this, R.anim.f34661c8));
        this.f133853n.setVisibility(0);
        TextView textView = (TextView) ((n0) component(n0.class)).findViewById(R.id.h3v);
        textView.announceForAccessibility(textView.getText());
    }

    public final void P6() {
        this.f133856q.setVisibility(0);
        this.f133858s.setVisibility(8);
        this.f133858s.setText(this.f133864y);
        this.f133858s.setSelection(this.f133864y.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String string = getString(R.string.fxe);
        x xVar = (x) bv4.n0.c(x.class);
        AppCompatActivity context = getContext();
        String str = this.f133864y;
        float textSize = this.f133856q.getTextSize();
        ((e) xVar).getClass();
        SpannableString spannableStringJ = a0.j(context, str, textSize);
        spannableStringBuilder.append((CharSequence) spannableStringJ);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) string);
        spannableStringBuilder.setSpan(new d7(1, new k0(this)), spannableStringJ.length() + 1, spannableStringBuilder.length(), 34);
        this.f133856q.setText(spannableStringBuilder);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bjq;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Throwable {
        this.f133849g = (ScrollView) findViewById(R.id.h3u);
        this.f133850h = (WalletFormView) findViewById(R.id.h3s);
        this.f133852m = (TextView) findViewById(R.id.h3n);
        this.f133853n = (TextView) findViewById(R.id.h3v);
        this.f133851i = (ImageView) findViewById(R.id.h3l);
        this.f133854o = (TextView) findViewById(R.id.h3o);
        this.f133855p = (TextView) findViewById(R.id.h3p);
        this.f133856q = (TextView) findViewById(R.id.h3x);
        this.f133858s = (MMEditText) findViewById(R.id.h3w);
        this.f133859t = (WcPayBannerView) findViewById(R.id.pga);
        ((w) ((z) bv4.n0.c(z.class))).ma(this.f133851i, this.f133863x, 0.06f);
        String strH = r1.h(this.f133863x, 10);
        if (!x8.K0(this.f133862w)) {
            strH = String.format("%s(%s)", strH, this.f133862w);
        }
        TextView textView = this.f133852m;
        x xVar = (x) bv4.n0.c(x.class);
        AppCompatActivity context = getContext();
        float textSize = this.f133852m.getTextSize();
        ((e) xVar).getClass();
        textView.setText(a0.j(context, strH, textSize));
        TenpaySecureEditText tenpaySecureEditText = this.f133850h.f200804h;
        if (tenpaySecureEditText != null) {
            tenpaySecureEditText.setPadding(0, 0, 0, 0);
        }
        this.f133850h.getTitleTv().setText(c2.b());
        this.f133850h.b(new c0(this));
        this.f133850h.setOnClickListener(new d0(this));
        this.f133855p.setOnClickListener(new e0(this));
        this.f133854o.setClickable(true);
        this.f133854o.setOnClickListener(new f0(this));
        this.f133856q.setClickable(true);
        this.f133856q.setOnTouchListener(new w0(this));
        this.f133858s.setOnEditorActionListener(new g0(this));
        this.f133858s.setOnFocusChangeListener(new h0(this));
        P6();
        setTenpayKBStateListener(new i0(this));
        setEditFocusListener(this.f133850h, 2, false);
        this.f133850h.postDelayed(new j0(this), 100L);
        this.f133857r = (CdnImageView) findViewById(R.id.h3t);
        if (x8.K0(this.f133865z)) {
            this.f133857r.setImageResource(h.d(this.A));
        } else {
            this.f133857r.b(this.f133865z, 0, 0, h.d(this.A));
        }
        this.f133859t.setBannerData(this.B);
        this.f133859t.setBgColor(getResources().getColor(R.color.f35367a7));
        this.f133859t.setTextColor(getResources().getColor(R.color.aaw));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.plugin.honey_pay.ui.HoneyPayBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        this.f133795f = R.color.f36064tm;
        super.onCreate(bundle);
        getWindow().setBackgroundDrawableResource(R.color.aaw);
        setActionbarColor(getResources().getColor(R.color.f35332c));
        this.f133860u = getIntent().getLongExtra("key_max_credit_line", 0L);
        this.C = getIntent().getStringExtra("key_over_max_limit_warning");
        this.f133861v = getIntent().getLongExtra("key_min_credit_line", 0L);
        this.f133862w = getIntent().getStringExtra("key_true_name");
        this.f133863x = getIntent().getStringExtra("key_username");
        this.f133864y = getIntent().getStringExtra("key_wishing");
        this.f133865z = getIntent().getStringExtra("key_icon_url");
        this.A = getIntent().getIntExtra("key_cardtype", 0);
        String stringExtra = getIntent().getStringExtra("key_notice_item");
        boolean zK0 = x8.K0(stringExtra);
        String str = this.f133794e;
        if (!zK0) {
            try {
                fl4 fl4Var = new fl4();
                fl4Var.parseFrom(Base64.decode(stringExtra, 2));
                this.B = fl4Var;
            } catch (IOException e16) {
                m2.n(str, e16, "", new Object[0]);
            }
        }
        if (this.A == 0) {
            m2.s(str, "error card type!!", null);
            finish();
        }
        initView();
        setMMTitle(R.string.fwz);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        return false;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(n0.class);
    }
}
