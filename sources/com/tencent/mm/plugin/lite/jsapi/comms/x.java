package com.tencent.mm.plugin.lite.jsapi.comms;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/lite/jsapi/comms/x;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "com/tencent/mm/plugin/lite/jsapi/comms/u", "com/tencent/mm/plugin/lite/jsapi/comms/v", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class x extends com.tencent.mm.plugin.lite.api.p {

    /* renamed from: g, reason: collision with root package name */
    public static final u f135197g = new u(null);

    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LiteAppJsApiCompressImage", "fail:data is null", null);
            this.f134947f.a("fail:data is null");
            return;
        }
        String strOptString = jSONObject.optString("src");
        String strOptString2 = jSONObject.optString(gl.d4.COL_LOCALID);
        if (x8.K0(strOptString) && x8.K0(strOptString2)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LiteAppJsApiCompressImage", "fail:data localId is null", null);
            this.f134947f.a("fail:data localId is null");
            return;
        }
        if (x8.K0(strOptString)) {
            strOptString = ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Qb(str, this.f134946e.f335423a, strOptString2);
        }
        int iOptInt = jSONObject.optInt("quality", 80);
        if (iOptInt < 1 || iOptInt > 100) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LiteAppJsApiCompressImage", "invalid quality %d", Integer.valueOf(iOptInt));
            this.f134947f.a("invalid quality");
            return;
        }
        int iOptInt2 = jSONObject.optInt("compressedWidth", -1);
        int iOptInt3 = jSONObject.optInt("compressedHeight", -1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppJsApiCompressImage", "compressImage, quality:%d, src:%s", Integer.valueOf(iOptInt), strOptString);
        w wVar = new w(strOptString, iOptInt, iOptInt2, iOptInt3, this);
        String str2 = String.format(Locale.US, "AppBrandJsApiCompressImage[%s#%d]", Arrays.copyOf(new Object[]{strOptString, Integer.valueOf(iOptInt)}, 2));
        kotlin.jvm.internal.o.f(str2, "format(...)");
        ot4.d.c(wVar, str2, 10);
    }
}
