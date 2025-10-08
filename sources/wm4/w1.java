package wm4;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class w1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d2 f393961d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s1 f393962e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w0 f393963f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(d2 d2Var, s1 s1Var, w0 w0Var) {
        super(0);
        this.f393961d = d2Var;
        this.f393962e = s1Var;
        this.f393963f = w0Var;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("resetFaceEffectsTimer", 1);
        jSONObject.put("wv_render_params", jSONObject2);
        d2 d2Var = this.f393961d;
        lc0.y yVar = d2Var.f393728c;
        s1 s1Var = this.f393962e;
        if (yVar != null) {
            long j16 = s1Var.f393922a;
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            ((k4) yVar).H(j16, string, 0);
        }
        s1Var.f393927f = System.currentTimeMillis();
        StringBuilder sb6 = new StringBuilder("#newWayAppend reset same effect timer: same_ptr=");
        long j17 = s1Var.f393922a;
        sb6.append(j17);
        sb6.append(" command=");
        sb6.append(jSONObject);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePkGiftEffect", sb6.toString(), null);
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        w0 w0Var = this.f393963f;
        jSONObject4.put("startPosX", w0Var.f393959d[0]);
        jSONObject4.put("startPosY", w0Var.f393959d[1]);
        long j18 = w0Var.f393958c;
        if (j18 >= 0) {
            jSONObject4.put("giftCount", j18);
            int i16 = d2Var.f393733h;
            d2Var.f393733h = i16 + 1;
            jSONObject4.put("identifierNum", i16);
        }
        JSONArray jSONArray = new JSONArray();
        Float[] fArr = w0Var.f393960e;
        jSONArray.put(fArr[0]);
        jSONArray.put(fArr[1]);
        jSONArray.put(fArr[2]);
        jSONArray.put(fArr[3]);
        jSONObject4.put("detectRegion", jSONArray);
        jSONObject3.put("wv_render_params", jSONObject4);
        lc0.y yVar2 = d2Var.f393728c;
        if (yVar2 != null) {
            String string2 = jSONObject3.toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            ((k4) yVar2).H(j17, string2, 0);
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePkGiftEffect", "#newWayAppend gl_ptr=" + j17 + " command=" + jSONObject3, null);
        return oh5.f0.f319900a;
    }
}
