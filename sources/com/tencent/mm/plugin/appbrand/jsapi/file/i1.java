package com.tencent.mm.plugin.appbrand.jsapi.file;

import com.tencent.mm.plugin.appbrand.appstorage.i3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import gl.d4;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class i1 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 778;
    private static final String NAME = "private_fileSystemConvert";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiPrivateFileSystem", "hy: %s %s", NAME, jSONObject.toString());
        String strOptString = jSONObject.optString("operationType", "");
        if (strOptString.equalsIgnoreCase("getAbsolutePath")) {
            String strOptString2 = jSONObject.optString(d4.COL_LOCALID);
            if (x8.K0(strOptString2)) {
                lVar.a(i16, o(String.format("fail: parmas error %s", jSONObject.toString())));
                return;
            }
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, strOptString2);
                if (strOptString2.contains("wxfile://")) {
                    r6 absoluteFile = lVar.getFileSystem().getAbsoluteFile(strOptString2);
                    if (absoluteFile == null) {
                        lVar.a(i16, o("fail:file doesn't exist"));
                        lVar.a(i16, o(String.format("fail: %s not exists", strOptString2)));
                        return;
                    }
                    jSONObject2.put(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, absoluteFile.o());
                }
                lVar.a(i16, jSONObject2.toString());
                return;
            } catch (JSONException e16) {
                lVar.a(i16, o(String.format("fail: error %s", e16.getMessage())));
                return;
            }
        }
        if (!strOptString.equalsIgnoreCase("getWxFilePath")) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.JsApiPrivateFileSystem", "hy: invalid operate type: %s", strOptString);
            lVar.a(i16, o(String.format("fail: not valid operate type: %s", strOptString)));
            return;
        }
        try {
            String strOptString3 = jSONObject.optString(DownloadInfo.FILENAME);
            if (x8.K0(strOptString3)) {
                strOptString3 = "private_fileSystemConvert_" + System.currentTimeMillis();
            }
            String strOptString4 = jSONObject.optString("mimeType");
            boolean zOptBoolean = jSONObject.optBoolean("autoDeleteIfExists", true);
            if (x8.K0(strOptString4)) {
                lVar.a(i16, o(String.format("fail: parmas error %s", jSONObject.toString())));
                return;
            }
            String str = strOptString3 + "." + strOptString4;
            String strC = C(lVar, str);
            if (x8.K0(strC)) {
                lVar.a(i16, o("fail: getAbsoluteFile failed"));
                return;
            }
            if (zOptBoolean && w6.k(strC)) {
                w6.h(strC);
            }
            String strS = w6.s(strC);
            w6.v(strS);
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiPrivateFileSystem", "hy: getWxFilePath, fileName: %s, relativeFilePath: %s, relativeFileName: %s, parentAbsolutePath: %s!", strOptString3, str, strC, strS);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, strC);
            jSONObject3.put(d4.COL_LOCALID, "wxfile://clientdata/" + str);
            lVar.a(i16, jSONObject3.toString());
        } catch (JSONException e17) {
            lVar.a(i16, o(String.format("fail: error %s", e17.getMessage())));
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrand.JsApiPrivateFileSystem", e17, "hy: json error!", new Object[0]);
        }
    }

    public final String C(com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str) {
        if (lVar == null || x8.K0(str)) {
            Object[] objArr = new Object[2];
            objArr[0] = Boolean.valueOf(lVar == null);
            objArr[1] = str;
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiPrivateFileSystem", "hy: param error %b, %s", objArr);
            return null;
        }
        f2 f2Var = (f2) lVar.getFileSystem();
        if (f2Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiPrivateFileSystem", "hy: fs is null", null);
            return null;
        }
        String strConcat = ((i3) f2Var.a("wxfile://clientdata")).f71817d;
        if (!strConcat.endsWith("/")) {
            strConcat = strConcat.concat("/");
        }
        r6 r6Var = new r6(strConcat + ".nomedia");
        if (!r6Var.m()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiPrivateFileSystem", "hy: no nomedia file. trigger new", null);
            try {
                r6Var.k();
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrand.JsApiPrivateFileSystem", e16, "hy: create no media file failed!", new Object[0]);
            }
        }
        return strConcat + str;
    }
}
