package com.tencent.mm.plugin.account.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class LoginVoiceUI extends BaseLoginVoiceUI {
    @Override // com.tencent.mm.plugin.account.ui.BaseLoginVoiceUI
    public void O6() {
        super.O6();
        rg0.j1.d().a(701, this);
        rg0.j1.d().a(252, this);
        w5 w5Var = this.f69011q;
        com.tencent.mm.modelsimple.v0 v0Var = new com.tencent.mm.modelsimple.v0(w5Var.f69912b, this.D, "", 0);
        v0Var.W(this.D);
        String str = this.D;
        if (str != null) {
            str.length();
        }
        com.tencent.mm.sdk.platformtools.x8.G1(this.D);
        String str2 = w5Var.f69913c;
        if (str2 != null) {
            str2.length();
        }
        com.tencent.mm.sdk.platformtools.x8.G1(w5Var.f69913c);
        this.f69009o = tw4.e1.P(this, getString(R.string.f46545yv), getString(R.string.gic), true, true, new b7(this, v0Var));
        rg0.j1.d().g(v0Var);
    }

    @Override // com.tencent.mm.plugin.account.ui.BaseLoginVoiceUI
    public boolean S6() {
        return false;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f45273bt2;
    }

    @Override // com.tencent.mm.plugin.account.ui.BaseLoginVoiceUI, com.tencent.mm.ui.MMActivity
    public void initView() {
        tl.a aVarB;
        super.initView();
        if (getIntent() != null) {
            int intExtra = getIntent().getIntExtra("key_errType", 0);
            int intExtra2 = getIntent().getIntExtra("key_errCode", 0);
            String stringExtra = getIntent().getStringExtra("key_errMsg");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LoginVoiceUI", "initView,errType %d,errCode %d", Integer.valueOf(intExtra), Integer.valueOf(intExtra2));
            if (!d.b(intExtra, intExtra2) || (aVarB = tl.a.b(stringExtra)) == null) {
                return;
            }
            aVarB.d(this, new c7(this));
        }
    }

    @Override // com.tencent.mm.plugin.account.ui.BaseLoginVoiceUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.H = 1;
        View view = this.f69004g;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/LoginVoiceUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/account/ui/LoginVoiceUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        findViewById(R.id.p5d).setEnabled(false);
        ((TextView) findViewById(R.id.p5m)).setTextColor(getResources().getColorStateList(R.color.f36369ab3));
        ((TextView) findViewById(R.id.p5m)).setBackgroundResource(getResources().getColor(R.color.a9e));
        this.f69004g.setOnClickListener(new a7(this));
    }
}
