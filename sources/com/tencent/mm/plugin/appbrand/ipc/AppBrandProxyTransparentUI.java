package com.tencent.mm.plugin.appbrand.ipc;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;

@tw4.a(7)
/* loaded from: classes11.dex */
public class AppBrandProxyTransparentUI extends MMActivity {
    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws ClassNotFoundException {
        super.onCreate(bundle);
        m2.j("MicroMsg.AppBrandProxyTransparentUI", "onCreate", null);
        oj.h0(getWindow());
        try {
            getIntent().getExtras().setClassLoader(Class.forName(getIntent().getStringExtra("task_class_name")).getClassLoader());
        } catch (ClassNotFoundException unused) {
            m2.e("MicroMsg.AppBrandProxyTransparentUI", "ClassNotFoundException", null);
            setResult(1);
            finish();
        }
        AppBrandProxyTransparentUIProcessTask appBrandProxyTransparentUIProcessTask = (AppBrandProxyTransparentUIProcessTask) getIntent().getParcelableExtra("task_object");
        String stringExtra = getIntent().getStringExtra("task_id");
        if (appBrandProxyTransparentUIProcessTask != null) {
            appBrandProxyTransparentUIProcessTask.d(this, new o(this, appBrandProxyTransparentUIProcessTask, stringExtra));
        } else {
            setResult(1);
            finish();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m2.j("MicroMsg.AppBrandProxyTransparentUI", "onDestroy", null);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void setMMOrientation() {
        int intExtra = getIntent().getIntExtra("orientation", -1);
        if (intExtra != -1) {
            setRequestedOrientation(intExtra);
        }
    }
}
