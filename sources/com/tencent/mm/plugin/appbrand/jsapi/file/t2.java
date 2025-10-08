package com.tencent.mm.plugin.appbrand.jsapi.file;

import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class t2 extends l {
    @Override // com.tencent.mm.plugin.appbrand.jsapi.file.l
    public v b(com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str, JSONObject jSONObject) {
        com.tencent.mm.plugin.appbrand.appstorage.i1 i1VarIsdir = lVar.getFileSystem().isdir(str);
        int iOrdinal = i1VarIsdir.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 6) {
                return new v("fail no such file or directory \"%s\"", str);
            }
            if (iOrdinal != 8) {
                return new v("fail " + i1VarIsdir.name(), new Object[0]);
            }
        }
        v vVar = new v("ok", new Object[0]);
        ((HashMap) vVar.f76510a).put("result", Boolean.valueOf(i1VarIsdir == com.tencent.mm.plugin.appbrand.appstorage.i1.OK));
        return vVar;
    }
}
