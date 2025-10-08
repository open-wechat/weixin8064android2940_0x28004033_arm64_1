package x52;

import android.app.Activity;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class k1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final k1 f420312d = new k1();

    public k1() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        Activity activity = (Activity) obj;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("action", "autoOpenFinderLive");
        jSONObject2.put("finderUserName", "v2_060000231003b20faec8c4e18818c3d1cb04eb33b077ae835e04464cdde50c6c0af16e7d9204@finder");
        jSONObject2.put("commentScene", 9);
        jSONObject.put("extInfo", jSONObject2);
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        b32.a1 a1Var = b32.a1.f11528a;
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type android.content.Context");
        pp2.m9.d(a1Var, activity, jSONObject.toString(), null, null, 12, null);
        return oh5.f0.f319900a;
    }
}
