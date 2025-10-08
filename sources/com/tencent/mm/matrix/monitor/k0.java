package com.tencent.mm.matrix.monitor;

import android.os.Bundle;
import android.os.CancellationSignal;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mapsdk.internal.kx;
import com.tencent.matrix.lifecycle.supervisor.AppDeepBackgroundOwner;
import com.tencent.matrix.lifecycle.supervisor.AppStagedBackgroundOwner;
import com.tencent.matrix.util.MemInfo;
import com.tencent.matrix.util.ProcessInfo;
import com.tencent.matrix.util.PssInfo;
import com.tencent.matrix.util.SystemInfo;
import com.tencent.mm.matrix.trigger.RemoteTrigger;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.q2;
import com.tencent.mm.vfs.r5;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.wcdb.core.Database;
import com.tencent.xwebsdk.BuildConfig;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes11.dex */
public final class k0 {

    /* renamed from: a, reason: collision with root package name */
    public static final k0 f64765a = new k0();

    /* renamed from: b, reason: collision with root package name */
    public static final long f64766b;

    /* renamed from: c, reason: collision with root package name */
    public static final long f64767c;

    /* renamed from: d, reason: collision with root package name */
    public static final long f64768d;

    /* renamed from: e, reason: collision with root package name */
    public static final long f64769e;

    /* renamed from: f, reason: collision with root package name */
    public static final long f64770f;

    static {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        f64766b = timeUnit.toMillis(1L);
        f64767c = timeUnit.toMillis(3L);
        f64768d = timeUnit.toMillis(5L);
        f64769e = timeUnit.toMillis(15L);
        f64770f = timeUnit.toMillis(35L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(k0 k0Var, MemInfo[] memInfoArr, int i16, int i17, long j16) {
        List listO6;
        k0Var.getClass();
        String strB = "";
        if ((memInfoArr.length == 0) == true) {
            m2.e("MicroMsg.monitor.AppBackgroundMemory", "MemInfo is empty!!", null);
            return;
        }
        try {
            q2 q2VarB = ((r5) a3.f199467a.a()).b("hprofs");
            if (q2VarB != null) {
                q2VarB.r(new CancellationSignal());
            }
            ol0.c.a(RemoteTrigger.f64839d, false, i16, null, 5, null);
        } catch (Throwable th6) {
            vi.j.d("MicroMsg.monitor.AppBackgroundMemory", th6, "", new Object[0]);
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("xweb-sdk", BuildConfig.SDK_VERSION_CODE);
            jSONObject.put("xweb-apk", XWalkEnvironment.d());
            yr.e eVar = (yr.e) bv4.n0.c(yr.e.class);
            k0 k0Var2 = f64765a;
            if (eVar != null && (listO6 = eVar.o6()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listO6) {
                    if (((yr.b) obj).a()) {
                        arrayList.add(obj);
                    }
                }
                JSONArray jSONArrayM = k0Var2.m(arrayList);
                if (jSONArrayM != null) {
                    jSONObject.put("appbrand", jSONArrayM);
                }
            }
            String str = z9.f182649a;
            if (com.tencent.mm.ipcinvoker.d0.g(str)) {
                m2.j("MicroMsg.monitor.AppBackgroundMemory", "IPC get MM leaked Process", null);
                Bundle bundle = (Bundle) com.tencent.mm.ipcinvoker.d0.f(str, null, a.class);
                Serializable serializable = bundle.getSerializable("GetLeakedActivities");
                if (serializable != null) {
                    Map map = serializable instanceof HashMap ? (HashMap) serializable : null;
                    if (map != null) {
                        jSONObject.put("Activity", k0Var2.k(map));
                    }
                }
                int i18 = bundle.getInt("TPCount", 0);
                if (i18 > 0) {
                    jSONObject.put(kx.f31648k, i18);
                }
                int i19 = bundle.getInt("FlutterEngineCount", 0);
                if (i19 > 0) {
                    jSONObject.put("Flutter", i19);
                }
                String string = bundle.getString("FlutterEngineBizNames", "");
                kotlin.jvm.internal.o.d(string);
                if (!wk5.n0.K(string)) {
                    jSONObject.put("FlutterBiz", string);
                }
                String string2 = bundle.getString("MBBizList", "");
                kotlin.jvm.internal.o.d(string2);
                if (!wk5.n0.K(string2)) {
                    jSONObject.put("MBBiz", string2);
                }
                int i26 = bundle.getInt("LiteAppEngineCount", 0);
                if (i26 > 0) {
                    jSONObject.put(WxaLiteAppInfo.KEY_LITE_APP, i26);
                }
                String string3 = bundle.getString("LiteAppIDs", "");
                kotlin.jvm.internal.o.d(string3);
                if (true ^ wk5.n0.K(string3)) {
                    jSONObject.put(WxaLiteAppInfo.KEY_LITE_APP_ID, string3);
                }
                int i27 = bundle.getInt("BitmapCount", 0);
                long j17 = bundle.getLong("BitmapSize", 0L);
                if (j17 > 30000000) {
                    jSONObject.put("BmCount", i27);
                    jSONObject.put("BmSize", j17);
                }
            }
            strB = yh.l0.b(jSONObject);
        } catch (Throwable th7) {
            vi.j.d("MicroMsg.monitor.AppBackgroundMemory", th7, "", new Object[0]);
        }
        String str2 = strB;
        yh.i0 i0Var = yh.k0.f436737a;
        String strB2 = yh.l0.b(k0Var.l(memInfoArr));
        boolean z16 = com.tencent.mm.sdk.platformtools.z.f182626k;
        SystemInfo systemInfo = ((MemInfo) ph5.z.J(memInfoArr)).f34514i;
        kotlin.jvm.internal.o.d(systemInfo);
        String strB3 = yh.l0.b(systemInfo.a());
        String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
        String str4 = com.tencent.mm.sdk.platformtools.z.f182620e;
        kotlin.jvm.internal.o.d(str3);
        kotlin.jvm.internal.o.d(str4);
        yh.j0 j0Var = new yh.j0(i16, "All", 0, 0, 0L, 0L, 0L, 0, null, 0, null, i17, strB2, 0L, 0L, 0L, null, null, 0, 0, 0, 0, z16 ? 1 : 0, j16, strB3, null, str2, 0, 0, str3, str4, 0, 0, -1707087876, 1, null);
        m2.j("MicroMsg.monitor.AppBackgroundMemory", j0Var.toString(), null);
        i0Var.a(j0Var);
        m2.j("MicroMsg.monitor.AppBackgroundMemory", "report24556 done", null);
    }

    public final qh.h b() {
        long j16 = (long) (500.0d * 1024);
        return new qh.h(true, AppDeepBackgroundOwner.INSTANCE, f64766b, j16, Database.DictDefaultMatchValue, 0, new g(j16), null, 160, null);
    }

    public final qh.h c() {
        long j16 = (long) (700.0d * 1024);
        return new qh.h(true, AppDeepBackgroundOwner.INSTANCE, f64766b, j16, Database.DictDefaultMatchValue, 0, new i(j16), null, 160, null);
    }

    public final qh.h d() {
        long j16 = (long) (900.0d * 1024);
        return new qh.h(true, AppDeepBackgroundOwner.INSTANCE, f64766b, j16, Database.DictDefaultMatchValue, 0, new k(j16), null, 160, null);
    }

    public final qh.h e() {
        long j16 = (long) (500.0d * 1024);
        return new qh.h(true, AppDeepBackgroundOwner.INSTANCE, f64767c, j16, Database.DictDefaultMatchValue, 0, new s(j16), null, 160, null);
    }

    public final qh.h f() {
        long j16 = (long) (700.0d * 1024);
        return new qh.h(true, AppDeepBackgroundOwner.INSTANCE, f64767c, j16, Database.DictDefaultMatchValue, 0, new u(j16), null, 160, null);
    }

    public final qh.h g() {
        long j16 = (long) (900.0d * 1024);
        return new qh.h(true, AppDeepBackgroundOwner.INSTANCE, 0L, j16, Database.DictDefaultMatchValue, 0, new w(j16), null, 164, null);
    }

    public final qh.h h() {
        long j16 = (long) (500.0d * 1024);
        return new qh.h(true, AppDeepBackgroundOwner.INSTANCE, f64768d, j16, Database.DictDefaultMatchValue, 0, new y(j16), null, 160, null);
    }

    public final qh.h i() {
        long j16 = (long) (700.0d * 1024);
        return new qh.h(true, AppDeepBackgroundOwner.INSTANCE, f64768d, j16, Database.DictDefaultMatchValue, 0, new a0(j16), null, 160, null);
    }

    public final qh.h j() {
        long j16 = (long) (1.3d * 1024 * 1024);
        return new qh.h(true, AppStagedBackgroundOwner.INSTANCE, 0L, j16, Database.DictDefaultMatchValue, 0, new g0(j16), null, 164, null);
    }

    public final JSONObject k(Map map) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            int iIntValue = 0;
            for (Map.Entry entry : map.entrySet()) {
                iIntValue += ((Number) entry.getValue()).intValue();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, entry.getKey());
                jSONObject2.put("C", ((Number) entry.getValue()).intValue());
                jSONArray.put(jSONObject2);
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("total", iIntValue);
            jSONObject3.put("leak", jSONArray);
            return jSONObject3;
        } catch (Throwable th6) {
            vi.j.d("MicroMsg.monitor.AppBackgroundMemory", th6, "", new Object[0]);
            return jSONObject;
        }
    }

    public final JSONObject l(MemInfo[] memInfoArr) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            jSONObject.put("count", memInfoArr.length);
            jSONObject.put("detail", jSONArray);
            ArrayList arrayList = new ArrayList(memInfoArr.length);
            for (MemInfo memInfo : memInfoArr) {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    ProcessInfo processInfo = memInfo.f34510e;
                    kotlin.jvm.internal.o.d(processInfo);
                    jSONObject2.put("process", processInfo.f34522e);
                    ProcessInfo processInfo2 = memInfo.f34510e;
                    kotlin.jvm.internal.o.d(processInfo2);
                    jSONObject2.put("pid", processInfo2.f34521d);
                    PssInfo pssInfo = memInfo.f34515m;
                    kotlin.jvm.internal.o.d(pssInfo);
                    jSONObject2.put("amsPss", pssInfo.a());
                } catch (Throwable th6) {
                    vi.j.d("MicroMsg.monitor.AppBackgroundMemory", th6, "", new Object[0]);
                }
                arrayList.add(jSONObject2);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                jSONArray.put((JSONObject) it.next());
            }
        } catch (Throwable th7) {
            vi.j.d("MicroMsg.monitor.AppBackgroundMemory", th7, "", new Object[0]);
        }
        return jSONObject;
    }

    public final JSONArray m(List list) {
        try {
            if (list.isEmpty()) {
                return null;
            }
            JSONArray jSONArray = new JSONArray();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                yr.b bVar = (yr.b) it.next();
                JSONObject jSONObject = new JSONObject();
                jSONArray.put(jSONObject);
                jSONObject.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, bVar.getF61934d());
                jSONObject.put("size", bVar.getF61935e().size());
                for (String str : bVar.c()) {
                    JSONArray jSONArray2 = new JSONArray();
                    jSONArray2.put(str);
                    jSONObject.put("app", jSONArray2);
                }
            }
            return jSONArray;
        } catch (Throwable th6) {
            vi.j.d("MicroMsg.monitor.AppBackgroundMemory", th6, "", new Object[0]);
            return null;
        }
    }
}
