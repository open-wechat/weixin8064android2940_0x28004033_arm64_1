package j61;

import com.tencent.mm.plugin.appbrand.jsapi.pf;
import com.tencent.mm.plugin.appbrand.page.p5;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class f extends com.tencent.mm.plugin.appbrand.jsapi.f {

    @Deprecated
    public static final int CTRL_INDEX = 684;

    @Deprecated
    public static final String NAME = "hideHomeButton";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.y yVar = (com.tencent.mm.plugin.appbrand.y) lVar;
        p5 p5VarA = pf.a(yVar);
        if (p5VarA == null) {
            kotlin.jvm.internal.o.d(yVar);
            yVar.a(i16, o("fail:page don't exist"));
        } else {
            ((rd5.t0) rd5.t0.f344539d).B(new e(p5VarA, yVar, i16, this));
        }
    }
}
