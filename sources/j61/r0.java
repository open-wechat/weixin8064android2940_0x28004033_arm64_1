package j61;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public class r0 extends c0 {
    public static final int CTRL_INDEX = 454;
    public static final String NAME = "setBackgroundTextStyle";

    public r0() {
        super(db1.h.class);
    }

    @Override // j61.c0
    public void C(com.tencent.mm.plugin.appbrand.y yVar, JSONObject jSONObject, int i16, Object obj) {
        ((db1.h) obj).a(jSONObject.optString("textStyle", "IGNORE".toLowerCase()));
        yVar.a(i16, o("ok"));
    }
}
