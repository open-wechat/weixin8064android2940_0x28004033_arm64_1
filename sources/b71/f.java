package b71;

import com.tencent.mm.plugin.appbrand.launching.AppBrandPreInitTask;
import com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel;
import com.tencent.mm.plugin.appbrand.service.c0;
import h21.f0;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class f extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 359;
    public static final String NAME = "updateApp";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    /* renamed from: C */
    public void A(c0 c0Var, JSONObject jSONObject, int i16) {
        LaunchParcel launchParcelA = f0.a(c0Var.I0().a0());
        launchParcelA.d();
        new AppBrandPreInitTask(c0Var.getF139119d(), launchParcelA, new e(this, c0Var, i16)).C(true).E();
    }
}
