package com.tencent.mm.feature.finder.live;

import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.z9;
import dz0.a7;
import org.json.JSONException;
import org.json.JSONObject;
import x52.nl;

@cv4.b
/* loaded from: classes6.dex */
public final class o1 extends bv4.w implements s00.s0 {
    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void aa() {
        /*
            r4 = this;
            r0 = 0
            qb2.nc r1 = qb2.nc.f334681a     // Catch: java.lang.Throwable -> L22
            java.lang.String r1 = "Finder.FinderLiveService"
            java.lang.String r2 = "changeToPortraitFromExternal"
            r3 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r3)     // Catch: java.lang.Throwable -> L22
            com.tencent.mm.plugin.finder.live.view.k0 r1 = qb2.nc.f334687d     // Catch: java.lang.Throwable -> L22
            if (r1 == 0) goto L17
            boolean r1 = r1.isLandscape()     // Catch: java.lang.Throwable -> L22
            r2 = 1
            if (r1 != r2) goto L17
            goto L18
        L17:
            r2 = r0
        L18:
            if (r2 == 0) goto L2e
            com.tencent.mm.plugin.finder.live.view.k0 r1 = qb2.nc.f334687d     // Catch: java.lang.Throwable -> L22
            if (r1 == 0) goto L2e
            r1.forceScreenToPortrait()     // Catch: java.lang.Throwable -> L22
            goto L2e
        L22:
            r1 = move-exception
            java.lang.Object[] r0 = new java.lang.Object[r0]
            int r2 = uk.b.f373543a
            java.lang.String r2 = "MicroMsg.FinderLiveExternalService"
            java.lang.String r3 = "Fail to call FinderLiveService.changeToPortraitFromExternal()"
            com.tencent.mm.sdk.platformtools.m2.n(r2, r1, r3, r0)
        L2e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.feature.finder.live.o1.aa():void");
    }

    public boolean da(JSONObject data, int i16, String componentAppId) throws JSONException {
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(componentAppId, "componentAppId");
        if (kotlin.jvm.internal.o.b(data.optString("mode"), "halfPage")) {
            JSONObject jSONObjectOptJSONObject = data.optJSONObject(WxaLiteAppInfo.KEY_EXTRA_DATA);
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("anchor_game_panel")) {
                ((a7) ((m00.k0) bv4.n0.c(m00.k0.class))).getClass();
                if (((Number) ((o32.g) ((oh5.n) nl.f420584w5).getValue()).p()).intValue() > 0) {
                    JSONObject jSONObject = new JSONObject(data.toString());
                    jSONObject.put("vType", i16);
                    jSONObject.put("componentAppId", componentAppId);
                    String PROCESS_MAIN = z9.f182649a;
                    kotlin.jvm.internal.o.f(PROCESS_MAIN, "PROCESS_MAIN");
                    com.tencent.mm.ipcinvoker.f.a(PROCESS_MAIN, new IPCString(jSONObject.toString()), new m1(), n1.f62971d);
                    return true;
                }
            }
        }
        return false;
    }
}
