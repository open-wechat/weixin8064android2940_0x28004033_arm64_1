package com.tencent.mm.plugin.appbrand.jsapi.offlinevoice;

import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.plugin.appbrand.jsapi.f;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.jsapi.offlinevoice.IPCSetCurrentPaySpeech;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.vfs.r6;
import g61.d;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class b extends f {
    public static final int CTRL_INDEX = 634;
    public static final String NAME = "setCurrentPaySpeech";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        String strO;
        m2.j("MicroMsg.OfflineVoice.JsApiSetCurrentPaySpeech", "invoke JsApiSetCurrentPaySpeech!", null);
        if (lVar == null) {
            m2.e("MicroMsg.OfflineVoice.JsApiSetCurrentPaySpeech", "fail:component is null", null);
            return;
        }
        if (lVar.getContext() == null) {
            m2.e("MicroMsg.OfflineVoice.JsApiSetCurrentPaySpeech", "fail:context is null", null);
            lVar.a(i16, o("fail\uff1aservice.getContext() is null "));
            return;
        }
        String strOptString = jSONObject.optString("dialectPackId");
        String strOptString2 = jSONObject.optString("tempFilePath");
        String strOptString3 = jSONObject.optString("md5Sum");
        String strOptString4 = jSONObject.optString(ProviderConstants.API_COLNAME_FEATURE_VERSION);
        boolean zOptBoolean = jSONObject.optBoolean("isOnlyDownload");
        if (x8.K0(strOptString2)) {
            strO = "";
        } else {
            r6 absoluteFile = lVar.getFileSystem().getAbsoluteFile(strOptString2);
            if (absoluteFile == null || !absoluteFile.m()) {
                m2.j("MicroMsg.OfflineVoice.JsApiSetCurrentPaySpeech", "fail:tempFile no exist", null);
                lVar.a(i16, o("fail:tempFile no exist"));
                return;
            }
            strO = absoluteFile.o();
        }
        d0.d(z9.f182649a, new IPCSetCurrentPaySpeech.IPCSetCurrentPaySpeechParam(strOptString, strOptString2, strO, zOptBoolean, strOptString3, strOptString4), IPCSetCurrentPaySpeech.class, new d(this, lVar, i16));
    }
}
