package com.tencent.mm.plugin.appbrand.jsapi.file;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class w1 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 51;
    public static final String NAME = "saveFile";

    public static com.tencent.mm.plugin.appbrand.jsapi.i0 C(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject) {
        String strOptString = jSONObject.optString("tempFilePath");
        String strOptString2 = jSONObject.optString(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH);
        boolean zK0 = x8.K0(strOptString);
        f51.d dVar = f51.e.f225945g;
        if (zK0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiSaveFile", "temp localId is null or nil", null);
            return new com.tencent.mm.plugin.appbrand.jsapi.i0(dVar, new Object[0]);
        }
        r6 absoluteFile = lVar.getFileSystem().getAbsoluteFile(strOptString);
        if (absoluteFile == null || !absoluteFile.m()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiSaveFile", "fail tempFilePath file not exist", null);
            return new com.tencent.mm.plugin.appbrand.jsapi.i0(dVar, new Object[0]);
        }
        zc1.e0 e0Var = new zc1.e0();
        f51.d dVarD = D(lVar, absoluteFile, strOptString2, e0Var);
        HashMap map = new HashMap();
        if ("ok".equals(dVarD.f225938b)) {
            map.put("savedFilePath", e0Var.f443487a);
        }
        com.tencent.mm.plugin.appbrand.jsapi.i0 i0Var = new com.tencent.mm.plugin.appbrand.jsapi.i0(dVarD, new Object[0]);
        i0Var.a(map);
        return i0Var;
    }

    public static f51.d D(com.tencent.mm.plugin.appbrand.jsapi.l lVar, r6 r6Var, String str, zc1.e0 e0Var) {
        boolean z16;
        if (r6Var == null || !r6Var.m()) {
            return f51.e.f225939a;
        }
        com.tencent.mm.plugin.appbrand.appstorage.i1 i1VarIsdir = lVar.getFileSystem().isdir(str);
        if (i1VarIsdir != com.tencent.mm.plugin.appbrand.appstorage.i1.OK) {
            try {
                zc1.e0 e0Var2 = new zc1.e0();
                com.tencent.mm.plugin.appbrand.appstorage.i1 i1VarSaveFile = lVar.getFileSystem().saveFile(r6Var, str, e0Var2);
                if (e0Var != null) {
                    e0Var.f443487a = e0Var2.f443487a;
                }
                z16 = false;
                i1VarIsdir = i1VarSaveFile;
            } catch (Exception e16) {
                return new f51.d(-1, "fail:saveFile exception: " + e16.toString());
            }
        } else {
            z16 = true;
        }
        int iOrdinal = i1VarIsdir.ordinal();
        if (iOrdinal == 0) {
            return z16 ? new f51.d(1301003, String.format("%s, \"%s\"", "fail:illegal operation on a directory", str)) : f51.f.f225946a;
        }
        if (iOrdinal == 9) {
            return new f51.d(1301003, String.format("%s, \"%s\"", "fail:illegal operation on a directory", str));
        }
        if (iOrdinal == 15) {
            return f51.e.f225943e;
        }
        if (iOrdinal == 17) {
            return f51.e.f225942d;
        }
        if (iOrdinal == 3) {
            return new f51.d(1300002, String.format("%s, \"%s\"", "fail:No such file or directory", str));
        }
        if (iOrdinal == 4) {
            return f51.e.f225941c;
        }
        return new f51.d(-1, "fail " + i1VarIsdir.name());
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        j.f76312h.execute(new v1(this, lVar, jSONObject, i16));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public boolean z() {
        return true;
    }
}
