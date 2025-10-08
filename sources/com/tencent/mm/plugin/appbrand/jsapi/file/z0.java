package com.tencent.mm.plugin.appbrand.jsapi.file;

import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class z0 {
    public z0(kotlin.jvm.internal.i iVar) {
    }

    public final com.tencent.mm.plugin.appbrand.jsapi.i0 a(com.tencent.mm.plugin.appbrand.y yVar, String TAG, JSONObject jSONObject) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(yVar, "<this>");
        kotlin.jvm.internal.o.g(TAG, "TAG");
        String strOptString = jSONObject != null ? jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_FILENAME) : null;
        com.tencent.mm.sdk.platformtools.m2.j(TAG, "invokeSync with filename:" + strOptString + ", appId:" + yVar.getAppId(), null);
        if (strOptString == null || strOptString.length() == 0) {
            return new com.tencent.mm.plugin.appbrand.jsapi.i0("fail:invalid data", new Object[0]);
        }
        ICommLibReader iCommLibReaderZ = yVar.z();
        if (iCommLibReaderZ == null) {
            com.tencent.mm.sdk.platformtools.m2.e(TAG, "invokeSync get NULL reader, appId:" + yVar.getAppId(), null);
            return new com.tencent.mm.plugin.appbrand.jsapi.i0("fail:internal error", new Object[0]);
        }
        InputStream inputStreamA = iCommLibReaderZ.a(strOptString);
        if (inputStreamA == null) {
            com.tencent.mm.sdk.platformtools.m2.e(TAG, "invokeSync filename(" + strOptString + ") not found, appId:" + yVar.getAppId(), null);
            return new com.tencent.mm.plugin.appbrand.jsapi.i0("fail:file doesn't exist", new Object[0]);
        }
        try {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(inputStreamA.available());
            if (inputStreamA instanceof ue.a) {
                byteBufferAllocateDirect.put(((ue.a) inputStreamA).f372511d);
            } else {
                byteBufferAllocateDirect.put(ByteBuffer.wrap(zc1.h.b(inputStreamA)));
            }
            kotlin.jvm.internal.o.d(byteBufferAllocateDirect);
            com.tencent.mm.plugin.appbrand.jsapi.i0 i0Var = new com.tencent.mm.plugin.appbrand.jsapi.i0("ok", new Object[0]);
            ((HashMap) i0Var.f76510a).put("arrayBuffer", byteBufferAllocateDirect);
            ai5.b.a(inputStreamA, null);
            return i0Var;
        } finally {
        }
    }
}
