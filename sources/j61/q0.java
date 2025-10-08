package j61;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public class q0 extends c0 {
    public static final int CTRL_INDEX = 453;
    public static final String NAME = "setBackgroundColor";

    public q0() {
        super(db1.h.class);
    }

    @Override // j61.c0
    public void C(com.tencent.mm.plugin.appbrand.y yVar, JSONObject jSONObject, int i16, Object obj) {
        try {
            ((db1.h) obj).g(db1.g.IGNORE, zc1.z.l(jSONObject.optString("backgroundColor", "")));
            yVar.a(i16, o("ok"));
        } catch (Exception unused) {
            yVar.a(i16, o("fail:invalid color"));
        }
    }
}
