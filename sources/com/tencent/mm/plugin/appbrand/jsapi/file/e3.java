package com.tencent.mm.plugin.appbrand.jsapi.file;

import com.tencent.mm.plugin.appbrand.utils.s3;
import com.tencent.mm.plugin.appbrand.utils.u3;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class e3 extends l {
    @Override // com.tencent.mm.plugin.appbrand.jsapi.file.l
    public v b(com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str, JSONObject jSONObject) throws JSONException {
        InputStream byteArrayInputStream;
        u uVar;
        boolean zOptBoolean = jSONObject.optBoolean("append", false);
        String strOptString = jSONObject.optString("encoding");
        u3.c(lVar.getF139120e(), null, jSONObject, (s3) lVar.b(s3.class));
        Object objOpt = jSONObject.opt("data");
        if (objOpt instanceof String) {
            if (x8.K0(strOptString)) {
                uVar = (u) ((HashMap) t.f76343a).get("utf8");
            } else {
                uVar = (u) ((HashMap) t.f76343a).get(strOptString.toLowerCase());
                if (uVar == null) {
                    return new v("fail invalid encoding", new Object[0]);
                }
            }
            try {
                byteArrayInputStream = new ue.a(uVar.decode((String) objOpt));
            } catch (Exception e16) {
                return new v("fail " + e16.getMessage(), new Object[0]);
            }
        } else if (objOpt instanceof ByteBuffer) {
            byteArrayInputStream = new ue.a((ByteBuffer) objOpt);
        } else {
            if (objOpt != null) {
                return new v("fail invalid data", new Object[0]);
            }
            if (zOptBoolean) {
                return new v("ok", new Object[0]);
            }
            byteArrayInputStream = new ByteArrayInputStream(new byte[0]);
        }
        com.tencent.mm.plugin.appbrand.appstorage.i1 i1VarWriteFile = lVar.getFileSystem().writeFile(str, byteArrayInputStream, zOptBoolean);
        int iOrdinal = i1VarWriteFile.ordinal();
        if (iOrdinal == 0) {
            return new v("ok", new Object[0]);
        }
        if (iOrdinal == 10) {
            return new v("fail \"%s\" is not a regular file", str);
        }
        if (iOrdinal == 15) {
            return new v("fail the maximum size of the file storage limit is exceeded", new Object[0]);
        }
        if (iOrdinal == 3) {
            return new v("fail no such file or directory, open \"%s\"", str);
        }
        if (iOrdinal == 4) {
            return new v("fail permission denied, open \"%s\"", str);
        }
        if (iOrdinal == 5) {
            return new v("fail illegal operation on a directory, open \"%s\"", str);
        }
        if (iOrdinal == 6) {
            return new v("fail no such file \"%s\"", str);
        }
        return new v("fail " + i1VarWriteFile.name(), new Object[0]);
    }
}
