package ay;

import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import ox.m1;

/* loaded from: classes.dex */
public final class a implements m1 {

    /* renamed from: a, reason: collision with root package name */
    public final gy.a f10288a;

    /* renamed from: b, reason: collision with root package name */
    public final JSONObject f10289b;

    public a(gy.a ecsEventAction, JSONObject eccEventParam) {
        o.g(ecsEventAction, "ecsEventAction");
        o.g(eccEventParam, "eccEventParam");
        this.f10288a = ecsEventAction;
        this.f10289b = eccEventParam;
    }

    public String a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        this.f10288a.getClass();
        jSONObject.put("action", "EcsEventActionShareDialogHandle");
        jSONObject.put("params", this.f10289b);
        String string = jSONObject.toString();
        o.f(string, "toString(...)");
        return string;
    }
}
