package ml0;

import android.util.Log;
import bv4.n0;
import com.tencent.matrix.resource.x;
import com.tencent.mm.plugin.performance.watchdogs.j1;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import com.tencent.xwebsdk.BuildConfig;
import iw1.d0;
import iw1.e0;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import u15.o;

/* loaded from: classes11.dex */
public class n implements k {

    /* renamed from: b, reason: collision with root package name */
    public static m f305770b;

    /* renamed from: a, reason: collision with root package name */
    public final double f305771a = Math.random();

    @Override // ml0.k
    public void a(i iVar) throws JSONException, ClassNotFoundException {
        if (!(iVar.f436680e instanceof x)) {
            m2.e("Matrix.ResourcePluginReporter", "reporter not match plugin", null);
            return;
        }
        try {
            int i16 = iVar.f436676a;
            JSONObject jSONObject = iVar.f436679d;
            String string = jSONObject.getString("dump_mode");
            boolean z16 = true;
            m2.j("Matrix.ResourcePluginReporter", "issueType = %s", Integer.valueOf(i16));
            m2.j("Matrix.ResourcePluginReporter", "content = %s", jSONObject.toString());
            if ("SILENCE_ANALYSE".equals(string)) {
                if (i16 == 0) {
                    m2.j("Matrix.ResourcePluginReporter", "LEAK_FOUND", null);
                    b(jSONObject, 7);
                    return;
                } else if (i16 == 2) {
                    m2.j("Matrix.ResourcePluginReporter", "ERR_FILE_NOT_FOUND", null);
                    b(jSONObject, 1);
                    return;
                } else {
                    if (i16 != 3) {
                        return;
                    }
                    m2.j("Matrix.ResourcePluginReporter", "ERR_ANALYSE_OOM", null);
                    b(jSONObject, 3);
                    return;
                }
            }
            if ("NO_DUMP".equals(string)) {
                if (i16 == 0) {
                    if ((!((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_matrix_resource_new_release_report_enable_v2, true) || this.f305771a >= 1.0d / ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_matrix_resource_new_release_report_rate_v2, 10)) && !vs4.c.a()) {
                        z16 = false;
                    }
                    if (z16) {
                        b(jSONObject, 29);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!"MANUAL_DUMP".equals(string) && !"MANUAL_DUMP_LAZY_ANALYSE".equals(string)) {
                if ("FORK_ANALYSE".equals(string) || "LAZY_FORK_ANALYZE".equals(string)) {
                    if (i16 == 0) {
                        m2.j("Matrix.ResourcePluginReporter", "LEAK_FOUND", null);
                        b(jSONObject, 27);
                        return;
                    } else {
                        if (i16 != 5) {
                            return;
                        }
                        m2.j("Matrix.ResourcePluginReporter", "ERR_FILE_NOT_FOUND", null);
                        b(jSONObject, 28);
                        return;
                    }
                }
                return;
            }
            if (i16 == 0) {
                m2.j("Matrix.ResourcePluginReporter", "LEAK_FOUND", null);
                b(jSONObject, 15);
                if (m2.g() <= 1) {
                    o.f368986d.d(jSONObject.getString(EnvConsts.ACTIVITY_MANAGER_SRVNAME), jSONObject.getString("ref_key"), jSONObject.getString("hprof_path"), jSONObject.getString("leak_detail"));
                    return;
                }
                return;
            }
            if (i16 == 2) {
                m2.j("Matrix.ResourcePluginReporter", "ERR_FILE_NOT_FOUND", null);
                b(jSONObject, 17);
            } else {
                if (i16 != 3) {
                    return;
                }
                m2.j("Matrix.ResourcePluginReporter", "ERR_ANALYSE_OOM", null);
                b(jSONObject, 16);
            }
        } catch (JSONException e16) {
            m2.n("Matrix.ResourcePluginReporter", e16, "", new Object[0]);
            String str = z.f182616a;
            if (vs4.c.a()) {
                throw new RuntimeException("Matrix report error -- yves", e16);
            }
            g0.INSTANCE.c(18573, "", Log.getStackTraceString(e16), 0, 9, 0, z.f182616a, z.f182620e);
        }
    }

    public final void b(JSONObject jSONObject, int i16) {
        String strReplace;
        int i17 = 0;
        if (f305770b != null) {
            try {
                ((j1) f305770b).getClass();
                HashMap map = new HashMap();
                map.put("X5Version", String.valueOf(0));
                map.put("XWebVersion", String.valueOf(BuildConfig.SDK_VERSION_CODE));
                strReplace = new JSONObject(map).toString().replace(",", ";");
            } catch (Throwable unused) {
            }
        } else {
            strReplace = "";
        }
        String str = strReplace;
        try {
            i17 = jSONObject.getInt("retry_count");
        } catch (Throwable unused2) {
        }
        g0.INSTANCE.c(18573, jSONObject.getString(EnvConsts.ACTIVITY_MANAGER_SRVNAME), jSONObject.getString("leak_detail"), jSONObject.getString("cost_millis"), Integer.valueOf(i16), Integer.valueOf(i17), z.f182616a, z.f182620e, str);
    }
}
