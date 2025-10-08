package com.tencent.mm.plugin.appbrand.jsapi.file;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wcdb.core.Database;
import java.nio.ByteBuffer;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class x2 extends l {
    @Override // com.tencent.mm.plugin.appbrand.jsapi.file.l
    public v b(com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str, JSONObject jSONObject) {
        u uVar;
        long jOptLong;
        long j16;
        String strOptString = jSONObject.optString("encoding");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.UnitReadFile", "call, path %s, encoding %s", str, strOptString);
        if (x8.K0(strOptString)) {
            uVar = null;
        } else {
            uVar = (u) ((HashMap) t.f76343a).get(strOptString.toLowerCase());
            if (uVar == null) {
                return new v("fail invalid encoding", new Object[0]);
            }
        }
        u uVar2 = uVar;
        if (jSONObject.has("position") || jSONObject.has("length")) {
            long jOptLong2 = jSONObject.optLong("position", 0L);
            jOptLong = jSONObject.optLong("length", Database.DictDefaultMatchValue);
            j16 = jOptLong2;
        } else {
            j16 = Long.MIN_VALUE;
            jOptLong = Long.MIN_VALUE;
        }
        zc1.e0 e0Var = new zc1.e0();
        com.tencent.mm.plugin.appbrand.appstorage.i1 file = (j16 == Long.MIN_VALUE || jOptLong == Long.MIN_VALUE) ? lVar.getFileSystem().readFile(str, e0Var) : lVar.getFileSystem().readFile(str, j16, jOptLong, e0Var);
        if (file == com.tencent.mm.plugin.appbrand.appstorage.i1.OK) {
            Object objA = e0Var.f443487a;
            if (uVar2 != null) {
                objA = uVar2.a((ByteBuffer) objA);
            }
            if (!(objA instanceof ByteBuffer)) {
                ue.a.a((ByteBuffer) e0Var.f443487a);
            }
            v vVar = new v("ok", new Object[0]);
            ((HashMap) vVar.f76510a).put("data", objA);
            return vVar;
        }
        int iOrdinal = file.ordinal();
        if (iOrdinal == 4) {
            return new v("fail permission denied, open \"%s\"", str);
        }
        if (iOrdinal == 6) {
            return new v("fail no such file \"%s\"", str);
        }
        switch (iOrdinal) {
            case 10:
                return new v("fail \"%s\" is not a regular file", str);
            case 11:
                return new v("fail the value of \"position\" is out of range", new Object[0]);
            case 12:
                return new v("fail the value of \"length\" is out of range", new Object[0]);
            default:
                return new v("fail " + file.name(), new Object[0]);
        }
    }
}
