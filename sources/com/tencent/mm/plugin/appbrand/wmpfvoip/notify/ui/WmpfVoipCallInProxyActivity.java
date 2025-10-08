package com.tencent.mm.plugin.appbrand.wmpfvoip.notify.ui;

import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Window;
import bv4.n0;
import com.tencent.mm.booter.notification.x;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import ed3.g;
import fb0.e;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import te1.t;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/wmpfvoip/notify/ui/WmpfVoipCallInProxyActivity;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class WmpfVoipCallInProxyActivity extends MMActivity {
    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String stringExtra;
        super.onCreate(bundle);
        oj.g0(this);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        if (getIntent() == null) {
            finish();
            return;
        }
        m2.j("MicroMsg.WmpfVoipCallInProxyActivity", "onCreate", null);
        m2.j("MicroMsg.WMPFVoip.WmpfVoipWindowFlags", "add, activity: " + this, null);
        Window window = getWindow();
        if (window != null) {
            window.addFlags(6815744);
        }
        Intent intent = getIntent();
        String appId = intent != null ? intent.getStringExtra("extra_appid") : null;
        Intent intent2 = getIntent();
        String stringExtra2 = intent2 != null ? intent2.getStringExtra("extra_enter_path") : null;
        Intent intent3 = getIntent();
        Integer numValueOf = intent3 != null ? Integer.valueOf(intent3.getIntExtra("version_type", 0)) : null;
        o.d(numValueOf);
        int iIntValue = numValueOf.intValue();
        Intent intent4 = getIntent();
        Long lValueOf = intent4 != null ? Long.valueOf(intent4.getLongExtra("calling_instance_id", -1L)) : null;
        o.d(lValueOf);
        long jLongValue = lValueOf.longValue();
        Intent intent5 = getIntent();
        Integer numValueOf2 = intent5 != null ? Integer.valueOf(intent5.getIntExtra("extra_enter_scene", 2)) : null;
        o.d(numValueOf2);
        numValueOf2.intValue();
        Intent intent6 = getIntent();
        if (intent6 == null || (stringExtra = intent6.getStringExtra("extra_roomid")) == null) {
            stringExtra = "";
        }
        Intent intent7 = getIntent();
        long longExtra = intent7 != null ? intent7.getLongExtra("extra_msg_id", -1L) : -1L;
        Intent intent8 = getIntent();
        int intExtra = intent8 != null ? intent8.getIntExtra("extra_create_time", -1) : -1;
        if (!(appId == null || appId.length() == 0)) {
            if (!(stringExtra2 == null || stringExtra2.length() == 0)) {
                o.g(appId, "appId");
                g0.INSTANCE.c(28142, stringExtra, 6, appId, Long.valueOf(longExtra), Long.valueOf(intExtra));
                t.f363833a.a(this, appId, stringExtra2, iIntValue, jLongValue, new ue1.o(appId, jLongValue, this));
                if (((e) n0.c(e.class)) != null) {
                    ((x) g.f220516a).f(41);
                    return;
                }
                return;
            }
        }
        m2.j("MicroMsg.WmpfVoipCallInProxyActivity", "appId or enterPath is null", null);
        finish();
    }
}
