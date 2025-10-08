package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.autogen.mmdata.rpt.ThirdAppRegisterStruct;
import org.json.JSONException;

/* loaded from: classes11.dex */
public class si implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ WelcomeActivity f69824d;

    public si(WelcomeActivity welcomeActivity) {
        this.f69824d = welcomeActivity;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException {
        int itemId = menuItem.getItemId();
        WelcomeActivity welcomeActivity = this.f69824d;
        if (itemId == 1001) {
            GateWayMobileUI.f69032o.a(welcomeActivity, new Intent(welcomeActivity, (Class<?>) RegByMobileRegAIOUI.class));
        } else {
            if (itemId != 1002) {
                return;
            }
            ThirdAppRegisterStruct thirdAppRegisterStruct = welcomeActivity.f69385g;
            thirdAppRegisterStruct.f58311d = 1L;
            thirdAppRegisterStruct.f58312e = 2L;
            thirdAppRegisterStruct.k();
            com.tencent.mm.ui.mmfb.sdk.l lVar = new com.tencent.mm.ui.mmfb.sdk.l();
            welcomeActivity.f69384f = lVar;
            lVar.a(welcomeActivity, WelcomeActivity.f69382i, new xi(welcomeActivity));
        }
    }
}
