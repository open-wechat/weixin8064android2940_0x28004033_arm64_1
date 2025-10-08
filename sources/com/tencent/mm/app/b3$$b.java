package com.tencent.mm.app;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final /* synthetic */ class b3$$b implements b {
    @Override // com.tencent.mm.app.a
    public final void a(Object obj, Object obj2, String str) {
        JSONObject jSONObject = (JSONObject) obj2;
        try {
            f4 f4Var = (f4) ((c3) obj).c(true);
            if (f4Var == null) {
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(ConstantsKinda.INTENT_LITEAPP_PATH, f4Var.f50751a);
            jSONObject2.put("blockSize", f4Var.f50752b);
            jSONObject2.put("blockCount", f4Var.f50753c);
            jSONObject2.put("leftSpace", f4Var.f50754d * f4Var.f50752b);
            jSONObject.put("private", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(ConstantsKinda.INTENT_LITEAPP_PATH, f4Var.f50758h);
            jSONObject3.put("blockSize", f4Var.f50759i);
            jSONObject3.put("blockCount", f4Var.f50760j);
            jSONObject3.put("leftSpace", f4Var.f50761k * f4Var.f50759i);
            jSONObject.put("sdcard", jSONObject3);
        } catch (Throwable unused) {
        }
    }
}
