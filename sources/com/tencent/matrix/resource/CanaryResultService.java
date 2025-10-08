package com.tencent.matrix.resource;

import android.content.Context;
import android.content.Intent;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import org.json.JSONException;
import org.json.JSONObject;
import yh.d0;

/* loaded from: classes11.dex */
public class CanaryResultService extends MatrixJobIntentService {
    public static void f(Context context, String str, String str2) {
        Intent intent = new Intent(context, (Class<?>) CanaryResultService.class);
        intent.setAction("com.tencent.matrix.resource.result.action.REPORT_HPROF_RESULT");
        intent.putExtra("RESULT_PATH", str);
        intent.putExtra("RESULT_ACTIVITY", str2);
        MatrixJobIntentService.a(context, CanaryResultService.class, -84148994, intent);
    }

    @Override // com.tencent.matrix.resource.MatrixJobIntentService
    public void d(Intent intent) throws JSONException {
        if (intent == null || !"com.tencent.matrix.resource.result.action.REPORT_HPROF_RESULT".equals(intent.getAction())) {
            return;
        }
        String stringExtra = intent.getStringExtra("RESULT_PATH");
        String stringExtra2 = intent.getStringExtra("RESULT_ACTIVITY");
        if (stringExtra == null || stringExtra.isEmpty() || stringExtra2 == null || stringExtra2.isEmpty()) {
            vi.j.b("Matrix.CanaryResultService", "resultPath or activityName is null or empty, skip reporting.", new Object[0]);
            return;
        }
        d0 d0Var = new d0(0);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("resultZipPath", stringExtra);
            jSONObject.put(EnvConsts.ACTIVITY_MANAGER_SRVNAME, stringExtra2);
            d0Var.f436679d = jSONObject;
        } catch (Throwable th6) {
            vi.j.d("Matrix.CanaryResultService", th6, "unexpected exception, skip reporting.", new Object[0]);
        }
        xh.b bVarA = pg.d.d().a(x.class);
        if (bVarA != null) {
            bVarA.d(d0Var);
        }
    }
}
