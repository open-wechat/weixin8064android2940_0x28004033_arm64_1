package com.tencent.mm.plugin.appbrand.utils;

import android.util.Base64;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class u3 {
    public static ByteBuffer a(ByteBuffer byteBuffer) {
        return (byteBuffer == null || byteBuffer.isDirect() || !byteBuffer.hasArray()) ? byteBuffer : e(byteBuffer.array());
    }

    public static void b(com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str) {
        HashMap map = new HashMap();
        map.put(StateEvent.Name.MESSAGE, "convert native buffer parameter fail, event=" + str + ", error=native buffer exceed size limit");
        map.put("stack", "");
        lVar.g("onError", new JSONObject(map).toString());
    }

    public static final t3 c(com.tencent.mm.plugin.appbrand.jsruntime.t tVar, com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var, JSONObject jSONObject, s3 s3Var) throws JSONException {
        t3 t3Var = t3.OK;
        if (tVar == null || jSONObject == null) {
            Object[] objArr = new Object[2];
            objArr[0] = Boolean.valueOf(tVar == null);
            objArr[1] = Boolean.valueOf(jSONObject == null);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NativeBufferUtil", "processNativeBufferToJs fail, invalid argument, jsruntime is null:[%b], data is null:[%b]", objArr);
            return t3Var;
        }
        s3 s3Var2 = s3Var == null ? new s3() : s3Var;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(s3Var2.f85305d);
        if (jSONArrayOptJSONArray == null) {
            return t3Var;
        }
        jSONObject.remove(s3Var2.f85305d);
        int length = jSONArrayOptJSONArray.length();
        int iCapacity = 0;
        for (int i16 = 0; i16 < length; i16++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i16);
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString(s3Var2.f85306e);
                if (!x8.K0(strOptString)) {
                    int iOptInt = jSONObjectOptJSONObject.optInt(s3Var2.f85307f, -1);
                    if (iOptInt == -1) {
                        try {
                            String strOptString2 = jSONObjectOptJSONObject.optString(s3Var2.f85308g, "");
                            if (x8.K0(strOptString2)) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NativeBufferUtil", "processNativeBufferFromJs base64 is null", null);
                                jSONObject.put(strOptString, ByteBuffer.allocate(0));
                            } else {
                                jSONObject.put(strOptString, ByteBuffer.wrap(Base64.decode(strOptString2.getBytes(Charset.forName(rv.f32703b)), 2)));
                            }
                        } catch (JSONException e16) {
                            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NativeBufferUtil", "processNativeBufferFromJs JSONException :%s", e16.getMessage());
                        }
                    } else {
                        com.tencent.mm.plugin.appbrand.jsruntime.v vVar = (com.tencent.mm.plugin.appbrand.jsruntime.v) tVar.r0(com.tencent.mm.plugin.appbrand.jsruntime.v.class);
                        if (vVar == null) {
                            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NativeBufferUtil", "processNativeBufferFromJs bufferAddon is null, not support", null);
                        } else {
                            ByteBuffer byteBufferT0 = j0Var == null ? vVar.t0(iOptInt, false) : j0Var.y(strOptString, vVar, iOptInt);
                            if (byteBufferT0 == null) {
                                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NativeBufferUtil", "processNativeBufferFromJs byteBuffer is null", null);
                            } else {
                                byteBufferT0.position(0);
                                jSONObject.put(strOptString, byteBufferT0);
                                iCapacity += byteBufferT0.capacity();
                            }
                        }
                    }
                }
            }
        }
        if (iCapacity <= s3Var2.f85309h) {
            return t3Var;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NativeBufferUtil", "processNativeBufferFromJs fail, size exceed limit, bufferSize = %d, limit = %d", Integer.valueOf(iCapacity), Integer.valueOf(s3Var2.f85309h));
        return t3.FAIL_SIZE_EXCEED_LIMIT;
    }

    public static final t3 d(com.tencent.mm.plugin.appbrand.jsruntime.t tVar, Map map, s3 s3Var) {
        int iP;
        t3 t3Var = t3.OK;
        int iCapacity = 0;
        if (tVar == null || map == null) {
            Object[] objArr = new Object[2];
            objArr[0] = Boolean.valueOf(tVar == null);
            objArr[1] = Boolean.valueOf(map == null);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NativeBufferUtil", "processNativeBufferToJs fail, invalid argument, jsruntime is null:[%b], map is null:[%b]", objArr);
            return t3Var;
        }
        if (s3Var == null) {
            s3Var = new s3();
        }
        com.tencent.mm.plugin.appbrand.jsruntime.v vVar = (com.tencent.mm.plugin.appbrand.jsruntime.v) tVar.r0(com.tencent.mm.plugin.appbrand.jsruntime.v.class);
        JSONArray jSONArray = new JSONArray();
        Iterator it = map.entrySet().iterator();
        boolean z16 = false;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value != null && (value instanceof ByteBuffer)) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(s3Var.f85306e, str);
                    if (vVar == null || (iP = vVar.P()) == -1) {
                        jSONObject.put(s3Var.f85308g, new String(Base64.encode(zc1.h.a((ByteBuffer) value), 2), StandardCharsets.UTF_8));
                    } else {
                        ByteBuffer byteBuffer = (ByteBuffer) value;
                        vVar.a0(iP, byteBuffer);
                        jSONObject.put(s3Var.f85307f, iP);
                        iCapacity += byteBuffer.capacity();
                    }
                    jSONArray.put(jSONObject);
                    z16 = true;
                } catch (JSONException e16) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NativeBufferUtil", "processNativeBuffer JSONException :%s", e16.getMessage());
                    z16 = z16;
                }
                it.remove();
            }
        }
        if (iCapacity > s3Var.f85309h) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NativeBufferUtil", "bufferSize exceed the limit, bufferSize = %d, limit = %d", Integer.valueOf(iCapacity), Integer.valueOf(s3Var.f85309h));
            return t3.FAIL_SIZE_EXCEED_LIMIT;
        }
        if (z16) {
            map.put(s3Var.f85305d, jSONArray);
        }
        return t3Var;
    }

    public static ByteBuffer e(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bArr.length);
        byteBufferAllocateDirect.put(bArr, 0, bArr.length);
        byteBufferAllocateDirect.rewind();
        return byteBufferAllocateDirect;
    }
}
