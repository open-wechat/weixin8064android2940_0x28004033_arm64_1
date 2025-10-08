package com.tencent.mm.plugin.lite.jsapi.comms;

import java.util.HashMap;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class q4 implements hu0.m0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HashMap f135157a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ JSONObject f135158b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n4 f135159c;

    public q4(n4 n4Var, HashMap map, JSONObject jSONObject) {
        this.f135159c = n4Var;
        this.f135157a = map;
        this.f135158b = jSONObject;
    }

    @Override // hu0.m0
    public void a(hu0.j1 j1Var) throws JSONException {
        JSONObject jSONObject = this.f135158b;
        Objects.toString(j1Var.f264993a);
        hu0.i1 i1Var = j1Var.f264993a;
        int iOrdinal = i1Var.ordinal();
        HashMap map = this.f135157a;
        n4 n4Var = this.f135159c;
        if (iOrdinal != 3) {
            if (iOrdinal == 4) {
                dm.g gVar = j1Var.f264998f;
                if (gVar != null) {
                    try {
                        jSONObject.put("cdnthumburl", gVar.field_fileId);
                        jSONObject.put("cdnthumbmd5", gVar.field_filemd5);
                        jSONObject.put("cdnthumblength", gVar.field_thumbimgLength);
                        jSONObject.put("cdnthumbaeskey", gVar.field_aesKey);
                        n4Var.f135113h.put("oldImageInfo", jSONObject.toString());
                    } catch (JSONException e16) {
                        com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiSendAppMessage", e16.getMessage(), null);
                    }
                    map.put("oldImageInfo", jSONObject.toString());
                }
                n4Var.y(n4Var.f135113h, map);
                return;
            }
            if (iOrdinal != 16 && iOrdinal != 17) {
                switch (iOrdinal) {
                }
            }
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(23449, n4Var.A(n4Var.f135112g, String.format("[uploadOldImageInfo] upload cdn error with action %s", i1Var)));
        n4Var.y(n4Var.f135113h, map);
    }
}
