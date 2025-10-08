package com.tencent.mm.plugin.appbrand.jsapi.file;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public class a3 extends l {
    @Override // com.tencent.mm.plugin.appbrand.jsapi.file.l
    public v b(com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str, JSONObject jSONObject) {
        com.tencent.mm.plugin.appbrand.appstorage.i1 i1VarRmdir = lVar.getFileSystem().rmdir(str, jSONObject.optBoolean("recursive", false));
        int iOrdinal = i1VarRmdir.ordinal();
        if (iOrdinal == 0) {
            return new v("ok", new Object[0]);
        }
        if (iOrdinal != 3) {
            if (iOrdinal == 4) {
                return new v("fail permission denied, open \"%s\"", str);
            }
            if (iOrdinal != 6) {
                if (iOrdinal == 7) {
                    return new v("fail directory not empty", new Object[0]);
                }
                return new v("fail " + i1VarRmdir.name(), new Object[0]);
            }
        }
        return new v("fail no such file or directory \"%s\"", str);
    }
}
