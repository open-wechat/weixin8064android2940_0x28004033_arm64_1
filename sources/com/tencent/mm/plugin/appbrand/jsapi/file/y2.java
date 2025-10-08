package com.tencent.mm.plugin.appbrand.jsapi.file;

import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public final class y2 extends l {
    /* JADX WARN: Can't wrap try/catch for region: R(6:71|(7:(1:73)(2:74|(3:76|131|107)(1:77))|116|81|(1:83)|87|(2:94|(2:99|(2:101|(3:129|103|104)(2:105|134))(2:106|130))(2:98|133))(2:93|132)|107)|78|120|79|80) */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x02f7, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x02f8, code lost:
    
        r29 = r22;
     */
    @Override // com.tencent.mm.plugin.appbrand.jsapi.file.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.plugin.appbrand.jsapi.file.v b(com.tencent.mm.plugin.appbrand.jsapi.l r35, java.lang.String r36, org.json.JSONObject r37) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 807
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.jsapi.file.y2.b(com.tencent.mm.plugin.appbrand.jsapi.l, java.lang.String, org.json.JSONObject):com.tencent.mm.plugin.appbrand.jsapi.file.v");
    }

    public final v d(com.tencent.mm.plugin.appbrand.appstorage.i1 i1Var, String str) {
        int iOrdinal = i1Var.ordinal();
        if (iOrdinal == 2) {
            return new v("fail sdcard not mounted", new Object[0]);
        }
        if (iOrdinal == 3) {
            return new v("fail no such file or directory, open \"%s\"", str);
        }
        if (iOrdinal == 4) {
            return new v("fail permission denied, open \"%s\"", str);
        }
        return new v("fail " + i1Var.name(), new Object[0]);
    }

    public final void e(zc1.e0 e0Var, u uVar, zc1.e0 e0Var2, zc1.e0 e0Var3) {
        if (e0Var.f443487a == null || e0Var2.f443487a == null || e0Var3.f443487a == null) {
            return;
        }
        for (Map.Entry entry : ((Map) e0Var.f443487a).entrySet()) {
            HashMap map = new HashMap();
            if (uVar == null) {
                ((HashMap) ((v) e0Var2.f443487a).f76510a).put("file:" + ((String) entry.getKey()), entry.getValue());
                map.put("errMsg", "ok");
            } else {
                map.put("data", uVar.a((ByteBuffer) entry.getValue()));
                map.put("errMsg", "ok");
            }
            ((Map) e0Var3.f443487a).put("file:" + ((String) entry.getKey()), map);
        }
    }
}
