package com.tencent.mm.plugin.wallet_core.id_verify;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.wallet.WalletIconImageView;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.InputPanelLinearLayout;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

/* loaded from: classes10.dex */
public class WcPayRealnameInputAddressUI extends WalletBaseUI {

    /* renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ int f169227u = 0;

    /* renamed from: e, reason: collision with root package name */
    public WalletFormView f169228e;

    /* renamed from: f, reason: collision with root package name */
    public WalletFormView f169229f;

    /* renamed from: g, reason: collision with root package name */
    public Button f169230g;

    /* renamed from: h, reason: collision with root package name */
    public InputPanelLinearLayout f169231h;

    /* renamed from: i, reason: collision with root package name */
    public final int f169232i = 1;

    /* renamed from: m, reason: collision with root package name */
    public String f169233m;

    /* renamed from: n, reason: collision with root package name */
    public String f169234n;

    /* renamed from: o, reason: collision with root package name */
    public String f169235o;

    /* renamed from: p, reason: collision with root package name */
    public String f169236p;

    /* renamed from: q, reason: collision with root package name */
    public String f169237q;

    /* renamed from: r, reason: collision with root package name */
    public int f169238r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f169239s;

    /* renamed from: t, reason: collision with root package name */
    public final ArrayList f169240t;

    public WcPayRealnameInputAddressUI() {
        new Bundle();
        this.f169240t = new ArrayList();
    }

    public final void L6() {
        boolean z16 = !x8.K0(this.f169228e.getText());
        if (x8.K0(this.f169229f.getText())) {
            z16 = false;
        }
        this.f169230g.setEnabled(z16);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d9_;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Resources.NotFoundException {
        this.f169228e = (WalletFormView) findViewById(R.id.ppr);
        this.f169229f = (WalletFormView) findViewById(R.id.ppn);
        this.f169230g = (Button) findViewById(R.id.ppo);
        InputPanelLinearLayout inputPanelLinearLayout = (InputPanelLinearLayout) findViewById(R.id.ppp);
        this.f169231h = inputPanelLinearLayout;
        inputPanelLinearLayout.setOnClickListener(new i1(this));
        this.f169229f.getContentEt().setInputType(131073);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.f36677hf);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.f36462bl);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize);
        layoutParams.gravity = 17;
        layoutParams.rightMargin = dimensionPixelSize2;
        this.f169229f.getInfoIv().setLayoutParams(layoutParams);
        this.f169229f.getInfoIv().setScaleType(ImageView.ScaleType.FIT_CENTER);
        WalletIconImageView infoIv = this.f169229f.getInfoIv();
        int color = getResources().getColor(R.color.FG_2);
        infoIv.f181579u = R.raw.icons_filled_close2;
        infoIv.f181580v = color;
        this.f169229f.setText(this.f169237q);
        this.f169229f.b(new j1(this));
        this.f169228e.setText(this.f169236p);
        this.f169228e.setOnClickListener(new k1(this));
        this.f169230g.setOnClickListener(new l1(this));
        L6();
        this.f169231h.a(new m1(this));
        int iMax = (int) (Math.max(this.f169229f.getTitleMeasuredWidth(), this.f169228e.getTitleMeasuredWidth()) + 10.0f);
        this.f169229f.setTitleWidth(iMax);
        this.f169228e.setTitleWidth(iMax);
        com.tencent.mm.wallet_core.ui.r1.b(new WalletFormView[]{this.f169229f, this.f169228e}, 10);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WcPayRealnameInputAddressUI", "[onActivityResult] requestCode\uff1a%s, resultCode\uff1a%s", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i16 == this.f169232i && i17 == -1) {
            String stringExtra = intent.getStringExtra("CountryName");
            String stringExtra2 = intent.getStringExtra("ProviceName");
            String stringExtra3 = intent.getStringExtra("CityName");
            this.f169233m = intent.getStringExtra("Country");
            this.f169234n = intent.getStringExtra("Contact_Province");
            this.f169235o = intent.getStringExtra("Contact_City");
            StringBuilder sb6 = new StringBuilder();
            if (!x8.K0(stringExtra)) {
                sb6.append(stringExtra);
                sb6.append(" ");
            }
            if (!x8.K0(stringExtra2)) {
                sb6.append(stringExtra2);
                sb6.append(" ");
            }
            if (!x8.K0(stringExtra3)) {
                sb6.append(stringExtra3);
            }
            this.f169236p = sb6.toString();
            this.f169228e.setText(sb6.toString());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WcPayRealnameInputAddressUI", "[onActivityResult] country\uff1a%s, province: %s \uff0ccity\uff1a%s ", stringExtra, stringExtra2, stringExtra3);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WcPayRealnameInputAddressUI", "[onActivityResult] countryCode\uff1a%s, provinceCode: %s\uff0c cityCode\uff1a%s , zone: %s , mZoneEt\uff1a%s", this.f169233m, this.f169234n, this.f169235o, this.f169236p, this.f169228e.getText());
        }
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        setActionbarColor(getResources().getColor(R.color.f35335f));
        hideActionbarLine();
        setMMTitle("");
        this.f169233m = getIntent().getStringExtra("key_countrycode");
        this.f169234n = getIntent().getStringExtra("key_provincecode");
        this.f169235o = getIntent().getStringExtra("key_citycode");
        this.f169236p = getIntent().getStringExtra("key_zone");
        String stringExtra = getIntent().getStringExtra("key_address");
        this.f169237q = stringExtra;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WcPayRealnameInputAddressUI", "[onCreate] countryCode\uff1a%s, provinceCode: %s \uff0ccityCode\uff1a%s , zone: %s , address\uff1a%s", this.f169233m, this.f169234n, this.f169235o, this.f169236p, stringExtra);
        String[] stringArrayExtra = getIntent().getStringArrayExtra("key_exclude_country");
        if (stringArrayExtra != null && stringArrayExtra.length > 0) {
            ArrayList arrayList = this.f169240t;
            arrayList.addAll(Arrays.asList(stringArrayExtra));
            arrayList.remove("CN");
            arrayList.remove("TW");
            arrayList.remove("HK");
            arrayList.remove("MO");
        }
        initView();
        setBackBtn(new h1(this), R.raw.actionbar_icon_dark_close);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (this.f169239s) {
            hideVKB();
            this.f169231h.getInputPanelHelper().f429947j = false;
        }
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
