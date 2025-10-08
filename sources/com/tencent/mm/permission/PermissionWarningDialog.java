package com.tencent.mm.permission;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMBaseActivity;
import com.tencent.mm.ui.widget.dialog.a0;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.mm.ui.widget.dialog.g0;
import com.tencent.mm.ui.widget.dialog.r1;
import tw4.m9;

/* loaded from: classes9.dex */
public class PermissionWarningDialog extends MMBaseActivity {

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f68187h = 0;

    /* renamed from: f, reason: collision with root package name */
    public final DialogInterface.OnCancelListener f68188f = new c(this);

    /* renamed from: g, reason: collision with root package name */
    public g0 f68189g = null;

    public final boolean F6() {
        if (getIntent() == null) {
            m2.e("MicroMsg.PermissionWarningDialog", "Intent is null", null);
            return false;
        }
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            m2.e("MicroMsg.PermissionWarningDialog", "invalid params", null);
            return false;
        }
        int i16 = extras.getInt("warning_type", 0);
        DialogInterface.OnCancelListener onCancelListener = this.f68188f;
        if (1 == i16) {
            com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
            aVar.f198315a = extras.getString("warning_title");
            aVar.f198335s = extras.getString("warning_content");
            aVar.f198338v = c05.b.a(this).getString(R.string.f46426vj);
            aVar.E = new d(this);
            aVar.G = onCancelListener;
            g0 g0Var = new g0(this, R.style.f50314wd);
            g0Var.e(aVar);
            a0 a0Var = aVar.f198329m;
            if (a0Var != null) {
                a0Var.a(g0Var.f198412r);
            }
            this.f68189g = g0Var;
            g0Var.setCanceledOnTouchOutside(false);
            this.f68189g.show();
        } else if (2 == i16) {
            int i17 = c4.f198366n;
            b4 b4Var = new b4(this);
            b4Var.f198353c = getString(R.string.f46488mj5);
            b4Var.f198359i = new e(this);
            b4Var.f198358h = onCancelListener;
            b4Var.c();
        } else {
            if (3 != i16) {
                return false;
            }
            r1 r1Var = new r1(this);
            r1Var.a(false);
            r1Var.g(getString(R.string.f46447w5));
            r1Var.j(getString(R.string.f46428vl));
            r1Var.n(getString(R.string.f46448w6));
            r1Var.b(new f(this));
            r1Var.o();
        }
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        if (F6()) {
            return;
        }
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        g0 g0Var = this.f68189g;
        if (g0Var != null) {
            g0Var.dismiss();
            this.f68189g = null;
        }
        if (F6()) {
            return;
        }
        finish();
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
