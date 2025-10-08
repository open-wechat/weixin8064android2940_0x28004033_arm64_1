package com.tencent.mm.wallet_core.ui;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.preference.MMPreference;
import java.util.regex.Pattern;

@tw4.a(3)
/* loaded from: classes10.dex */
public abstract class WalletPreferenceUI extends MMPreference implements w95.f {

    /* renamed from: e */
    public w95.b0 f200736e = null;

    /* renamed from: f */
    public w95.g f200737f = null;

    /* renamed from: g */
    public com.tencent.mm.wallet_core.h f200738g = null;

    public w95.b0 M6() {
        if (this.f200736e == null) {
            this.f200736e = new w95.b0(this, this);
        }
        return this.f200736e;
    }

    public abstract boolean N6(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var);

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        fixStatusbar(true);
        super.onCreate(bundle);
        setStatusColor();
        w95.b0 b0Var = new w95.b0(this, this);
        this.f200736e = b0Var;
        b0Var.c(385);
        this.f200736e.c(1518);
        if (getLayoutId() > 0) {
            Pattern pattern = r1.f200865a;
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        this.f200736e.i(385);
        this.f200736e.i(1518);
        this.f200736e = null;
        super.onDestroy();
    }

    @Override // w95.f
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var, boolean z16) {
        if (N6(i16, i17, str, n1Var) || i17 == 0) {
            return;
        }
        if (x8.K0(str)) {
            str = getString(R.string.kkk);
        }
        tw4.e1.F(this, str, null, false, new a2(this));
    }

    public void setStatusColor() {
        setActionbarColor(getActionbarColor());
    }
}
