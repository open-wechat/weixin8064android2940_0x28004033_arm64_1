package f72;

import android.util.Base64;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class x {

    /* renamed from: c, reason: collision with root package name */
    public static final w f226337c = new w(null);

    /* renamed from: a, reason: collision with root package name */
    public final y62.k f226338a;

    /* renamed from: b, reason: collision with root package name */
    public final com.tencent.mm.plugin.lite.s f226339b;

    public x(y62.k controller, com.tencent.mm.plugin.lite.s liteAppStore) {
        kotlin.jvm.internal.o.g(controller, "controller");
        kotlin.jvm.internal.o.g(liteAppStore, "liteAppStore");
        this.f226338a = controller;
        this.f226339b = liteAppStore;
    }

    public final void a(long j16, int i16, m82.a it) throws JSONException {
        String str;
        kotlin.jvm.internal.o.g(it, "it");
        JSONObject jSONObject = new JSONObject();
        ch0.j jVar = it.f303331a;
        jSONObject.put("errType", jVar != null ? jVar.f23797e : -999);
        jSONObject.put("errCode", jVar != null ? jVar.f23798f : -999);
        if (jVar == null || (str = jVar.f23799g) == null) {
            str = "";
        }
        jSONObject.put("errMsg", str);
        this.f226339b.c(j16, i16, jSONObject.toString());
    }

    public final void b(long j16, int i16) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("result", 0);
        this.f226339b.c(j16, i16, jSONObject.toString());
    }

    public final void c(long j16, int i16, com.tencent.mm.protobuf.f pb6) throws JSONException {
        kotlin.jvm.internal.o.g(pb6, "pb");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("result", Base64.encodeToString(pb6.toByteArray(), 0));
        this.f226339b.c(j16, i16, jSONObject.toString());
    }

    public abstract boolean d(long j16, String str, Object obj, int i16);

    public abstract String e();
}
