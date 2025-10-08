package com.tencent.mm.plugin.remittance.ui;

import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.F2fDynamicResultEvent;
import com.tencent.mm.autogen.events.F2fDynamicStartPayEvent;
import com.tencent.mm.autogen.events.RemittanceBusiUIF2fDynamicActivityResultEvent;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.WalletTextView;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import dl.rq;
import java.util.ArrayList;
import java.util.List;
import wq4.pj0;

@tw4.a(3)
/* loaded from: classes10.dex */
public class RemittanceF2fDynamicCodeUI extends WalletBaseUI {

    /* renamed from: J */
    public static final /* synthetic */ int f148078J = 0;
    public Button A;
    public LinearLayout B;
    public ImageView C;
    public LinearLayout D;

    /* renamed from: e */
    public PayInfo f148079e;

    /* renamed from: f */
    public int f148080f;

    /* renamed from: g */
    public String f148081g;

    /* renamed from: h */
    public String f148082h;

    /* renamed from: i */
    public String f148083i;

    /* renamed from: m */
    public String f148084m;

    /* renamed from: n */
    public String f148085n;

    /* renamed from: o */
    public String f148086o;

    /* renamed from: p */
    public String f148087p;

    /* renamed from: q */
    public String f148088q;

    /* renamed from: r */
    public String f148089r;

    /* renamed from: s */
    public String f148090s;

    /* renamed from: t */
    public String f148091t;

    /* renamed from: u */
    public int f148092u;

    /* renamed from: v */
    public String f148093v;

    /* renamed from: y */
    public TextView f148096y;

    /* renamed from: z */
    public TextView f148097z;

    /* renamed from: w */
    public List f148094w = new ArrayList();

    /* renamed from: x */
    public boolean f148095x = false;
    public boolean E = false;
    public long F = 0;
    public long G = 0;
    public final com.tencent.mm.sdk.platformtools.e4 H = new com.tencent.mm.sdk.platformtools.e4(new m6(this, null), true);
    public final s20.e I = new f6(this);

    public static void L6(RemittanceF2fDynamicCodeUI remittanceF2fDynamicCodeUI) {
        remittanceF2fDynamicCodeUI.C.setImageBitmap(ep1.r.a(remittanceF2fDynamicCodeUI, remittanceF2fDynamicCodeUI.f148091t, remittanceF2fDynamicCodeUI.f148081g, remittanceF2fDynamicCodeUI.f148079e.L, remittanceF2fDynamicCodeUI.f148089r, true, com.tencent.mm.sdk.platformtools.j.d(remittanceF2fDynamicCodeUI, 197.0f), remittanceF2fDynamicCodeUI.I, remittanceF2fDynamicCodeUI.f148095x, remittanceF2fDynamicCodeUI.f148092u, 0.0f, true));
        if (!com.tencent.mm.sdk.platformtools.x8.K0(remittanceF2fDynamicCodeUI.f148093v)) {
            remittanceF2fDynamicCodeUI.f148096y.setText(remittanceF2fDynamicCodeUI.f148093v);
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(remittanceF2fDynamicCodeUI.f148090s)) {
            remittanceF2fDynamicCodeUI.D.setVisibility(8);
        } else {
            remittanceF2fDynamicCodeUI.f148097z.setText(remittanceF2fDynamicCodeUI.f148090s);
            remittanceF2fDynamicCodeUI.D.setVisibility(0);
        }
        remittanceF2fDynamicCodeUI.B.removeAllViews();
        if (!remittanceF2fDynamicCodeUI.f148094w.isEmpty()) {
            for (pj0 pj0Var : remittanceF2fDynamicCodeUI.f148094w) {
                F2fDynamicCodeItemLayout f2fDynamicCodeItemLayout = new F2fDynamicCodeItemLayout(remittanceF2fDynamicCodeUI);
                String str = pj0Var.f407397d;
                String str2 = pj0Var.f407398e;
                f2fDynamicCodeItemLayout.f147778d.setText(str);
                f2fDynamicCodeItemLayout.f147779e.setText(str2);
                remittanceF2fDynamicCodeUI.B.addView(f2fDynamicCodeItemLayout, new LinearLayout.LayoutParams(-1, -2));
            }
        }
        remittanceF2fDynamicCodeUI.B.requestLayout();
    }

    public static void M6(RemittanceF2fDynamicCodeUI remittanceF2fDynamicCodeUI, int i16) {
        remittanceF2fDynamicCodeUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceF2fDynamicCodeUI", "send pay: %s", Integer.valueOf(i16));
        F2fDynamicStartPayEvent f2fDynamicStartPayEvent = new F2fDynamicStartPayEvent();
        dl.g9 g9Var = f2fDynamicStartPayEvent.f51570g;
        g9Var.f212916d = remittanceF2fDynamicCodeUI;
        g9Var.f212915c = i16;
        g9Var.f212914b = 1;
        g9Var.f212913a = remittanceF2fDynamicCodeUI.f148091t;
        f2fDynamicStartPayEvent.e();
    }

    public boolean N6() {
        return getIntent().getBooleanExtra("from_patch_ui", false);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ce7;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        if (N6()) {
            this.f148096y = (TextView) findViewById(R.id.m30);
            this.f148097z = (TextView) findViewById(R.id.m2z);
            this.A = (Button) findViewById(R.id.m2y);
            this.C = (ImageView) findViewById(R.id.m2w);
            this.B = (LinearLayout) findViewById(R.id.m2x);
            this.D = (LinearLayout) findViewById(R.id.nek);
            ((WalletTextView) findViewById(R.id.kqo)).setText(getString(R.string.i1_, com.tencent.mm.wallet_core.ui.r1.m(this.f148080f / 100.0d)));
            this.A.setOnClickListener(new h6(this));
            this.C.setOnLongClickListener(new i6(this));
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (N6()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceF2fDynamicCodeUI", "onActivityResult requestCode:%s resultCode:%s %s", Integer.valueOf(i16), Integer.valueOf(i17), intent);
            if (i16 != 1) {
                if (i16 == 5) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceF2fDynamicCodeUI", "back from H5 cashier, finish", null);
                    finish();
                    return;
                }
                return;
            }
            RemittanceBusiUIF2fDynamicActivityResultEvent remittanceBusiUIF2fDynamicActivityResultEvent = new RemittanceBusiUIF2fDynamicActivityResultEvent();
            boolean z16 = i17 == -1;
            rq rqVar = remittanceBusiUIF2fDynamicActivityResultEvent.f52022g;
            rqVar.f214011a = z16;
            if (intent != null) {
                rqVar.f214012b = intent.getIntExtra("key_pay_reslut_type", 3);
            } else {
                rqVar.f214012b = 3;
            }
            remittanceBusiUIF2fDynamicActivityResultEvent.e();
            if (i17 == -1) {
                setResult(-1, intent);
                finish();
            } else if (com.tencent.mm.wallet_core.model.b2.b(intent)) {
                setResult(0, intent);
                finish();
            } else {
                if (com.tencent.mm.wallet_core.model.b2.c(intent)) {
                    return;
                }
                F2fDynamicResultEvent f2fDynamicResultEvent = new F2fDynamicResultEvent();
                f2fDynamicResultEvent.f51569g.getClass();
                f2fDynamicResultEvent.e();
            }
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (N6()) {
            if (getSupportActionBar() != null) {
                getSupportActionBar().w(new ColorDrawable(getResources().getColor(R.color.a34)));
                View viewJ = getSupportActionBar().j();
                if (viewJ != null) {
                    View viewFindViewById = viewJ.findViewById(R.id.d0v);
                    if (viewFindViewById != null) {
                        viewFindViewById.setBackgroundColor(getResources().getColor(R.color.BW_0_Alpha_0_5));
                    }
                    View viewFindViewById2 = viewJ.findViewById(android.R.id.text1);
                    if (viewFindViewById2 != null && (viewFindViewById2 instanceof TextView)) {
                        ((TextView) viewFindViewById2).setTextColor(getResources().getColor(R.color.a0c));
                    }
                }
            }
            Window window = getWindow();
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(getResources().getColor(R.color.a34));
            if (eo.h.c(21) && !eo.h.c(23)) {
                getWindow().setStatusBarColor(getContext().getResources().getColor(R.color.BW_93));
            }
            setBackBtn(new g6(this), R.raw.back_icon_normal_black);
            addSceneEndListener(2736);
            setMMTitle(R.string.hys);
            PayInfo payInfo = (PayInfo) getIntent().getParcelableExtra("key_pay_info");
            this.f148079e = payInfo;
            if (payInfo == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceF2fDynamicCodeUI", "payinfo is null", null);
                finish();
            }
            setContentViewVisibility(4);
            this.f148080f = this.f148079e.f181662u.getInt("extinfo_key_15");
            this.f148081g = this.f148079e.f181662u.getString("extinfo_key_1");
            this.f148088q = this.f148079e.f181662u.getString("extinfo_key_2");
            this.f148084m = this.f148079e.f181662u.getString("extinfo_key_17");
            this.f148085n = this.f148079e.f181662u.getString("extinfo_key_18");
            this.f148082h = getIntent().getStringExtra("key_rcvr_open_id");
            this.f148086o = getIntent().getStringExtra("key_mch_info");
            this.f148083i = getIntent().getStringExtra("key_transfer_qrcode_id");
            this.f148089r = getIntent().getStringExtra("key_mch_photo");
            getIntent().getStringExtra("show_paying_wording");
            this.f148090s = getIntent().getStringExtra("dynamic_code_spam_wording");
            this.f148095x = getIntent().getBooleanExtra("show_avatar_type", false);
            this.f148087p = com.tencent.mm.wallet_core.ui.r1.z(this.f148081g);
            initView();
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        if (N6()) {
            removeSceneEndListener(2736);
        }
        s20.f fVar = (s20.f) bv4.n0.c(s20.f.class);
        s20.e eVar = this.I;
        ((r20.e) fVar).getClass();
        yy0.w0.e(eVar);
        super.onDestroy();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (N6()) {
            this.H.d();
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        r1.d();
        q1.f148592a.a(this);
        if (N6()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j16 = this.F;
            this.G = j16 <= 0 ? 0L : CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL - (jCurrentTimeMillis - j16);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceF2fDynamicCodeUI", "last time: %s, delay: %s", Long.valueOf(j16), Long.valueOf(this.G));
            if (this.G < 0) {
                this.G = 0L;
            }
            this.H.c(this.G, CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (!N6() || !(n1Var instanceof com.tencent.mm.plugin.remittance.model.v)) {
            return true;
        }
        this.E = false;
        com.tencent.mm.plugin.remittance.model.v vVar = (com.tencent.mm.plugin.remittance.model.v) n1Var;
        setContentViewVisibility(0);
        vVar.R(new e6(this, vVar));
        return true;
    }
}
