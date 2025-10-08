package n03;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import ph5.d0;
import ph5.x0;

/* loaded from: classes12.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final List f307918a;

    /* renamed from: b, reason: collision with root package name */
    public final String f307919b;

    /* renamed from: c, reason: collision with root package name */
    public final String f307920c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f307921d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f307922e;

    /* renamed from: f, reason: collision with root package name */
    public final String f307923f;

    /* renamed from: g, reason: collision with root package name */
    public final String f307924g;

    /* renamed from: h, reason: collision with root package name */
    public final String f307925h;

    /* renamed from: i, reason: collision with root package name */
    public final JSONObject f307926i;

    public f(JSONObject params, String kvKey) {
        kotlin.jvm.internal.o.g(params, "params");
        kotlin.jvm.internal.o.g(kvKey, "kvKey");
        JSONArray jSONArrayOptJSONArray = params.optJSONArray("aidList");
        jSONArrayOptJSONArray = jSONArrayOptJSONArray == null ? new JSONArray() : jSONArrayOptJSONArray;
        ji5.k kVarL = ji5.p.l(0, jSONArrayOptJSONArray.length());
        ArrayList arrayList = new ArrayList(d0.q(kVarL, 10));
        Iterator it = kVarL.iterator();
        while (it.hasNext()) {
            arrayList.add(jSONArrayOptJSONArray.getString(((x0) it).b()));
        }
        this.f307918a = arrayList;
        u uVar = v.f307965e;
        this.f307919b = params.optString("wallet", "cn");
        this.f307920c = params.optString("storeActionName");
        this.f307921d = params.optBoolean("requireDeviceUnlock");
        this.f307922e = params.optBoolean("requireDeviceScreenOn");
        this.f307923f = params.optString("storeAppId");
        this.f307924g = params.optString("payHomePage");
        this.f307925h = kvKey;
        this.f307926i = params;
    }
}
