package wm4;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ i0 f393740d;

    /* renamed from: e */
    public final /* synthetic */ long f393741e;

    /* renamed from: f */
    public final /* synthetic */ n0 f393742f;

    /* renamed from: g */
    public final /* synthetic */ String f393743g;

    /* renamed from: h */
    public final /* synthetic */ m0 f393744h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(i0 i0Var, long j16, n0 n0Var, String str, m0 m0Var) {
        super(0);
        this.f393740d = i0Var;
        this.f393741e = j16;
        this.f393742f = n0Var;
        this.f393743g = str;
        this.f393744h = m0Var;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        m0 m0Var = this.f393744h;
        jSONObject2.put("stickerNum", m0Var.f393856a);
        jSONObject2.put("materialPath", m0Var.f393857b);
        jSONObject.put("wv_render_params", jSONObject2);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLive.FallingGiftEffect", "msgJsonObj = " + jSONObject, null);
        i0 i0Var = this.f393740d;
        lc0.y yVar = i0Var.f393783c;
        long j16 = this.f393741e;
        if (yVar != null) {
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            ((k4) yVar).H(j16, string, 0);
        }
        if (j16 > 0) {
            i0Var.f393787g = this.f393742f;
            i0Var.f393786f.add(new d0(j16, this.f393743g + "/Lua"));
        }
        return oh5.f0.f319900a;
    }
}
