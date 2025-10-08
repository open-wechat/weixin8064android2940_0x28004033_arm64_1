package p41;

import com.tencent.mm.sdk.platformtools.x3;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class p0 extends c41.i {
    private static final int CTRL_INDEX = 332;
    public static final String NAME = "operateCamera";

    /* renamed from: g */
    public Runnable f324172g;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        if (jSONObject == null) {
            lVar.a(i16, o("fail:data is null or nil"));
        } else {
            x3.h(new q0(this, jSONObject, lVar, i16));
        }
    }
}
