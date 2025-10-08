package com.tencent.mm.plugin.wallet_core.id_verify;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.WalletRealNameResultNotifyEvent;
import com.tencent.mm.pluginsdk.ui.wallet.WalletIconImageView;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import java.util.HashSet;

/* loaded from: classes10.dex */
public class WcPayRealnameVerifyCodeUI extends WalletBaseUI {

    /* renamed from: e, reason: collision with root package name */
    public WalletFormView f169249e;

    /* renamed from: f, reason: collision with root package name */
    public WalletFormView f169250f;

    /* renamed from: g, reason: collision with root package name */
    public Button f169251g;

    /* renamed from: h, reason: collision with root package name */
    public Button f169252h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f169253i;

    /* renamed from: m, reason: collision with root package name */
    public ViewGroup f169254m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f169255n;

    /* renamed from: o, reason: collision with root package name */
    public a2 f169256o;

    /* renamed from: p, reason: collision with root package name */
    public String f169257p = "+86";

    /* renamed from: q, reason: collision with root package name */
    public boolean f169258q = false;

    /* renamed from: r, reason: collision with root package name */
    public final IListener f169259r = new IListener<WalletRealNameResultNotifyEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.wallet_core.id_verify.WcPayRealnameVerifyCodeUI.1
        {
            this.__eventId = 323604482;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            WcPayRealnameVerifyCodeUI wcPayRealnameVerifyCodeUI = WcPayRealnameVerifyCodeUI.this;
            wcPayRealnameVerifyCodeUI.f169259r.dead();
            int i16 = ((WalletRealNameResultNotifyEvent) iEvent).f52314g.f214693a;
            if (i16 != -1 && i16 != 0) {
                return false;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WcPayRealNameVerifyCodeUI", "WcPayRealnameVerifyCodeUI finish", null);
            wcPayRealnameVerifyCodeUI.finish();
            return false;
        }
    };

    public static void L6(WcPayRealnameVerifyCodeUI wcPayRealnameVerifyCodeUI) {
        if (x8.K0(wcPayRealnameVerifyCodeUI.f169250f.getText()) || !wcPayRealnameVerifyCodeUI.f169249e.n()) {
            wcPayRealnameVerifyCodeUI.f169252h.setEnabled(false);
        } else {
            wcPayRealnameVerifyCodeUI.f169252h.setEnabled(true);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d9c;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Resources.NotFoundException {
        this.f169249e = (WalletFormView) findViewById(R.id.ppy);
        this.f169250f = (WalletFormView) findViewById(R.id.f43881pq0);
        this.f169251g = (Button) findViewById(R.id.ppz);
        this.f169252h = (Button) findViewById(R.id.ppv);
        this.f169253i = (TextView) findViewById(R.id.ppu);
        this.f169254m = (ViewGroup) findViewById(R.id.ppw);
        this.f169255n = (TextView) findViewById(R.id.ppx);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.f36677hf);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.f36462bl);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize);
        layoutParams.gravity = 17;
        layoutParams.rightMargin = dimensionPixelSize2;
        this.f169249e.getInfoIv().setLayoutParams(layoutParams);
        this.f169249e.getInfoIv().setScaleType(ImageView.ScaleType.FIT_CENTER);
        WalletIconImageView infoIv = this.f169249e.getInfoIv();
        int color = getResources().getColor(R.color.FG_2);
        infoIv.f181579u = R.raw.icons_filled_close2;
        infoIv.f181580v = color;
        this.f169250f.getContentEt().setPadding(this.f169250f.getContentEt().getPaddingLeft(), this.f169250f.getContentEt().getPaddingTop(), 0, this.f169250f.getContentEt().getPaddingBottom());
        this.f169251g.setOnClickListener(new r1(this));
        this.f169252h.setOnClickListener(new s1(this));
        this.f169249e.setLogicDelegate(new t1(this));
        this.f169249e.setOnInputValidChangeListener(new u1(this));
        this.f169250f.b(new v1(this));
        this.f169254m.setOnClickListener(new w1(this));
        this.f169255n.setText(this.f169257p);
        this.f169253i.setOnClickListener(new z1(this));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 == 1 && i17 == 100) {
            String stringExtra = intent.getStringExtra("country_name");
            if (x8.K0(stringExtra)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WcPayRealNameVerifyCodeUI", "user canceled this select", null);
                return;
            }
            String str = "+" + intent.getStringExtra("couttry_code");
            this.f169257p = str;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WcPayRealNameVerifyCodeUI", "countryName: %s, countryCode: %s", stringExtra, str);
            this.f169255n.setText(this.f169257p);
        }
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        setMMTitle("");
        setActionbarColor(getResources().getColor(R.color.f35335f));
        hideActionbarLine();
        setBackBtn(new q1(this), R.raw.actionbar_icon_dark_close);
        initView();
        this.f169259r.alive();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        a2 a2Var = this.f169256o;
        if (a2Var != null) {
            a2Var.cancel();
        }
        this.f169259r.dead();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        return false;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(com.tencent.mm.plugin.wallet_core.utils.t.class);
    }
}
