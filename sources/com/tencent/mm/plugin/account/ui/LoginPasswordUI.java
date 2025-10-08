package com.tencent.mm.plugin.account.ui;

import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.method.PasswordTransformationMethod;
import android.widget.EditText;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class LoginPasswordUI extends LoginHistoryUI {

    /* renamed from: y0, reason: collision with root package name */
    public static final /* synthetic */ int f69103y0 = 0;

    /* renamed from: p0, reason: collision with root package name */
    public String f69104p0 = "";

    /* renamed from: x0, reason: collision with root package name */
    public final yy0.c1 f69105x0 = new yy0.c1();

    @Override // com.tencent.mm.plugin.account.ui.LoginHistoryUI
    public void P6() {
        super.P6();
        if (isFinishing() || getWindow() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LoginPasswordUI", "LoginHistoryUI is finishing", null);
            return;
        }
        String string = this.f69069f.getText().toString();
        w5 w5Var = this.f69081u;
        w5Var.f69913c = string;
        if (w5Var.f69912b.equals("")) {
            tw4.e1.m(this, R.string.ghz, R.string.f48238gi1, new t5(this));
        } else {
            if (w5Var.f69913c.equals("")) {
                tw4.e1.i(this, R.string.k67, R.string.f48238gi1);
                return;
            }
            hideVKB();
            this.f69105x0.a(this, new u5(this));
        }
    }

    @Override // com.tencent.mm.plugin.account.ui.LoginHistoryUI, com.tencent.mm.ui.MMActivity
    public void initView() throws Resources.NotFoundException {
        tl.a aVarB;
        super.initView();
        if (getIntent() != null) {
            int intExtra = getIntent().getIntExtra("key_errType", 0);
            int intExtra2 = getIntent().getIntExtra("key_errCode", 0);
            String stringExtra = getIntent().getStringExtra("key_errMsg");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LoginPasswordUI", "initView,errType %d,errCode %d", Integer.valueOf(intExtra), Integer.valueOf(intExtra2));
            if (!d.b(intExtra, intExtra2) || (aVarB = tl.a.b(stringExtra)) == null) {
                return;
            }
            aVarB.d(this, new m5(this));
        }
    }

    @Override // com.tencent.mm.plugin.account.ui.LoginHistoryUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        this.T = 2;
        this.L.setVisibility(0);
        this.f69070g.setVisibility(0);
        this.f69069f.setTypeface(Typeface.DEFAULT);
        this.f69069f.setTransformationMethod(new PasswordTransformationMethod());
        this.f69069f.setOnEditorActionListener(new n5(this));
        this.f69069f.setOnKeyListener(new o5(this));
        this.f69069f.addTextChangedListener(new p5(this));
        if (this.f69069f.getText().toString().length() > 0) {
            this.f69070g.setEnabled(true);
        }
        boolean[] zArr = {false};
        this.f69070g.setOnTouchListener(new q5(this, zArr));
        this.f69070g.setOnClickListener(new r5(this, zArr));
        String stringExtra = getIntent().getStringExtra("auth_ticket");
        this.f69083w = stringExtra;
        if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            return;
        }
        TextView textView = this.f69068e;
        String strC = w5.c();
        if (strC == null) {
            strC = "";
        }
        textView.setText(strC);
        EditText editText = this.f69069f;
        String strD = w5.d();
        editText.setText(strD != null ? strD : "");
        new com.tencent.mm.sdk.platformtools.q3().postDelayed(new s5(this), 500L);
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        this.f69105x0.c(this, i16, strArr, iArr);
    }
}
