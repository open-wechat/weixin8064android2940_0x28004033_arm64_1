package com.tencent.mm.plugin.backup.bakoldlogic.bakoldpcui;

import android.os.Bundle;
import android.os.Looper;
import android.view.KeyEvent;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.MMWizardActivity;

/* loaded from: classes14.dex */
public class BakFinishUI extends MMWizardActivity implements ng1.t {

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f87064h = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f87065f;

    /* renamed from: g, reason: collision with root package name */
    public final q3 f87066g = new q3(Looper.getMainLooper());

    @Override // ng1.q
    public void b(int i16) {
        this.f87066g.post(new i(this));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44273jh;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.adf);
        TextView textView = (TextView) findViewById(R.id.abx);
        int i16 = this.f87065f;
        if (6 == i16) {
            textView.setText(getString(R.string.adb));
        } else if (1 == i16) {
            textView.setText(getString(R.string.f46678ad3));
        }
        setBackBtn(new g(this));
    }

    @Override // com.tencent.mm.ui.MMWizardActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getIntent().getExtras().getBoolean("MMWizardActivity.WIZARD_ROOT_KILLSELF", false)) {
            return;
        }
        int intExtra = getIntent().getIntExtra("cmd", -1);
        this.f87065f = intExtra;
        m2.j("MicroMsg.BakFinishUI", "BakFinishUI onCreate nowCmd:%d", Integer.valueOf(intExtra));
        initView();
        ng1.a.h().k().f311121g = this;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ng1.a.h().k().f311121g = null;
        m2.j("MicroMsg.BakFinishUI", "BakFinishUI onDestroy nowCmd:%d", Integer.valueOf(this.f87065f));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyDown(i16, keyEvent);
        }
        ng1.a.h().k().f311128q = -1;
        N6(1);
        return true;
    }
}
