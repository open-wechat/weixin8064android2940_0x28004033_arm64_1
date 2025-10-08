package com.tencent.mm.plugin.appbrand.jsapi.file;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public class u2 extends l {
    @Override // com.tencent.mm.plugin.appbrand.jsapi.file.l
    public v b(com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str, JSONObject jSONObject) {
        com.tencent.mm.plugin.appbrand.appstorage.i1 i1VarMkdir = lVar.getFileSystem().mkdir(str, jSONObject.optBoolean("recursive", false));
        int iOrdinal = i1VarMkdir.ordinal();
        if (iOrdinal == 0) {
            return new v("ok", new Object[0]);
        }
        if (iOrdinal == 3) {
            return new v("fail no such file or directory \"%s\"", str);
        }
        if (iOrdinal == 4) {
            return new v("fail permission denied, open \"%s\"", str);
        }
        if (iOrdinal == 5) {
            return new v("fail file already exists \"%s\"", str);
        }
        return new v("fail " + i1VarMkdir.name(), new Object[0]);
    }
}
