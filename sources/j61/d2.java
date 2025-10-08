package j61;

import com.tencent.mm.plugin.appbrand.t8;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class d2 extends c0 {
    public static final int CTRL_INDEX = 284;
    public static final String NAME = "startPullDownRefresh";

    public d2() {
        super(db1.h.class);
    }

    @Override // j61.c0
    public void C(com.tencent.mm.plugin.appbrand.y yVar, JSONObject jSONObject, int i16, Object obj) {
        ((db1.h) obj).d();
        ((t8) yVar).a(i16, o("ok"));
    }
}
