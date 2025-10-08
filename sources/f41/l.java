package f41;

import org.json.JSONObject;
import wk5.i0;

/* loaded from: classes8.dex */
public final class l {
    public l(kotlin.jvm.internal.i iVar) {
    }

    public final m a(JSONObject json) {
        kotlin.jvm.internal.o.g(json, "json");
        n nVar = q.f225845g;
        String strOptString = json.optString("uuid");
        kotlin.jvm.internal.o.f(strOptString, "optString(...)");
        String strR = i0.r(strOptString, "-", "", false);
        int length = strR.length();
        byte[] bArr = new byte[length / 2];
        for (int i16 = 0; i16 < length; i16 += 2) {
            bArr[i16 / 2] = (byte) ((nVar.a(strR.charAt(i16)) << 4) | nVar.a(strR.charAt(i16 + 1)));
        }
        return new m(bArr, json.optInt("major"), json.optInt("minor"), json.optInt("measuredPower"));
    }
}
