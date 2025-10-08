package com.tencent.mm.plugin.backup.bakoldlogic.bakoldpcui;

import android.os.Bundle;
import android.os.Looper;
import android.view.KeyEvent;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.MMWizardActivity;

/* loaded from: classes14.dex */
public class BakToPcUI extends MMWizardActivity implements ng1.p {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f87078m = 0;

    /* renamed from: g, reason: collision with root package name */
    public Button f87080g;

    /* renamed from: h, reason: collision with root package name */
    public Button f87081h;

    /* renamed from: f, reason: collision with root package name */
    public int f87079f = -1;

    /* renamed from: i, reason: collision with root package name */
    public final q3 f87082i = new q3(Looper.getMainLooper());

    @Override // ng1.q
    public void b(int i16) {
        this.f87082i.post(new z(this, i16));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44271jf;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.adf);
        setBackBtn(new v(this));
        Button button = (Button) findViewById(R.id.aby);
        this.f87080g = button;
        button.setOnClickListener(new w(this));
        Button button2 = (Button) findViewById(R.id.abw);
        this.f87081h = button2;
        button2.setOnClickListener(new x(this));
        ((TextView) findViewById(R.id.f40049ac3)).setText(ng1.a.h().k().f311126o);
        ((TextView) findViewById(R.id.f40050ac4)).setText(ng1.a.h().k().f311127p);
    }

    @Override // com.tencent.mm.ui.MMWizardActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getIntent().getExtras().getBoolean("MMWizardActivity.WIZARD_ROOT_KILLSELF", false)) {
            return;
        }
        initView();
        int i16 = ng1.a.h().k().f311125n;
        this.f87079f = i16;
        m2.j("MicroMsg.BakToPcUI", "BakToPcUI auth onCreate nowCmd:%d", Integer.valueOf(i16));
        ng1.a.h().k().f311119e = this;
        if (this.f87079f == 0) {
            this.f87080g.setEnabled(true);
            this.f87081h.setEnabled(true);
        } else {
            this.f87080g.setEnabled(false);
            this.f87081h.setEnabled(false);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m2.j("MicroMsg.BakToPcUI", "BakToPcUI auth onDestroy nowCmd:%d", Integer.valueOf(this.f87079f));
        ng1.a.h().k().f311119e = null;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyDown(i16, keyEvent);
        }
        ng1.a.h().j().f311093c = 3;
        ng1.a.h().j().a();
        ng1.a.h().k().e(1);
        N6(1);
        return true;
    }
}
