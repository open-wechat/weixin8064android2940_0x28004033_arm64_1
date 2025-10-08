package n03;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class e {
    public e(kotlin.jvm.internal.i iVar) {
    }

    public final List a() {
        String[] strArrB;
        r4 r4Var = s03.q.f351356a;
        r4 r4Var2 = s03.q.f351356a;
        if (r4Var2 == null) {
            strArrB = new String[0];
        } else {
            strArrB = r4Var2.b();
            if (strArrB == null) {
                strArrB = new String[0];
            }
        }
        m2.j(g.f307929i, "mmkv getallkeys=" + strArrB, null);
        Iterator itA = kotlin.jvm.internal.c.a(strArrB);
        ArrayList arrayList = new ArrayList();
        while (true) {
            kotlin.jvm.internal.b bVar = (kotlin.jvm.internal.b) itA;
            if (!bVar.hasNext()) {
                return arrayList;
            }
            String str = (String) bVar.next();
            if (g.f307928h.d(str)) {
                JSONObject jSONObjectC = c(str, "{}");
                try {
                    f fVar = new f(jSONObjectC, str);
                    m2.j(g.f307929i, "get RegisterData from mmkv, aids=" + fVar.f307918a + ", key=" + str, null);
                    arrayList.add(fVar);
                } catch (JSONException unused) {
                    m2.e(g.f307929i, "parse register option error, option=" + jSONObjectC, null);
                }
            } else {
                m2.j(g.f307929i, "invalid hce register key=".concat(str), null);
            }
        }
    }

    public final String b(String uin, String liteAppId) {
        kotlin.jvm.internal.o.g(uin, "uin");
        kotlin.jvm.internal.o.g(liteAppId, "liteAppId");
        return uin + '_' + liteAppId;
    }

    public final JSONObject c(String key, String defaultVal) throws JSONException {
        r4 r4Var = s03.q.f351356a;
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(defaultVal, "defaultVal");
        r4 r4Var2 = s03.q.f351356a;
        String string = r4Var2.getString(key, defaultVal);
        if (string != null) {
            defaultVal = string;
        }
        JSONObject jSONObject = new JSONObject(defaultVal);
        if (jSONObject.length() != 0 && !jSONObject.has("wallet")) {
            try {
                u uVar = v.f307965e;
                jSONObject.put("wallet", "cn");
                String string2 = jSONObject.toString();
                kotlin.jvm.internal.o.f(string2, "toString(...)");
                r4Var2.putString(key, string2);
            } catch (JSONException unused) {
            }
        }
        return jSONObject;
    }

    public final f d(String uin, String liteAppId) {
        kotlin.jvm.internal.o.g(uin, "uin");
        kotlin.jvm.internal.o.g(liteAppId, "liteAppId");
        return new f(c(b(uin, liteAppId), "{}"), b(uin, liteAppId));
    }

    public final boolean e(String uin, String liteAppId, v walletType) {
        kotlin.jvm.internal.o.g(uin, "uin");
        kotlin.jvm.internal.o.g(liteAppId, "liteAppId");
        kotlin.jvm.internal.o.g(walletType, "walletType");
        try {
            JSONObject jSONObjectC = c(b(uin, liteAppId), "{}");
            if (jSONObjectC.length() == 0) {
                return false;
            }
            u uVar = v.f307965e;
            String strOptString = jSONObjectC.optString("wallet");
            kotlin.jvm.internal.o.f(strOptString, "optString(...)");
            return uVar.a(strOptString) == walletType;
        } catch (JSONException unused) {
            return false;
        }
    }
}
