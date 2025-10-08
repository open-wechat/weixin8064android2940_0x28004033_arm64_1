package com.tencent.mm.plugin.collect.reward.ui;

import android.content.Intent;
import android.os.Bundle;
import android.util.Base64;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.MMGridView;
import com.tencent.mm.wallet_core.ui.WcPayBannerView;
import com.tencent.mm.wallet_core.ui.r1;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import wq4.fl4;

@tw4.a(2)
/* loaded from: classes10.dex */
public class QrRewardSelectMoneyUI extends QrRewardBaseUI {
    public String A;
    public String B;
    public String C;
    public String D;
    public String E;
    public fl4 F;

    /* renamed from: e, reason: collision with root package name */
    public List f90833e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public CdnImageView f90834f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f90835g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f90836h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f90837i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f90838m;

    /* renamed from: n, reason: collision with root package name */
    public MMGridView f90839n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f90840o;

    /* renamed from: p, reason: collision with root package name */
    public WcPayBannerView f90841p;

    /* renamed from: q, reason: collision with root package name */
    public k0 f90842q;

    /* renamed from: r, reason: collision with root package name */
    public String f90843r;

    /* renamed from: s, reason: collision with root package name */
    public int f90844s;

    /* renamed from: t, reason: collision with root package name */
    public String f90845t;

    /* renamed from: u, reason: collision with root package name */
    public String f90846u;

    /* renamed from: v, reason: collision with root package name */
    public String f90847v;

    /* renamed from: w, reason: collision with root package name */
    public int f90848w;

    /* renamed from: x, reason: collision with root package name */
    public String f90849x;

    /* renamed from: y, reason: collision with root package name */
    public String f90850y;

    /* renamed from: z, reason: collision with root package name */
    public String f90851z;

    public static void L6(QrRewardSelectMoneyUI qrRewardSelectMoneyUI, int i16, int i17) {
        qrRewardSelectMoneyUI.getClass();
        m2.j("MicroMsg.QrRewardSelectMoneyUI", "go to grant ui", null);
        Intent intent = new Intent(qrRewardSelectMoneyUI.getContext(), (Class<?>) QrRewardGrantUI.class);
        intent.putExtra("key_amt_type", i17);
        if (i17 == 1) {
            intent.putExtra("key_money_amt", i16);
        }
        intent.putExtra("key_rcvr_name", qrRewardSelectMoneyUI.f90846u);
        intent.putExtra("key_rcvr_true_name", qrRewardSelectMoneyUI.f90847v);
        intent.putExtra("key_rcvr_open_id", qrRewardSelectMoneyUI.f90849x);
        intent.putExtra("key_qrcode_desc", qrRewardSelectMoneyUI.f90850y);
        intent.putExtra("key_channel", qrRewardSelectMoneyUI.f90844s);
        intent.putExtra("key_web_url", qrRewardSelectMoneyUI.f90845t);
        intent.putExtra("key_scan_id", qrRewardSelectMoneyUI.B);
        intent.putExtra("key_sxtend_1", qrRewardSelectMoneyUI.f90851z);
        intent.putExtra("key_sxtend_2", qrRewardSelectMoneyUI.A);
        intent.putExtra("key_max_amt", qrRewardSelectMoneyUI.f90848w);
        intent.putExtra("key_receiver_nickname", qrRewardSelectMoneyUI.D);
        intent.putExtra("key_photo_url", qrRewardSelectMoneyUI.E);
        intent.putExtra("key_chat_type", qrRewardSelectMoneyUI.getIntent().getIntExtra("key_chat_type", 0));
        intent.putExtra("key_send_type", qrRewardSelectMoneyUI.getIntent().getIntExtra("key_send_type", 0));
        fl4 fl4Var = qrRewardSelectMoneyUI.F;
        if (fl4Var != null) {
            try {
                intent.putExtra("key_notice_item", Base64.encodeToString(fl4Var.toByteArray(), 2));
            } catch (IOException e16) {
                m2.n("MicroMsg.QrRewardSelectMoneyUI", e16, "", new Object[0]);
            }
        }
        qrRewardSelectMoneyUI.startActivityForResult(intent, 1);
    }

    public final void M6(String str) {
        String strZ = x8.K0(this.D) ? r1.z(str) : this.D;
        TextView textView = this.f90836h;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        AppCompatActivity context = getContext();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, strZ));
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public boolean convertActivityFromTranslucent() {
        return false;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cbo;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f90834f = (CdnImageView) findViewById(R.id.lgg);
        this.f90835g = (TextView) findViewById(R.id.lgl);
        this.f90836h = (TextView) findViewById(R.id.lgj);
        this.f90837i = (TextView) findViewById(R.id.lgh);
        this.f90838m = (TextView) findViewById(R.id.lgm);
        this.f90839n = (MMGridView) findViewById(R.id.lgi);
        this.f90840o = (TextView) findViewById(R.id.lgk);
        WcPayBannerView wcPayBannerView = (WcPayBannerView) findViewById(R.id.pga);
        this.f90841p = wcPayBannerView;
        wcPayBannerView.setBgColor(getResources().getColor(R.color.f35367a7));
        this.f90841p.setTextColor(getResources().getColor(R.color.f35393an));
        k0 k0Var = new k0(this, null);
        this.f90842q = k0Var;
        this.f90839n.setAdapter((ListAdapter) k0Var);
        this.f90839n.setOnItemClickListener(new e0(this));
        this.f90840o.setOnClickListener(new f0(this));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 != 1) {
            super.onActivityResult(i16, i17, intent);
        } else if (i17 == -1) {
            m2.j("MicroMsg.QrRewardSelectMoneyUI", "pay succ", null);
            finish();
        }
    }

    @Override // com.tencent.mm.plugin.collect.reward.ui.QrRewardBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        addSceneEndListener(1516);
        setMMTitle(R.string.f48553hp3);
        this.f90843r = getIntent().getStringExtra("key_qrcode_url");
        this.f90844s = getIntent().getIntExtra("key_channel", 0);
        this.f90845t = getIntent().getStringExtra("key_web_url");
        m2.j("MicroMsg.QrRewardSelectMoneyUI", "do scan code", null);
        doSceneProgress(new fp1.h(this.f90843r, this.f90844s, this.f90845t));
        initView();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14721, 2, Integer.valueOf(getIntent().getIntExtra("key_scene", 0)));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        removeSceneEndListener(1516);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var instanceof fp1.h) {
            fp1.h hVar = (fp1.h) n1Var;
            hVar.N(new i0(this, hVar));
            if (hVar.f232564i) {
                m2.e("MicroMsg.QrRewardSelectMoneyUI", "scan response error", null);
                if (!x8.K0(hVar.f232577n.f412845e)) {
                    co.a.makeText(this, hVar.f232577n.f412845e, 1).show();
                }
                finish();
            }
            h0 h0Var = new h0(this, hVar);
            if (hVar.f232563h) {
                h0Var.a(hVar.f232559d, hVar.f232560e, hVar.f232561f, hVar);
            }
            setContentViewVisibility(0);
        }
        return true;
    }
}
