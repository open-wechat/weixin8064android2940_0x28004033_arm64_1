package com.tencent.mm.plugin.game.luggage.jsapi;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONArray;
import org.json.JSONException;

@ve0.a
/* loaded from: classes.dex */
class q implements com.tencent.mm.ipcinvoker.j {
    private q() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        Bundle bundle = (Bundle) obj;
        String string = bundle.getString("appId");
        String string2 = bundle.getString("keys");
        if (bundle.getBoolean("clearAllData")) {
            xi4.c.c().d().x0(string);
        } else if (!x8.K0(string2)) {
            try {
                xi4.c.c().d().G0(string, new JSONArray(string2));
            } catch (JSONException unused) {
            }
        }
        rVar.a(null);
    }
}
