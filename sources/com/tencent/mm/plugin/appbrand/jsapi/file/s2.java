package com.tencent.mm.plugin.appbrand.jsapi.file;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import java.nio.ByteBuffer;
import java.util.Locale;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class s2 extends l {
    @Override // com.tencent.mm.plugin.appbrand.jsapi.file.l
    public v b(com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str, JSONObject jSONObject) {
        com.tencent.mm.plugin.appbrand.appstorage.i1 i1VarWriteFile;
        String strOptString = jSONObject.optString("destPath");
        Locale locale = Locale.US;
        String str2 = String.format(locale, "fail no such file or directory, copyFile \"%s\" -> \"%s\"", str, strOptString);
        String str3 = String.format(locale, "fail permission denied, copyFile \"%s\" -> \"%s\"", str, strOptString);
        r6 absoluteFile = lVar.getFileSystem().getAbsoluteFile(str);
        boolean zCanSaveToLocal = lVar.getFileSystem().canSaveToLocal(str);
        if (absoluteFile != null && absoluteFile.m() && absoluteFile.x()) {
            if (com.tencent.mm.plugin.appbrand.appstorage.k1.a(absoluteFile)) {
                return new v("fail \"%s\" not a regular file", str);
            }
            i1VarWriteFile = lVar.getFileSystem().copyTo(strOptString, absoluteFile, false);
        } else {
            if (!zCanSaveToLocal) {
                return new v(str3, new Object[0]);
            }
            zc1.e0 e0Var = new zc1.e0();
            lVar.getFileSystem().readFile(str, e0Var);
            if (e0Var.f443487a == null) {
                return new v(str2, new Object[0]);
            }
            ue.a aVar = new ue.a((ByteBuffer) e0Var.f443487a);
            i1VarWriteFile = lVar.getFileSystem().writeFile(strOptString, aVar, false);
            x8.v1(aVar);
        }
        int iOrdinal = i1VarWriteFile.ordinal();
        if (iOrdinal == 0) {
            return new v("ok", new Object[0]);
        }
        if (iOrdinal == 10) {
            return new v("fail \"%s\" is not a regular file", strOptString);
        }
        if (iOrdinal == 15) {
            return new v("fail the maximum size of the file storage limit is exceeded", new Object[0]);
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
        if (iOrdinal == 5) {
            return new v("fail illegal operation on a directory, open \"%s\"", strOptString);
        }
        return new v("fail " + i1VarWriteFile.name(), new Object[0]);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.file.l
    public String c(JSONObject jSONObject) {
        return jSONObject.optString("srcPath");
    }
}
