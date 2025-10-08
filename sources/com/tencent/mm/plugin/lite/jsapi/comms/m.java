package com.tencent.mm.plugin.lite.jsapi.comms;

import android.util.Base64;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.pointers.PByteArray;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.sdk.platformtools.x8;
import java.nio.charset.Charset;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class m extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        if (jSONObject == null) {
            this.f134947f.a("fail: data is null");
            return;
        }
        String strOptString = jSONObject.optString("rqt");
        if (x8.K0(strOptString)) {
            this.f134947f.a("fail: dataIn is null");
            return;
        }
        byte[] bytes = strOptString.getBytes(Charset.forName(rv.f32703b));
        PInt pInt = new PInt();
        PInt pInt2 = new PInt();
        PByteArray pByteArray = new PByteArray();
        if (!xc3.r.INSTANCE.w1(1, bytes, 0, bytes.length, pInt, pInt2, pByteArray)) {
            com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiCalRqt", "calrqt, connot calculate hash of rqt data.", null);
            this.f134947f.a("fail");
            return;
        }
        HashMap map = new HashMap(5);
        map.put("k1", Integer.valueOf(pInt.value));
        map.put("k2", Integer.valueOf(pInt2.value));
        map.put("data", Base64.encodeToString(pByteArray.value, 2));
        this.f134947f.c(map);
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 0;
    }
}
