package com.tencent.mm.plugin.appbrand.jsapi.file;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class w2 extends l {
    @Override // com.tencent.mm.plugin.appbrand.jsapi.file.l
    public v b(com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str, JSONObject jSONObject) {
        LinkedList linkedList = new LinkedList();
        zc1.e0 e0Var = new zc1.e0();
        com.tencent.mm.plugin.appbrand.appstorage.i1 dir = lVar.getFileSystem().readDir(str, e0Var);
        ue.c.b(linkedList, (List) e0Var.f443487a);
        int iOrdinal = dir.ordinal();
        if (iOrdinal == 0) {
            JSONArray jSONArray = new JSONArray();
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                jSONArray.put(((com.tencent.mm.plugin.appbrand.appstorage.g1) it.next()).f71785a);
            }
            v vVar = new v("ok", new Object[0]);
            ((HashMap) vVar.f76510a).put("files", jSONArray);
            return vVar;
        }
        if (iOrdinal != 6) {
            if (iOrdinal == 8) {
                return new v("fail not a directory \"%s\"", str);
            }
            if (iOrdinal == 10) {
                return new v("fail \"%s\" is not a regular file", str);
            }
            if (iOrdinal != 3) {
                if (iOrdinal == 4) {
                    return new v("fail permission denied, open \"%s\"", str);
                }
                return new v("fail " + dir.name(), new Object[0]);
            }
        }
        return new v("fail no such file or directory \"%s\"", str);
    }
}
