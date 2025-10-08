package com.tencent.mm.plugin.honey_pay.ui;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import ay2.m;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.compatible.util.Exif;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.wallet_core.ui.d7;
import com.tencent.mm.plugin.wallet_core.utils.WcPayTextApppearanceSpan;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.pluginsdk.ui.span.w0;
import com.tencent.mm.pluginsdk.ui.span.x;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.mm.wallet_core.ui.WcPayBannerView;
import com.tencent.mm.wallet_core.ui.r1;
import dy2.h;
import ey2.i1;
import ey2.j1;
import ey2.k1;
import ey2.l1;
import ey2.m1;
import java.io.IOException;
import java.util.HashSet;
import nt0.w1;
import rt.z;
import w90.e;
import wq4.gn3;
import wq4.ln3;
import wq4.s45;
import x90.u;

/* loaded from: classes4.dex */
public class HoneyPayReceiveCardUI extends HoneyPayBaseUI {
    public static final /* synthetic */ int F = 0;
    public String A;
    public int D;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f133897g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f133898h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f133899i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f133900m;

    /* renamed from: n, reason: collision with root package name */
    public Button f133901n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f133902o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f133903p;

    /* renamed from: q, reason: collision with root package name */
    public TextView f133904q;

    /* renamed from: r, reason: collision with root package name */
    public TextView f133905r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f133906s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f133907t;

    /* renamed from: u, reason: collision with root package name */
    public LinearLayout f133908u;

    /* renamed from: v, reason: collision with root package name */
    public CheckBox f133909v;

    /* renamed from: w, reason: collision with root package name */
    public TextView f133910w;

    /* renamed from: x, reason: collision with root package name */
    public ImageView f133911x;

    /* renamed from: y, reason: collision with root package name */
    public CdnImageView f133912y;

    /* renamed from: z, reason: collision with root package name */
    public WcPayBannerView f133913z;
    public String B = "";
    public boolean C = false;
    public final x E = new j1(this);

    public final void M6(s45 s45Var) throws Throwable {
        N6(s45Var);
        ln3 ln3Var = s45Var.f409597f;
        if (ln3Var != null) {
            setMMTitle(ln3Var.f404267p);
        }
        this.f133913z.setBannerData(s45Var.f409601m);
        this.f133913z.setBgColor(getResources().getColor(R.color.f35367a7));
        this.f133913z.setTextColor(getResources().getColor(R.color.f35393an));
    }

    public final void N6(s45 s45Var) throws Throwable {
        ln3 ln3Var = s45Var.f409597f;
        if (ln3Var == null) {
            return;
        }
        this.f133902o.setText(ln3Var.f404271t);
        TextView textView = this.f133904q;
        x90.x xVar = (x90.x) n0.c(x90.x.class);
        AppCompatActivity context = getContext();
        String str = ln3Var.f404268q;
        float textSize = this.f133904q.getTextSize();
        ((e) xVar).getClass();
        textView.setText(a0.j(context, str, textSize));
        TextView textView2 = this.f133904q;
        x90.x xVar2 = (x90.x) n0.c(x90.x.class);
        AppCompatActivity context2 = getContext();
        String str2 = ln3Var.f404268q;
        float textSize2 = this.f133904q.getTextSize();
        ((e) xVar2).getClass();
        textView2.setText(a0.j(context2, str2, textSize2));
        SpannableString spannableString = new SpannableString(getString(R.string.fxf) + " " + r1.m(ln3Var.f404260f / 100));
        WcPayTextApppearanceSpan wcPayTextApppearanceSpan = new WcPayTextApppearanceSpan(null, 0, -1, null, null);
        wcPayTextApppearanceSpan.f170811d = r1.H(this, 4);
        spannableString.setSpan(wcPayTextApppearanceSpan, getString(R.string.fxf).length(), spannableString.length(), 18);
        this.f133905r.setText(spannableString);
        Bundle bundle = new Bundle();
        bundle.putBoolean("click_help", true);
        this.f133906s.setText(((e) ((x90.x) n0.c(x90.x.class))).Pa(getContext(), ln3Var.f404270s, (int) this.f133906s.getTextSize(), 1, bundle));
        this.f133906s.setClickable(true);
        this.f133906s.setOnTouchListener(new w0(this));
        if (x8.K0(s45Var.f409598g)) {
            this.f133900m.setVisibility(8);
        } else {
            d7 d7Var = new d7(7, new m1(this, s45Var), true);
            SpannableString spannableString2 = new SpannableString(s45Var.f409598g);
            spannableString2.setSpan(d7Var, 0, spannableString2.length(), 18);
            r1.d(this.f133900m);
            this.f133900m.setText(spannableString2);
            this.f133900m.setOnTouchListener(new w0(this));
            this.f133900m.setClickable(true);
        }
        String string = getString(R.string.fxq, r1.h(ln3Var.f404259e, 10), ln3Var.f404267p);
        TextView textView3 = this.f133899i;
        x90.x xVar3 = (x90.x) n0.c(x90.x.class);
        Context context3 = this.f133899i.getContext();
        float textSize3 = this.f133899i.getTextSize();
        ((e) xVar3).getClass();
        textView3.setText(a0.j(context3, string, textSize3));
        ((w) ((z) n0.c(z.class))).ma(this.f133897g, ln3Var.f404259e, 0.06f);
        r1.v0(this.f133898h, ln3Var.f404259e, 10);
        r1.v0(this.f133907t, ln3Var.f404259e, 10);
        int i16 = ln3Var.f404272u;
        if (i16 == 1) {
            this.f133903p.setText(R.string.fwv);
        } else if (i16 == 2) {
            this.f133903p.setText(R.string.fxg);
        } else {
            TextView textView4 = this.f133903p;
            x90.x xVar4 = (x90.x) n0.c(x90.x.class);
            String strK = r1.K(w1.m(), 16);
            float textSize4 = this.f133903p.getTextSize();
            ((e) xVar4).getClass();
            textView4.setText(a0.j(this, strK, textSize4));
        }
        if (x8.K0(ln3Var.f404269r)) {
            this.f133912y.setImageResource(h.d(ln3Var.f404272u));
        } else {
            this.f133912y.b(ln3Var.f404269r, 0, 0, h.d(ln3Var.f404272u));
        }
        if (!s45Var.f409602n) {
            this.C = false;
            this.f133908u.setVisibility(8);
            return;
        }
        this.C = true;
        g0.INSTANCE.c(24522, 2, 1);
        this.f133908u.setVisibility(0);
        gn3 gn3Var = s45Var.f409603o;
        String str3 = gn3Var.f400094d;
        String str4 = gn3Var.f400095e;
        String str5 = gn3Var.f400096f;
        if (x8.K0(str3)) {
            return;
        }
        gn3 gn3Var2 = s45Var.f409603o;
        this.B = gn3Var2.f400095e;
        StringBuilder sb6 = new StringBuilder(gn3Var2.f400094d);
        int length = sb6.length();
        sb6.append(s45Var.f409603o.f400095e);
        this.f133910w.setText(sb6.toString());
        if (x8.K0(s45Var.f409603o.f400095e)) {
            return;
        }
        r1.y0(this.f133910w, sb6.toString(), length, sb6.length(), new com.tencent.mm.wallet_core.ui.a0((com.tencent.mm.wallet_core.ui.z) new i1(this, s45Var), true), this);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bjv;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f133897g = (ImageView) findViewById(R.id.h4o);
        this.f133898h = (TextView) findViewById(R.id.h4t);
        TextView textView = (TextView) findViewById(R.id.f41739h51);
        this.f133903p = textView;
        r1.d(textView);
        this.f133899i = (TextView) findViewById(R.id.h4u);
        this.f133907t = (TextView) findViewById(R.id.h4x);
        this.f133900m = (TextView) findViewById(R.id.h4p);
        Button button = (Button) findViewById(R.id.h4y);
        this.f133901n = button;
        oj.o0(button.getPaint(), 0.8f);
        this.f133902o = (TextView) findViewById(R.id.h4z);
        this.f133904q = (TextView) findViewById(R.id.f41740h52);
        this.f133905r = (TextView) findViewById(R.id.h4r);
        this.f133906s = (TextView) findViewById(R.id.h4q);
        this.f133912y = (CdnImageView) findViewById(R.id.h4w);
        this.f133913z = (WcPayBannerView) findViewById(R.id.pga);
        this.f133908u = (LinearLayout) findViewById(R.id.h4m);
        this.f133909v = (CheckBox) findViewById(R.id.h4l);
        this.f133910w = (TextView) findViewById(R.id.h4n);
        this.f133911x = (ImageView) findViewById(R.id.h4s);
        this.f133901n.setOnClickListener(new k1(this));
        if (oj.C()) {
            this.f133911x.setImageResource(R.raw.honey_pay_bank_logo_dm);
            this.f133901n.setTextColor(getResources().getColor(R.color.BW_100_Alpha_0_8));
            this.f133909v.setBackgroundResource(R.drawable.agk);
        } else {
            this.f133911x.setImageResource(R.raw.honey_pay_bank_logo);
            this.f133901n.setTextColor(getResources().getColor(R.color.f35367a7));
            this.f133909v.setBackgroundResource(R.drawable.agj);
        }
    }

    @Override // com.tencent.mm.plugin.honey_pay.ui.HoneyPayBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        this.f133795f = R.color.aaw;
        super.onCreate(bundle);
        ((e) ((u) n0.c(u.class))).aa(this.E);
        addSceneEndListener(2613);
        addSceneEndListener(Exif.PARSE_EXIF_ERROR_NO_EXIF);
        this.A = getIntent().getStringExtra("key_card_no");
        this.D = getIntent().getIntExtra("key_scene", 0);
        initView();
        int i16 = this.D;
        String str = this.f133794e;
        if (i16 != 1) {
            m2.j(str, "qry user detail", null);
            m mVar = new m(this.A);
            mVar.N(this);
            doSceneProgress(mVar, true);
            return;
        }
        s45 s45Var = new s45();
        try {
            s45Var.parseFrom(getIntent().getByteArrayExtra("key_qry_response"));
            M6(s45Var);
        } catch (IOException e16) {
            m2.n(str, e16, "", new Object[0]);
            m2.j(str, "qry user detail", null);
            m mVar2 = new m(this.A);
            mVar2.N(this);
            doSceneProgress(mVar2, true);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((e) ((u) n0.c(u.class))).ma(this.E);
        removeSceneEndListener(2613);
        removeSceneEndListener(Exif.PARSE_EXIF_ERROR_NO_EXIF);
        if (this.C) {
            g0.INSTANCE.c(24522, 2, 3);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) throws Throwable {
        if (n1Var instanceof m) {
            m mVar = (m) n1Var;
            if (mVar.f200674i || mVar.f200675m) {
                return true;
            }
            N6(mVar.f10326r);
            return true;
        }
        if (!(n1Var instanceof ay2.e)) {
            return true;
        }
        ay2.e eVar = (ay2.e) n1Var;
        eVar.R(new l1(this, eVar));
        if (eVar.f200675m) {
            if (eVar.f10316r.f412315f != null) {
                m2.j(this.f133794e, "do real name", null);
                Bundle bundle = new Bundle();
                bundle.putString("realname_verify_process_jump_activity", ".ui.HoneyPayReceiveCardUI");
                h.i(this, bundle, eVar.f10316r.f412315f, false);
            }
            g0.INSTANCE.B(875L, 5L, 1L);
        }
        if (!eVar.f200674i) {
            return true;
        }
        g0.INSTANCE.B(875L, 5L, 1L);
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(ey2.n1.class);
    }
}
