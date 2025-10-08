package com.tencent.mm.plugin.wallet_payu.create.ui;

import android.content.res.Resources;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.MMFormMobileInputView;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import lg4.c;
import lg4.d;
import nt0.w1;
import tw4.a;

@a(3)
/* loaded from: classes10.dex */
public class WalletPayUStartOpenUI extends WalletBaseUI {

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f171216n = 0;

    /* renamed from: e, reason: collision with root package name */
    public MMFormMobileInputView f171217e;

    /* renamed from: f, reason: collision with root package name */
    public EditText f171218f;

    /* renamed from: g, reason: collision with root package name */
    public EditText f171219g;

    /* renamed from: h, reason: collision with root package name */
    public Button f171220h;

    /* renamed from: i, reason: collision with root package name */
    public String f171221i;

    /* renamed from: m, reason: collision with root package name */
    public String f171222m;

    public final void L6() {
        if (this.f171217e.getVisibility() == 0) {
            if (!((x8.K0(M6()) || x8.K0(this.f171219g.getText().toString())) ? false : true)) {
                this.f171220h.setEnabled(false);
                return;
            }
            this.f171222m = M6();
            this.f171221i = this.f171217e.getMobileNumber();
            this.f171220h.setEnabled(true);
        }
    }

    public final String M6() {
        return this.f171217e.getCountryCode().startsWith("+") ? this.f171217e.getCountryCode().substring(1) : this.f171217e.getCountryCode();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c97;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean needConfirmFinish() {
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        this.f171221i = getInput().getString("key_mobile");
        String string = getInput().getString("dial_code");
        this.f171222m = string;
        if (x8.K0(string)) {
            this.f171222m = "27";
        }
        ((WalletPayUOpenIntroView) findViewById(R.id.hec)).setPagerData(new kg4.a[]{new kg4.a(R.drawable.ccr, R.string.kwg, R.string.kwb), new kg4.a(R.drawable.ccs, R.string.kwh, R.string.kwc), new kg4.a(R.drawable.cct, R.string.kwi, R.string.kwd)});
        this.f171217e = (MMFormMobileInputView) findViewById(R.id.ngr);
        this.f171220h = (Button) findViewById(R.id.ngc);
        this.f171218f = this.f171217e.getCountryCodeEditText();
        this.f171219g = this.f171217e.getMobileNumberEditText();
        if (!x8.K0(this.f171221i)) {
            this.f171219g.setText(this.f171221i);
        }
        if (!x8.K0(this.f171222m)) {
            this.f171218f.setText(this.f171222m);
        }
        c cVar = new c(this);
        this.f171219g.addTextChangedListener(cVar);
        this.f171218f.addTextChangedListener(cVar);
        this.f171220h.setOnClickListener(new d(this));
        mg4.c.a(this, (TextView) findViewById(R.id.ngo));
        ((TextView) findViewById(R.id.ngt)).setText(w1.J() ? R.string.kwm : R.string.kwn);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        L6();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        return false;
    }
}
