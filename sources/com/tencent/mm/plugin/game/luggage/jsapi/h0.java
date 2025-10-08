package com.tencent.mm.plugin.game.luggage.jsapi;

import android.os.Bundle;
import com.tencent.mm.autogen.events.GameCommOperationEvent;
import com.tencent.mm.sdk.platformtools.x8;
import dl.ke;
import dl.le;
import org.json.JSONException;
import org.json.JSONObject;

@ve0.a
/* loaded from: classes.dex */
class h0 implements com.tencent.mm.ipcinvoker.j {
    private h0() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) throws JSONException {
        Bundle bundle = (Bundle) obj;
        int i16 = bundle.getInt("cmd");
        String string = bundle.getString("param");
        Bundle bundle2 = new Bundle();
        if (i16 == 10002) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("webpageCount", 1);
            } catch (JSONException unused) {
            }
            bundle2.putString("backResult", jSONObject.toString());
        } else {
            GameCommOperationEvent gameCommOperationEvent = new GameCommOperationEvent();
            le leVar = gameCommOperationEvent.f51704h;
            ke keVar = gameCommOperationEvent.f51703g;
            keVar.f213413a = i16;
            keVar.f213414b = string;
            keVar.f213415c = com.tencent.mm.sdk.platformtools.a3.f181960a;
            gameCommOperationEvent.e();
            try {
                if (x8.K0(leVar.f213503a)) {
                    bundle2.putString("backResult", "");
                } else {
                    bundle2.putString("backResult", new JSONObject(leVar.f213503a).toString());
                }
            } catch (JSONException unused2) {
            }
        }
        rVar.a(bundle2);
    }
}
