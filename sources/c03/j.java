package c03;

import android.content.Intent;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.plugin.lite.api.p;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class j extends p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        m2.j("LiteAppJsApiOpenGamePluginSettingPage", "invoke openGamePluginSettingPage", null);
        Intent intent = new Intent();
        intent.putExtra("Contact_User", "gh_25d9ac85a4bc");
        intent.putExtra("key_wxgame_setting_from_scene", 3);
        oq4.l.j(c(), Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
        this.f134946e.d();
    }
}
