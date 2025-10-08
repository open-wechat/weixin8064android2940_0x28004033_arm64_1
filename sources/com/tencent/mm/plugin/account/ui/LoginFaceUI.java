package com.tencent.mm.plugin.account.ui;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class LoginFaceUI extends LoginHistoryUI {
    @Override // com.tencent.mm.plugin.account.ui.LoginHistoryUI
    public void P6() {
        super.P6();
        N6();
        com.tencent.mm.modelsimple.v0 v0Var = new com.tencent.mm.modelsimple.v0(this.C, this.P, "", 0);
        String str = this.P;
        if (str != null) {
            str.length();
        }
        com.tencent.mm.sdk.platformtools.x8.G1(this.P);
        w5 w5Var = this.f69081u;
        String str2 = w5Var.f69913c;
        if (str2 != null) {
            str2.length();
        }
        com.tencent.mm.sdk.platformtools.x8.G1(w5Var.f69913c);
        this.f69079s = tw4.e1.P(this, getString(R.string.f46545yv), getString(R.string.gic), true, true, new k3(this, v0Var));
        rg0.j1.d().g(v0Var);
    }

    @Override // com.tencent.mm.plugin.account.ui.LoginHistoryUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        this.T = 4;
        this.K.setVisibility(0);
        View view = this.f69073m;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/LoginFaceUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/account/ui/LoginFaceUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        findViewById(R.id.dmp).setEnabled(false);
        ((TextView) findViewById(R.id.f40877do5)).setTextColor(getResources().getColorStateList(R.color.f36369ab3));
        ((TextView) findViewById(R.id.f40877do5)).setBackgroundResource(getResources().getColor(R.color.a9e));
        this.f69073m.setOnClickListener(new j3(this));
    }
}
