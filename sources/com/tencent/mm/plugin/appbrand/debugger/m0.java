package com.tencent.mm.plugin.appbrand.debugger;

import android.content.Intent;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gl.d4;

/* loaded from: classes.dex */
public final class m0 implements e {
    @Override // com.tencent.mm.plugin.appbrand.debugger.e
    public void a(Intent intent) {
        String stringExtra = intent.getStringExtra(d4.COL_USERNAME);
        String stringExtra2 = intent.getStringExtra("appId");
        String stringExtra3 = intent.getStringExtra(ConstantsKinda.INTENT_LITEAPP_PATH);
        int iO = x8.O(intent.getStringExtra("versionType"), 0);
        int iO2 = x8.O(intent.getStringExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE), i51.c.CTRL_INDEX);
        String stringExtra4 = intent.getStringExtra("sceneNote");
        AppBrandStatObject appBrandStatObject = new AppBrandStatObject();
        appBrandStatObject.f82713f = iO2;
        appBrandStatObject.f82714g = stringExtra4;
        ((oc) ((b5) bv4.n0.c(b5.class))).Fa(a3.f181960a, stringExtra, stringExtra2, iO, 0, stringExtra3, appBrandStatObject);
    }

    @Override // com.tencent.mm.plugin.appbrand.debugger.e
    public String name() {
        return "LaunchApp";
    }
}
