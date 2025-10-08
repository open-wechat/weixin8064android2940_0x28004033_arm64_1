package com.tencent.mm.plugin.appbrand.jsapi.file;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public class c3 extends l {
    @Override // com.tencent.mm.plugin.appbrand.jsapi.file.l
    public v b(com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str, JSONObject jSONObject) {
        com.tencent.mm.plugin.appbrand.appstorage.i1 i1VarUnlink = lVar.getFileSystem().unlink(str);
        int iOrdinal = i1VarUnlink.ordinal();
        if (iOrdinal == 0) {
            return new v("ok", new Object[0]);
        }
        if (iOrdinal == 4) {
            return new v("fail permission denied, open \"%s\"", str);
        }
        if (iOrdinal == 6) {
            return new v("fail no such file or directory \"%s\"", str);
        }
        if (iOrdinal == 9) {
            return new v("fail operation not permitted, unlink \"%s\"", str);
        }
        return new v("fail " + i1VarUnlink.name(), new Object[0]);
    }
}
