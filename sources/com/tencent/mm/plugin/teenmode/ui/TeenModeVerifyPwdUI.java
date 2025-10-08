package com.tencent.mm.plugin.teenmode.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMWizardActivity;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.InputPanelLinearLayout;

/* loaded from: classes7.dex */
public class TeenModeVerifyPwdUI extends MMWizardActivity implements com.tencent.mm.modelbase.u0, y45.v {

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f163009q = 0;

    /* renamed from: f, reason: collision with root package name */
    public View f163010f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f163011g;

    /* renamed from: h, reason: collision with root package name */
    public Button f163012h;

    /* renamed from: i, reason: collision with root package name */
    public EditText f163013i;

    /* renamed from: m, reason: collision with root package name */
    public ScrollView f163014m;

    /* renamed from: n, reason: collision with root package name */
    public InputPanelLinearLayout f163015n;

    /* renamed from: o, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f163016o;

    /* renamed from: p, reason: collision with root package name */
    public int f163017p;

    @Override // y45.v
    public void C2(boolean z16, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VerifyPwdUI", "keyboard show %s, keyboardHeight %d", Boolean.valueOf(z16), Integer.valueOf(i16));
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f163012h.getLayoutParams();
        if (!z16) {
            layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.f36474bu);
            layoutParams.topMargin = 0;
            this.f163012h.setLayoutParams(layoutParams);
            InputPanelLinearLayout inputPanelLinearLayout = this.f163015n;
            inputPanelLinearLayout.setPadding(inputPanelLinearLayout.getPaddingLeft(), this.f163015n.getPaddingTop(), this.f163015n.getPaddingRight(), 0);
            this.f163014m.scrollBy(0, 0);
            return;
        }
        layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.f36543dn);
        layoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.f36530db);
        this.f163012h.setLayoutParams(layoutParams);
        InputPanelLinearLayout inputPanelLinearLayout2 = this.f163015n;
        inputPanelLinearLayout2.setPadding(inputPanelLinearLayout2.getPaddingLeft(), this.f163015n.getPaddingTop(), this.f163015n.getPaddingRight(), i16);
        int height = this.f163014m.getHeight();
        this.f163015n.requestLayout();
        this.f163015n.post(new k7(this, height));
    }

    public final void Q6(String str) {
        if (x8.K0(str)) {
            this.f163011g.setVisibility(8);
        } else {
            this.f163011g.setVisibility(0);
            this.f163011g.setText(str);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d38;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle("");
        hideActionbarLine();
        setActionbarColor(getResources().getColor(R.color.aaw));
        this.f163014m = (ScrollView) findViewById(R.id.mcm);
        InputPanelLinearLayout inputPanelLinearLayout = (InputPanelLinearLayout) findViewById(R.id.hdf);
        this.f163015n = inputPanelLinearLayout;
        inputPanelLinearLayout.a(this);
        this.f163011g = (TextView) findViewById(R.id.dhj);
        this.f163010f = findViewById(R.id.gcs);
        this.f163013i = (EditText) findViewById(R.id.f42789ld5);
        sj.b((TextView) findViewById(R.id.oxc));
        this.f163013i.requestFocus();
        this.f163013i.addTextChangedListener(new g7(this));
        Button button = (Button) findViewById(R.id.kao);
        this.f163012h = button;
        button.setOnClickListener(new h7(this));
        this.f163010f.setOnClickListener(new i7(this));
        setBackBtn(new j7(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        setResult(0);
    }

    @Override // com.tencent.mm.ui.MMWizardActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        rg0.j1.d().a(384, this);
        ((l44.a0) bv4.n0.c(l44.a0.class)).m(7);
        this.f163017p = getIntent().getIntExtra("key_scenen", 3);
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        rg0.j1.d().s(384, this);
        hideVKB();
    }

    @Override // android.view.Window.Callback
    public void onPointerCaptureChanged(boolean z16) {
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VerifyPwdUI", "errType %d, errCode %d, errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f163016o;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        if (i16 == 0 && i17 == 0) {
            ((m44.t1) bv4.n0.c(m44.t1.class)).m(2);
            com.tencent.mm.sdk.platformtools.x3.i(new l7(this), 1000L);
            return;
        }
        ((m44.t1) bv4.n0.c(m44.t1.class)).m(6);
        if (i16 != 4) {
            Q6(getString(R.string.f46362to));
            return;
        }
        if (x8.K0(str)) {
            Q6(getString(R.string.f46362to));
            return;
        }
        tl.a aVarB = tl.a.b(str);
        if (aVarB != null) {
            Q6(aVarB.f365352b);
        } else {
            Q6(str);
        }
    }
}
