package com.tencent.mm.plugin.game.luggage.jsapi;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class j0 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ zc.b f131270d;

    public j0(l0 l0Var, zc.b bVar) {
        this.f131270d = bVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) throws JSONException {
        Bundle bundle = (Bundle) obj;
        String string = bundle.getString("value");
        String string2 = bundle.getString("weight");
        long j16 = bundle.getLong("expireTime");
        String string3 = bundle.getString(DownloadInfo.FILENAME);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("weight", string2);
            jSONObject.put("expireTime", j16);
            if (!x8.K0(string)) {
                jSONObject.put("value", string);
            } else if (!x8.K0(string3)) {
                jSONObject.put("value", xi4.c.c().b(string3));
            }
        } catch (JSONException unused) {
        }
        boolean zHas = jSONObject.has("value");
        zc.b bVar = this.f131270d;
        if (zHas) {
            bVar.e(jSONObject);
        } else {
            bVar.a();
        }
    }
}
