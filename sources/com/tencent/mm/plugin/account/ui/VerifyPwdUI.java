package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.InputPanelLinearLayout;

/* loaded from: classes7.dex */
public class VerifyPwdUI extends MMActivity implements com.tencent.mm.modelbase.u0, y45.v {

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f69366p = 0;

    /* renamed from: e, reason: collision with root package name */
    public View f69367e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f69368f;

    /* renamed from: g, reason: collision with root package name */
    public Button f69369g;

    /* renamed from: h, reason: collision with root package name */
    public EditText f69370h;

    /* renamed from: i, reason: collision with root package name */
    public ScrollView f69371i;

    /* renamed from: m, reason: collision with root package name */
    public InputPanelLinearLayout f69372m;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f69373n;

    /* renamed from: o, reason: collision with root package name */
    public int f69374o;

    @Override // y45.v
    public void C2(boolean z16, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VerifyPwdUI", "keyboard show %s, keyboardHeight %d", Boolean.valueOf(z16), Integer.valueOf(i16));
        if (!z16) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f69369g.getLayoutParams();
            layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.f36474bu);
            layoutParams.topMargin = 0;
            this.f69369g.setLayoutParams(layoutParams);
            InputPanelLinearLayout inputPanelLinearLayout = this.f69372m;
            inputPanelLinearLayout.setPadding(inputPanelLinearLayout.getPaddingLeft(), this.f69372m.getPaddingTop(), this.f69372m.getPaddingRight(), 0);
            this.f69371i.scrollBy(0, 0);
            return;
        }
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f69369g.getLayoutParams();
        layoutParams2.bottomMargin = getResources().getDimensionPixelSize(R.dimen.f36506cn);
        layoutParams2.topMargin = getResources().getDimensionPixelSize(R.dimen.f36506cn);
        this.f69369g.setLayoutParams(layoutParams2);
        InputPanelLinearLayout inputPanelLinearLayout2 = this.f69372m;
        inputPanelLinearLayout2.setPadding(inputPanelLinearLayout2.getPaddingLeft(), this.f69372m.getPaddingTop(), this.f69372m.getPaddingRight(), i16);
        int height = this.f69371i.getHeight();
        this.f69372m.requestLayout();
        this.f69372m.post(new ei(this, height));
    }

    public final void K6(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            this.f69368f.setVisibility(8);
        } else {
            this.f69368f.setVisibility(0);
            this.f69368f.setText(str);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d37;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle("");
        hideActionbarLine();
        setActionbarColor(getResources().getColor(R.color.aaw));
        this.f69371i = (ScrollView) findViewById(R.id.mcm);
        InputPanelLinearLayout inputPanelLinearLayout = (InputPanelLinearLayout) findViewById(R.id.hdf);
        this.f69372m = inputPanelLinearLayout;
        inputPanelLinearLayout.a(this);
        this.f69368f = (TextView) findViewById(R.id.dhj);
        this.f69367e = findViewById(R.id.gcs);
        EditText editText = (EditText) findViewById(R.id.f42789ld5);
        this.f69370h = editText;
        editText.addTextChangedListener(new ai(this));
        Button button = (Button) findViewById(R.id.kao);
        this.f69369g = button;
        button.setOnClickListener(new bi(this));
        this.f69367e.setOnClickListener(new ci(this));
        setBackBtn(new di(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        setResult(0);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        rg0.j1.d().a(384, this);
        this.f69374o = getIntent().getIntExtra("key_scenen", 0);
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
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f69373n;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        if (i16 == 0 && i17 == 0) {
            Intent intent = new Intent();
            intent.putExtra("key_ticket", ((com.tencent.mm.modelsimple.m1) n1Var).K());
            setResult(-1, intent);
            tw4.u7.h(this, getString(R.string.k68));
            com.tencent.mm.sdk.platformtools.x3.i(new fi(this), 500L);
            return;
        }
        if (i16 != 4) {
            K6(getString(R.string.f46362to));
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            K6(getString(R.string.f46362to));
            return;
        }
        tl.a aVarB = tl.a.b(str);
        if (aVarB != null) {
            K6(aVarB.f365352b);
        } else {
            K6(str);
        }
    }
}
