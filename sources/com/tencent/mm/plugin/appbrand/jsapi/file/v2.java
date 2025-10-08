package com.tencent.mm.plugin.appbrand.jsapi.file;

import com.tencent.mm.plugin.appbrand.appstorage.BrotliJNI;
import java.nio.ByteBuffer;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class v2 extends l {
    @Override // com.tencent.mm.plugin.appbrand.jsapi.file.l
    public v b(com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str, JSONObject jSONObject) {
        if (lVar.getFileSystem() == null) {
            return new v("fail no file system", new Object[0]);
        }
        String strOptString = jSONObject.optString("compressionAlgorithm");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.UnitReadCompressedFile", "call, path %s, compressionAlgorithm %s", str, strOptString);
        zc1.e0 e0Var = new zc1.e0();
        com.tencent.mm.plugin.appbrand.appstorage.i1 file = lVar.getFileSystem().readFile(str, e0Var);
        if (file != com.tencent.mm.plugin.appbrand.appstorage.i1.OK) {
            int iOrdinal = file.ordinal();
            if (iOrdinal == 4) {
                return new v("fail permission denied, open \"%s\"", str);
            }
            if (iOrdinal == 6) {
                return new v("fail no such file \"%s\"", str);
            }
            if (iOrdinal == 10) {
                return new v("fail \"%s\" is not a regular file", str);
            }
            return new v("fail " + file.name(), new Object[0]);
        }
        if (!strOptString.equals("br")) {
            return new v("fail invalid compressionAlgorithm \"%s\"", strOptString);
        }
        UnitReadCompressedFile$BrotliJNILibrary.INST.ensureNativeLibraryLoaded();
        byte[] bArrDecompress = BrotliJNI.decompress((ByteBuffer) e0Var.f443487a);
        if (bArrDecompress == null) {
            return new v("fail brotli decompress file \"%s\"", str);
        }
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bArrDecompress.length);
        byteBufferAllocateDirect.put(bArrDecompress);
        v vVar = new v("ok", new Object[0]);
        ((HashMap) vVar.f76510a).put("data", byteBufferAllocateDirect);
        return vVar;
    }
}
