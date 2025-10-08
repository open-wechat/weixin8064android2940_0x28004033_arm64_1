package com.tencent.mm.plugin.appbrand.jsapi;

import com.tencent.mm.plugin.appbrand.task.preload.AppBrandBatchPreloadController;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class i4 extends f {
    public static final int CTRL_INDEX = 747;
    public static final String NAME = "batchPreloadMiniProgram";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.t8 t8Var = (com.tencent.mm.plugin.appbrand.t8) lVar;
        if (jSONObject == null) {
            t8Var.a(i16, o("fail:data is null or nil"));
            return;
        }
        com.tencent.mm.plugin.appbrand.k6 k6Var = (com.tencent.mm.plugin.appbrand.k6) t8Var.getRuntime();
        if (k6Var == null) {
            t8Var.a(i16, o("fail:runtime error"));
        } else {
            t8Var.a(i16, o(new AppBrandBatchPreloadController().preload(jSONObject, k6Var.L1())));
        }
    }
}
