package com.tencent.mm.plugin.appbrand.jsapi;

import android.app.Activity;
import android.content.Context;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class i2 extends f {
    private static final int CTRL_INDEX = 958;
    private static final String NAME = "addFileToFavorites";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        String str;
        String str2;
        String str3;
        com.tencent.mm.vfs.r6 absoluteFile;
        if (lVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiAddFileToFavorites", "invoke, env is null", null);
            return;
        }
        Context f139119d = lVar.getF139119d();
        Activity activity = f139119d instanceof Activity ? (Activity) f139119d : null;
        if (activity == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiAddFileToFavorites", "invoke, activity is null", null);
            lVar.a(i16, o("fail:activity is null"));
            return;
        }
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiAddFileToFavorites", "invoke, data is null", null);
            lVar.a(i16, o("fail:data is null"));
            return;
        }
        String strOptString = jSONObject.optString(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH);
        if (strOptString == null || strOptString.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiAddFileToFavorites", "invoke, filePath is empty", null);
            lVar.a(i16, o("fail:filePath is empty"));
            return;
        }
        kotlin.jvm.internal.o.d(strOptString);
        String strC = wk5.i0.w(strOptString, "wxfile://", false) ? wm5.c.c(strOptString) : "";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiAddFileToFavorites", "invoke, filePath: " + strOptString + ", fileExt: " + strC, null);
        com.tencent.mm.plugin.appbrand.appstorage.t1 fileSystem = lVar.getFileSystem();
        String strO = (fileSystem == null || (absoluteFile = fileSystem.getAbsoluteFile(strOptString)) == null) ? null : absoluteFile.o();
        if (strO == null || strO.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiAddFileToFavorites", "invoke, filePath is illegal", null);
            lVar.a(i16, o("fail:filePath is illegal"));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiAddFileToFavorites", "invoke, realFilePath: " + strO, null);
        Object objOpt = jSONObject.opt(DownloadInfo.FILENAME);
        if (objOpt instanceof String) {
            str3 = (String) objOpt;
            str = strO;
            str2 = strC;
        } else {
            str = strO;
            str2 = strC;
            int iL = wk5.n0.L(strOptString, '/', 0, false, 6, null);
            if (iL == -1) {
                str3 = strOptString;
            } else {
                String strSubstring = strOptString.substring(iL + 1);
                kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                str3 = strSubstring;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiAddFileToFavorites", "invoke, fileName: " + str3, null);
        ((rd5.t0) rd5.t0.f344539d).g(new h2(this, activity, str, str2, str3, lVar, i16));
    }
}
