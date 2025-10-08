package com.tencent.mm.plugin.appbrand.message.ui;

import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import j11.w0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/message/ui/PCWxaLaunchNotifyProxyActivity;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class PCWxaLaunchNotifyProxyActivity extends MMActivity {
    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m2.j("MicroMsg.PCWxaLaunchNotifyProxyActivity", "onCreate", null);
        oj.g0(this);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        if (getIntent() == null) {
            finish();
            return;
        }
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("appid") : null;
        Intent intent2 = getIntent();
        String stringExtra2 = intent2 != null ? intent2.getStringExtra("enter_path") : null;
        Intent intent3 = getIntent();
        Integer numValueOf = intent3 != null ? Integer.valueOf(intent3.getIntExtra("version_type", 0)) : null;
        o.d(numValueOf);
        int iIntValue = numValueOf.intValue();
        Intent intent4 = getIntent();
        String stringExtra3 = intent4 != null ? intent4.getStringExtra("sceneNote") : null;
        Intent intent5 = getIntent();
        String stringExtra4 = intent5 != null ? intent5.getStringExtra("system_popup_text") : null;
        if (!(stringExtra == null || stringExtra.length() == 0)) {
            if (!(stringExtra2 == null || stringExtra2.length() == 0)) {
                w0 w0Var = new w0();
                w0Var.f275952b = stringExtra;
                w0Var.f275954c = iIntValue;
                w0Var.f275968l = stringExtra3;
                w0Var.f275960f = stringExtra2;
                w0Var.f275967k = 1392;
                w0Var.f275963g0 = stringExtra4;
                ((oc) ((b5) n0.c(b5.class))).Ia(a3.f181960a, w0Var);
                m2.j("MicroMsg.PCWxaLaunchNotifyProxyActivity", "launchCommon2 appId:" + stringExtra + ", versionType:" + iIntValue + ", enterPath:" + stringExtra2 + ", sceneNote:" + stringExtra3, null);
                finish();
                m2.j("MicroMsg.PCWxaLaunchNotifyProxyActivity", "finish PCWxaLaunchNotifyProxyActivity", null);
                return;
            }
        }
        m2.j("MicroMsg.PCWxaLaunchNotifyProxyActivity", "appId or enterPath is null", null);
        finish();
    }
}
