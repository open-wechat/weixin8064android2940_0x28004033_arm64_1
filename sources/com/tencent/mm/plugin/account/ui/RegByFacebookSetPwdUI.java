package com.tencent.mm.plugin.account.ui;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.widget.EditText;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class RegByFacebookSetPwdUI extends SetPwdUI {
    @Override // com.tencent.mm.plugin.account.ui.SetPwdUI
    public int Q6() {
        return 382;
    }

    @Override // com.tencent.mm.plugin.account.ui.SetPwdUI
    public com.tencent.mm.modelbase.n1 R6() {
        return new rz0.r1(this.f69340f);
    }

    @Override // com.tencent.mm.plugin.account.ui.SetPwdUI
    public String T6() {
        return ((EditText) findViewById(R.id.lrx)).getText().toString();
    }

    @Override // com.tencent.mm.plugin.account.ui.SetPwdUI
    public String U6() {
        return ((EditText) findViewById(R.id.lrw)).getText().toString();
    }

    @Override // com.tencent.mm.plugin.account.ui.SetPwdUI
    public boolean W6(int i16, int i17, String str) {
        if (i16 != 0 || i17 != 0) {
            return V6(i16, i17, str);
        }
        rg0.j1.u().d().w(57, 0);
        tw4.e1.s(this, getString(R.string.hw_, (String) rg0.j1.u().d().l(5, null)), getString(R.string.f48599hw1), new vd(this));
        return true;
    }

    @Override // com.tencent.mm.plugin.account.ui.SetPwdUI
    public void X6(c01.a aVar) {
        int iOrdinal = aVar.ordinal();
        if (iOrdinal == 0) {
            tw4.e1.i(this, R.string.hvz, R.string.f48599hw1);
            return;
        }
        if (iOrdinal == 1) {
            tw4.e1.i(this, R.string.f48598hw0, R.string.f48599hw1);
        } else if (iOrdinal == 2) {
            tw4.e1.i(this, R.string.k69, R.string.f46360tm);
        } else {
            if (iOrdinal != 3) {
                return;
            }
            tw4.e1.i(this, R.string.k66, R.string.f46360tm);
        }
    }

    @Override // com.tencent.mm.plugin.account.ui.SetPwdUI
    public ProgressDialog Y6(Context context, String str, String str2, boolean z16, boolean z17, DialogInterface.OnCancelListener onCancelListener) {
        return tw4.e1.P(context, str, getString(R.string.f48601hw3), z16, z17, onCancelListener);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cdq;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.hwb);
    }

    @Override // com.tencent.mm.plugin.account.ui.SetPwdUI, com.tencent.mm.ui.MMWizardActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    @Override // com.tencent.mm.plugin.account.ui.SetPwdUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }
}
