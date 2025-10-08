package wm4;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class v1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d2 f393943d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f393944e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w0 f393945f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(d2 d2Var, long j16, w0 w0Var) {
        super(0);
        this.f393943d = d2Var;
        this.f393944e = j16;
        this.f393945f = w0Var;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        w0 w0Var = this.f393945f;
        jSONObject2.put("startPosX", w0Var.f393959d[0]);
        jSONObject2.put("startPosY", w0Var.f393959d[1]);
        long j16 = w0Var.f393958c;
        d2 d2Var = this.f393943d;
        if (j16 >= 0) {
            jSONObject2.put("giftCount", j16);
            int i16 = d2Var.f393733h;
            d2Var.f393733h = i16 + 1;
            jSONObject2.put("identifierNum", i16);
        }
        JSONArray jSONArray = new JSONArray();
        Float[] fArr = w0Var.f393960e;
        jSONArray.put(fArr[0]);
        jSONArray.put(fArr[1]);
        jSONArray.put(fArr[2]);
        jSONArray.put(fArr[3]);
        jSONObject2.put("detectRegion", jSONArray);
        jSONObject.put("wv_render_params", jSONObject2);
        lc0.y yVar = d2Var.f393728c;
        long j17 = this.f393944e;
        if (yVar != null) {
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            ((k4) yVar).H(j17, string, 0);
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePkGiftEffect", "#newWayAppend gl_ptr=" + j17 + " command=" + jSONObject, null);
        d2.c(d2Var, new s1(this.f393944e, w0Var.f393956a, w0Var.f393957b, 111, false, 0L, 32, null));
        return oh5.f0.f319900a;
    }
}
