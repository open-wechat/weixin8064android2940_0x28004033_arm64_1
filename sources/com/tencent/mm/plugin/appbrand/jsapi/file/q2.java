package com.tencent.mm.plugin.appbrand.jsapi.file;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public class q2 extends l {
    @Override // com.tencent.mm.plugin.appbrand.jsapi.file.l
    public v b(com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str, JSONObject jSONObject) {
        return new v(lVar.getFileSystem().access(str) == com.tencent.mm.plugin.appbrand.appstorage.i1.OK ? "ok" : String.format("fail no such file or directory \"%s\"", str), new Object[0]);
    }
}
