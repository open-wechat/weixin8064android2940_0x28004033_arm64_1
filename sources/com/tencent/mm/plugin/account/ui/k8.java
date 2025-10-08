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
public class k8 implements com.tencent.mm.sdk.platformtools.v3 {

    /* renamed from: a, reason: collision with root package name */
    public JSONObject f69660a = null;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MMFBLoginUI f69661b;

    public k8(MMFBLoginUI mMFBLoginUI) {
        this.f69661b = mMFBLoginUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.v3
    public boolean a() {
        MMFBLoginUI mMFBLoginUI = this.f69661b;
        Bundle bundle = new Bundle();
        bundle.putString("fields", "name,picture.type(large)");
        try {
            String strF = mMFBLoginUI.f69160e.f("me", bundle, "GET");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FacebookLoginUI", "result json %s", strF);
            this.f69660a = new JSONObject(strF);
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FacebookLoginUI", e16, "get name and picture error!", new Object[0]);
            tw4.e1.r(mMFBLoginUI, "Retrieve Failed, Error Format!", "");
            return true;
        }
    }

    @Override // com.tencent.mm.sdk.platformtools.v3
    public boolean b() {
        MMFBLoginUI mMFBLoginUI = this.f69661b;
        if (this.f69660a == null) {
            return true;
        }
        try {
            Intent intent = new Intent(mMFBLoginUI, (Class<?>) RegByMobileRegAIOUI.class);
            intent.putExtra("third_app_token", mMFBLoginUI.f69160e.f196073a.toString());
            intent.putExtra("register_title", mMFBLoginUI.getString(R.string.bkx));
            intent.putExtra("register_nick_name", this.f69660a.getString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME));
            intent.putExtra("register_avatar", ((JSONObject) this.f69660a.get("picture")).getJSONObject("data").getString("url"));
            MMFBLoginUI mMFBLoginUI2 = this.f69661b;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(mMFBLoginUI2, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/MMFBLoginUI$2", "onPostExecute", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            mMFBLoginUI2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(mMFBLoginUI2, "com/tencent/mm/plugin/account/ui/MMFBLoginUI$2", "onPostExecute", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            ThirdAppRegisterStruct thirdAppRegisterStruct = mMFBLoginUI.f69166n;
            thirdAppRegisterStruct.f58311d = 1L;
            thirdAppRegisterStruct.f58312e = 4L;
            thirdAppRegisterStruct.k();
            mMFBLoginUI.finish();
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FacebookLoginUI", e16, "parse json error!", new Object[0]);
            tw4.e1.r(mMFBLoginUI, "Retrieve Failed, Error Format!", "");
            return true;
        }
    }
}
