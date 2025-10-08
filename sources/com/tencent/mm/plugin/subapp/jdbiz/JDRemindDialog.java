package com.tencent.mm.plugin.subapp.jdbiz;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMBaseActivity;
import com.tencent.mm.ui.widget.dialog.a0;
import com.tencent.mm.ui.widget.dialog.g0;
import tw4.m9;

/* loaded from: classes9.dex */
public class JDRemindDialog extends MMBaseActivity {

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f162217g = 0;

    /* renamed from: f, reason: collision with root package name */
    public g0 f162218f = null;

    public final void F6() {
        Bundle extras;
        if (getIntent() == null || (extras = getIntent().getExtras()) == null) {
            return;
        }
        com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
        aVar.f198315a = "";
        aVar.f198335s = extras.getString("alertcontent");
        aVar.f198338v = extras.getString("alertconfirm");
        aVar.E = new i(this);
        aVar.f198339w = extras.getString("alert_cancel");
        aVar.F = new j(this);
        g0 g0Var = new g0(this, R.style.f50314wd);
        g0Var.e(aVar);
        a0 a0Var = aVar.f198329m;
        if (a0Var != null) {
            a0Var.a(g0Var.f198412r);
        }
        this.f162218f = g0Var;
        g0Var.setCanceledOnTouchOutside(false);
        this.f162218f.show();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        F6();
    }

    @Override // androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        g0 g0Var = this.f162218f;
        if (g0Var != null) {
            g0Var.dismiss();
            this.f162218f = null;
        }
        F6();
    }

    @Override // com.tencent.mm.ui.MMBaseActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        m9.a(false, null);
    }

    @Override // com.tencent.mm.ui.MMBaseActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m9.a(true, null);
    }
}
