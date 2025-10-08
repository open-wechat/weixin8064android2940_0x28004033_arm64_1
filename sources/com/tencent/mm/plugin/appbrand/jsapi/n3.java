package com.tencent.mm.plugin.appbrand.jsapi;

import android.app.Activity;
import android.content.Context;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class n3 extends f {
    private static final int CTRL_INDEX = 959;
    private static final String NAME = "addVideoToFavorites";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.vfs.r6 absoluteFile;
        com.tencent.mm.vfs.r6 absoluteFile2;
        if (lVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiAddVideoToFavorites", "invoke, env is null", null);
            return;
        }
        Context f139119d = lVar.getF139119d();
        Activity activity = f139119d instanceof Activity ? (Activity) f139119d : null;
        if (activity == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiAddVideoToFavorites", "invoke, activity is null", null);
            lVar.a(i16, o("fail:activity is null"));
            return;
        }
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiAddVideoToFavorites", "invoke, data is null", null);
            lVar.a(i16, o("fail:data is null"));
            return;
        }
        String strOptString = jSONObject.optString("videoPath");
        if (strOptString == null || strOptString.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiAddVideoToFavorites", "invoke, videoPath is empty", null);
            lVar.a(i16, o("fail:videoPath is empty"));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiAddVideoToFavorites", "invoke, videoPath: " + strOptString, null);
        com.tencent.mm.plugin.appbrand.appstorage.t1 fileSystem = lVar.getFileSystem();
        String strO = (fileSystem == null || (absoluteFile2 = fileSystem.getAbsoluteFile(strOptString)) == null) ? null : absoluteFile2.o();
        if (strO == null || strO.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiAddVideoToFavorites", "invoke, videoPath is illegal", null);
            lVar.a(i16, o("fail:videoPath is illegal"));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiAddVideoToFavorites", "invoke, realVideoPath: " + strO, null);
        String strOptString2 = jSONObject.optString("thumbPath");
        com.tencent.mm.plugin.appbrand.appstorage.t1 fileSystem2 = lVar.getFileSystem();
        String strO2 = (fileSystem2 == null || (absoluteFile = fileSystem2.getAbsoluteFile(strOptString2)) == null) ? null : absoluteFile.o();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiAddVideoToFavorites", "invoke, thumbPath: " + strOptString2 + ", realThumbPath: " + strO2, null);
        ((rd5.t0) rd5.t0.f344539d).g(new m3(this, activity, strO, strO2, lVar, i16));
    }
}
