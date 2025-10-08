package com.tencent.mm.plugin.appbrand.jsapi.file;

import com.tencent.mm.vfs.r6;
import java.util.Locale;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class z2 extends l {
    @Override // com.tencent.mm.plugin.appbrand.jsapi.file.l
    public v b(com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str, JSONObject jSONObject) {
        com.tencent.mm.plugin.appbrand.appstorage.t1 fileSystem = lVar.getFileSystem();
        if (fileSystem == null) {
            return new v("fail:internal error", new Object[0]);
        }
        String strOptString = jSONObject.optString("newPath");
        Locale locale = Locale.US;
        String str2 = String.format(locale, "fail no such file or directory, rename \"%s\" -> \"%s\"", str, strOptString);
        String str3 = String.format(locale, "fail permission denied, rename \"%s\" -> \"%s\"", str, strOptString);
        if (!fileSystem.canRenameFile(str)) {
            return new v(str3, new Object[0]);
        }
        r6 absoluteFile = lVar.getFileSystem().getAbsoluteFile(str, true);
        if (absoluteFile == null || !absoluteFile.m()) {
            return new v(str2, new Object[0]);
        }
        if (com.tencent.mm.plugin.appbrand.appstorage.k1.a(absoluteFile)) {
            return new v("fail \"%s\" not a regular file", str);
        }
        com.tencent.mm.plugin.appbrand.appstorage.i1 i1VarCopyTo = lVar.getFileSystem().copyTo(strOptString, absoluteFile, true);
        int iOrdinal = i1VarCopyTo.ordinal();
        if (iOrdinal == 0) {
            return new v("ok", new Object[0]);
        }
        if (iOrdinal == 2) {
            return new v("fail sdcard not mounted", new Object[0]);
        }
        if (iOrdinal == 3) {
            return new v(str2, new Object[0]);
        }
        if (iOrdinal == 4) {
            return new v(str3, new Object[0]);
        }
        return new v("fail " + i1VarCopyTo.name(), new Object[0]);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.file.l
    public String c(JSONObject jSONObject) {
        return jSONObject.optString("oldPath");
    }
}
