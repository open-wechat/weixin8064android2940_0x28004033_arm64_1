package com.tencent.mm.plugin.appbrand.jsapi.file;

import com.tencent.mm.plugin.appbrand.appstorage.FileStructStat;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class b3 extends l {
    public static Map d(FileStructStat fileStructStat, Map map) {
        map.put("mode", Integer.valueOf(fileStructStat.st_mode));
        map.put("size", Long.valueOf(fileStructStat.st_size));
        map.put("lastAccessedTime", Long.valueOf(fileStructStat.st_atime));
        map.put("lastModifiedTime", Long.valueOf(fileStructStat.st_mtime));
        return map;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.file.l
    public v b(com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str, JSONObject jSONObject) {
        boolean zOptBoolean = jSONObject.optBoolean("recursive", false);
        FileStructStat fileStructStat = new FileStructStat();
        com.tencent.mm.plugin.appbrand.appstorage.i1 i1VarStat = lVar.getFileSystem().stat(str, fileStructStat);
        int iOrdinal = i1VarStat.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 6 || iOrdinal == 3) {
                return new v("fail no such file or directory \"%s\"", str);
            }
            if (iOrdinal == 4) {
                return new v("fail permission denied, open \"%s\"", str);
            }
            return new v("fail " + i1VarStat.name(), new Object[0]);
        }
        if (!fileStructStat.isDirectory() || !zOptBoolean) {
            v vVar = new v("ok", new Object[0]);
            HashMap map = new HashMap();
            d(fileStructStat, map);
            vVar.b(map);
            return vVar;
        }
        LinkedList<com.tencent.mm.plugin.appbrand.appstorage.g2> linkedList = new LinkedList();
        com.tencent.mm.plugin.appbrand.appstorage.i1 i1VarStatDir = lVar.getFileSystem().statDir(str, linkedList);
        if (i1VarStatDir.ordinal() != 0) {
            return new v("fail " + i1VarStatDir.name(), new Object[0]);
        }
        v vVar2 = new v("ok", new Object[0]);
        for (com.tencent.mm.plugin.appbrand.appstorage.g2 g2Var : linkedList) {
            String str2 = g2Var.f71786d;
            HashMap map2 = new HashMap();
            d(g2Var, map2);
            ((HashMap) vVar2.f76510a).put(str2, map2);
        }
        return vVar2;
    }
}
