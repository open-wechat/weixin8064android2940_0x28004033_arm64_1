package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.ThirdAppRegisterStruct;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class wi implements com.tencent.mm.sdk.platformtools.v3 {

    /* renamed from: a, reason: collision with root package name */
    public JSONObject f69936a = null;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WelcomeActivity f69937b;

    public wi(WelcomeActivity welcomeActivity) {
        this.f69937b = welcomeActivity;
    }

    @Override // com.tencent.mm.sdk.platformtools.v3
    public boolean a() {
        WelcomeActivity welcomeActivity = this.f69937b;
        Bundle bundle = new Bundle();
        bundle.putString("fields", "name,picture.type(large)");
        try {
            String strF = welcomeActivity.f69384f.f("me", bundle, "GET");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WelcomeActivity", "result json %s", strF);
            this.f69936a = new JSONObject(strF);
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WelcomeActivity", e16, "get name and picture error!", new Object[0]);
            if (com.tencent.mm.sdk.platformtools.a0.c()) {
                return true;
            }
            tw4.e1.r(welcomeActivity, "Retrieve Failed, Error Format!", "");
            return true;
        }
    }

    @Override // com.tencent.mm.sdk.platformtools.v3
    public boolean b() {
        WelcomeActivity welcomeActivity = this.f69937b;
        if (this.f69936a != null) {
            try {
                Intent intent = new Intent(welcomeActivity, (Class<?>) RegByMobileRegAIOUI.class);
                intent.putExtra("third_app_token", welcomeActivity.f69384f.f196073a.toString());
                intent.putExtra("reg_3d_app_type", 1);
                intent.putExtra("register_title", welcomeActivity.getString(R.string.bkx));
                intent.putExtra("register_nick_name", this.f69936a.getString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME));
                intent.putExtra("register_avatar", ((JSONObject) this.f69936a.get("picture")).getJSONObject("data").getString("url"));
                intent.addFlags(603979776);
                WelcomeActivity welcomeActivity2 = this.f69937b;
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(welcomeActivity2, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/WelcomeActivity$8", "onPostExecute", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                welcomeActivity2.startActivity((Intent) arrayList.get(0));
                ie0.a.f(welcomeActivity2, "com/tencent/mm/plugin/account/ui/WelcomeActivity$8", "onPostExecute", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                ThirdAppRegisterStruct thirdAppRegisterStruct = welcomeActivity.f69385g;
                thirdAppRegisterStruct.f58311d = 1L;
                thirdAppRegisterStruct.f58312e = 3L;
                thirdAppRegisterStruct.k();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WelcomeActivity", e16, "parse json error!", new Object[0]);
                if (!com.tencent.mm.sdk.platformtools.a0.c()) {
                    tw4.e1.r(welcomeActivity, "Retrieve Failed, Error Format!", "");
                }
            }
        }
        return true;
    }
}
