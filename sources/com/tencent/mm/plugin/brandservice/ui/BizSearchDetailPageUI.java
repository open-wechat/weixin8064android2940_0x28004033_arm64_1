package com.tencent.mm.plugin.brandservice.ui;

import android.view.Menu;
import ck1.g;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.tools.j7;
import com.tencent.mm.ui.tools.k7;

/* loaded from: classes12.dex */
public class BizSearchDetailPageUI extends MMActivity implements j7 {

    /* renamed from: e */
    public k7 f88538e;

    /* renamed from: f */
    public BizSearchResultItemContainer f88539f;

    /* renamed from: g */
    public long f88540g;

    /* renamed from: h */
    public String f88541h;

    /* renamed from: i */
    public int f88542i;

    /* renamed from: m */
    public int f88543m;

    /* renamed from: n */
    public int f88544n;

    /* renamed from: o */
    public final Runnable f88545o = new g(this);

    @Override // com.tencent.mm.ui.tools.j7
    public void I0() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void J1() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void O5() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void P4(String str) {
        if (x8.K0(str)) {
            return;
        }
        String strTrim = str.trim();
        if (strTrim.equals(this.f88541h)) {
            return;
        }
        Runnable runnable = this.f88545o;
        x3.l(runnable);
        this.f88541h = strTrim;
        x3.i(runnable, 400L);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.l0;
    }

    @Override // com.tencent.mm.ui.tools.j7
    public boolean h5(String str) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0154  */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r13) {
        /*
            Method dump skipped, instructions count: 363
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.brandservice.ui.BizSearchDetailPageUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.MMActivity, androidx.activity.ComponentActivity, android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        k7 k7Var = this.f88538e;
        if (k7Var == null) {
            return true;
        }
        k7Var.j(this, menu);
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        k7 k7Var = this.f88538e;
        if (k7Var != null) {
            k7Var.a();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        k7 k7Var = this.f88538e;
        if (k7Var == null) {
            return true;
        }
        k7Var.m(this, menu);
        return true;
    }
}
