package q23;

import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f332577d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(b1 b1Var) {
        super(0);
        this.f332577d = b1Var;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        m23.a aVar;
        Iterator<String> itKeys;
        Iterator<String> itKeys2;
        b43.g0 g0Var = b43.g0.f11874a;
        b1 b1Var = this.f332577d;
        j23.t tVar = b1Var.f332565p;
        if (tVar == null) {
            kotlin.jvm.internal.o.o("pkgManagement");
            throw null;
        }
        ByteBuffer byteBufferC = g0Var.c(tVar, "magicbrush.json");
        String str = b1Var.L;
        if (byteBufferC != null) {
            String string = StandardCharsets.UTF_8.decode(byteBufferC).toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            m2.j(str, "mbBizConfigInfo txt: ".concat(string), null);
            m23.a aVar2 = m23.a.f302064c;
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            try {
                JSONObject jSONObject = new JSONObject(string);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("plugins");
                if (jSONObjectOptJSONObject != null && (itKeys2 = jSONObjectOptJSONObject.keys()) != null) {
                    while (itKeys2.hasNext()) {
                        String next = itKeys2.next();
                        JSONObject jSONObject2 = jSONObjectOptJSONObject.getJSONObject(next);
                        kotlin.jvm.internal.o.d(next);
                        kotlin.jvm.internal.o.d(jSONObject2);
                        String string2 = jSONObject2.getString(ProviderConstants.API_COLNAME_FEATURE_VERSION);
                        kotlin.jvm.internal.o.f(string2, "getString(...)");
                        String string3 = jSONObject2.getString("provider");
                        kotlin.jvm.internal.o.f(string3, "getString(...)");
                        map.put(next, new m23.b(string2, wk5.i0.r(string3, "wx2f3fb5db9f226462", "MagicSclPublicService", false)));
                        jSONObjectOptJSONObject = jSONObjectOptJSONObject;
                    }
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("publicservices");
                if (jSONObjectOptJSONObject2 != null && (itKeys = jSONObjectOptJSONObject2.keys()) != null) {
                    while (itKeys.hasNext()) {
                        String next2 = itKeys.next();
                        JSONObject jSONObject3 = jSONObjectOptJSONObject2.getJSONObject(next2);
                        kotlin.jvm.internal.o.d(next2);
                        kotlin.jvm.internal.o.d(jSONObject3);
                        String string4 = jSONObject3.getString(ProviderConstants.API_COLNAME_FEATURE_VERSION);
                        kotlin.jvm.internal.o.f(string4, "getString(...)");
                        String string5 = jSONObject3.getString("provider");
                        kotlin.jvm.internal.o.f(string5, "getString(...)");
                        map2.put(next2, new m23.b(string4, wk5.i0.r(string5, "wx2f3fb5db9f226462", "MagicSclPublicService", false)));
                    }
                }
                aVar = new m23.a(map, map2);
            } catch (JSONException unused) {
                m2.j("MBBizConfigInfo", "generate biz config failed, src = ".concat(string), null);
                aVar = m23.a.f302064c;
            }
            if (aVar != null) {
                return aVar;
            }
        }
        m23.a aVar3 = m23.a.f302064c;
        m2.j(str, "Read MB config = " + aVar3, null);
        return aVar3;
    }
}
