package vt0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class h {

    /* renamed from: a */
    public static final h f385975a = new h();

    /* renamed from: b */
    public static final List f385976b = ph5.c0.i("wx57f75d9ad73fa413", "wxb9fdcb9fdba754f3", "wxc954aec3c98f03e5");

    /* renamed from: c */
    public static final List f385977c = ph5.c0.i("gh_dbe35d1f01ff@app", "gh_143c22d410e7@app", "gh_1067e1418cf5@app");

    public final Object a(String str, String str2) {
        if (x8.K0(str) || x8.K0(str2)) {
            m2.e("MicroMsg.AppBrandLiteGameUtil", "getLiteGameInfoJsonValue error, liteGameInfo:" + str + ", fieldName:" + str2, null);
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has(str2)) {
                return jSONObject.get(str2);
            }
            return null;
        } catch (JSONException e16) {
            m2.n("MicroMsg.AppBrandLiteGameUtil", e16, "", new Object[0]);
            return null;
        }
    }

    public final boolean b(String str, String str2) {
        return ph5.n0.M(f385977c, str) || ph5.n0.M(f385976b, str2);
    }
}
