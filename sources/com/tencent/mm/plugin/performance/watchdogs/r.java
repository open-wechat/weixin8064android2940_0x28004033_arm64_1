package com.tencent.mm.plugin.performance.watchdogs;

import android.app.ActivityManager;
import c70.s3;
import com.tencent.matrix.lifecycle.supervisor.AppExplicitBackgroundOwner;
import com.tencent.matrix.util.SystemInfo;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public abstract class r {

    /* renamed from: a, reason: collision with root package name */
    public static int f144312a;

    /* renamed from: b, reason: collision with root package name */
    public static boolean f144313b;

    public static final void a(s3 info) {
        kotlin.jvm.internal.o.g(info, "info");
        if (info.A + info.B > 2097152 && AppExplicitBackgroundOwner.INSTANCE.isBackground()) {
            f144312a++;
        }
        if (f144312a < 3 || f144313b || !pg.a.g(iw1.d0.clicfg_matrix_m_oldbg_ams_pss_with_isolated_xweb_2g_enable, true)) {
            return;
        }
        yh.i0 i0Var = yh.k0.f436737a;
        long j16 = info.f19902w;
        int i16 = info.A + info.B;
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            jSONObject.put("count", info.C.length);
            jSONObject.put("detail", jSONArray);
            s3[] allProcessMemInfos = info.C;
            kotlin.jvm.internal.o.f(allProcessMemInfos, "allProcessMemInfos");
            ArrayList arrayList = new ArrayList(allProcessMemInfos.length);
            for (s3 s3Var : allProcessMemInfos) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("process", s3Var.f19881b);
                jSONObject2.put("pid", s3Var.f19880a);
                jSONObject2.put("amsPss", s3Var.f19904y);
                arrayList.add(jSONObject2);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                jSONArray.put((JSONObject) it.next());
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("process", "IsolatedXWeb");
            jSONObject3.put("pid", -1);
            jSONObject3.put("amsPss", info.B);
            jSONArray.put(jSONObject3);
        } catch (Throwable th6) {
            vi.j.d("MicroMsg.Common", th6, "", new Object[0]);
        }
        String strB = yh.l0.b(jSONObject);
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ActivityManager activityManager = vi.p.f381937a;
        vi.p.f381937a.getMemoryInfo(memoryInfo);
        i0Var.a(new yh.j0(1000, null, 0, 0, 0L, 0L, 0L, 0, null, 0, null, i16, strB, 0L, 0L, 0L, null, null, 0, 0, 0, 0, 0, j16, yh.l0.b(new SystemInfo(memoryInfo.totalMem, memoryInfo.availMem, memoryInfo.lowMemory, memoryInfo.threshold).a()), null, null, 0, 0, null, null, 0, 0, -25171970, 1, null));
        f144313b = true;
    }
}
