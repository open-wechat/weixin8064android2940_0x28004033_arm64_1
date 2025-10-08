package com.tencent.mm.plugin.game.luggage.jsapi;

import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import org.json.JSONObject;

@ve0.a
/* loaded from: classes12.dex */
public class s2 implements com.tencent.mm.ipcinvoker.j {
    public final long a(String str) {
        long jGenDataUuid = 0;
        if (x8.K0(str)) {
            return 0L;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            com.tencent.mm.plugin.lite.s sVar = new com.tencent.mm.plugin.lite.s();
            sVar.d(new r2(this, jSONObject));
            LiteAppCenter.OpenExtraData openExtraData = new LiteAppCenter.OpenExtraData();
            openExtraData.store = sVar;
            jGenDataUuid = LiteAppCenter.genDataUuid();
            LiteAppCenter.setOpenExtraData(jGenDataUuid, openExtraData);
            return jGenDataUuid;
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiOpenGameUrlWithExtraWebView", e16, "", new Object[0]);
            return jGenDataUuid;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00a4 A[Catch: Exception -> 0x00f3, TryCatch #0 {Exception -> 0x00f3, blocks: (B:3:0x0017, B:5:0x0031, B:6:0x003a, B:9:0x004a, B:11:0x0055, B:14:0x005c, B:16:0x006e, B:15:0x0069, B:17:0x0072, B:19:0x0086, B:21:0x0092, B:24:0x009a, B:28:0x00a4, B:29:0x00c5), top: B:35:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c5 A[Catch: Exception -> 0x00f3, TRY_LEAVE, TryCatch #0 {Exception -> 0x00f3, blocks: (B:3:0x0017, B:5:0x0031, B:6:0x003a, B:9:0x004a, B:11:0x0055, B:14:0x005c, B:16:0x006e, B:15:0x0069, B:17:0x0072, B:19:0x0086, B:21:0x0092, B:24:0x009a, B:28:0x00a4, B:29:0x00c5), top: B:35:0x0017 }] */
    @Override // com.tencent.mm.ipcinvoker.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void invoke(java.lang.Object r20, com.tencent.mm.ipcinvoker.r r21) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.luggage.jsapi.s2.invoke(java.lang.Object, com.tencent.mm.ipcinvoker.r):void");
    }
}
