package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Bundle;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class p4 extends f {
    private static final int CTRL_INDEX = 983;
    private static final String NAME = "checkStrangerContactListIsFriend";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject data, int i16) {
        kotlin.jvm.internal.o.g(data, "data");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiCheckStrangerIsFriend", "invoke JsApiCheckStrangerIsFriend! " + data, null);
        if ((lVar != null ? lVar.getContext() : null) == null) {
            return;
        }
        Bundle bundle = new Bundle();
        JSONObject jSONObjectOptJSONObject = data.optJSONObject("data");
        bundle.putString(FFmpegMetadataRetriever.METADATA_KEY_DATE, jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.toString() : null);
        com.tencent.mm.ipcinvoker.d0.d(com.tencent.mm.sdk.platformtools.z9.f182649a, bundle, n4.class, new o4(lVar, i16, this));
    }
}
