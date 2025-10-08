package com.tencent.mm.plugin.fav.ui;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMBaseActivity;

/* loaded from: classes6.dex */
public class FavTipsUI extends MMBaseActivity {
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
        aVar.f198315a = getString(R.string.f47143cb5);
        aVar.f198335s = getString(R.string.f47141cb3) + "\n\n" + getString(R.string.f47142cb4);
        aVar.f198338v = c05.b.a(this).getString(R.string.f47140cb2);
        aVar.E = new q6(this);
        aVar.G = new r6(this);
        com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(this, R.style.f50314wd);
        g0Var.e(aVar);
        com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
        if (a0Var != null) {
            a0Var.a(g0Var.f198412r);
        }
        g0Var.show();
    }
}
