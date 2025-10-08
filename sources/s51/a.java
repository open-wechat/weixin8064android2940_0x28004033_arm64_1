package s51;

import android.os.SystemClock;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.jsapi.z0;
import com.tencent.mm.plugin.appbrand.utils.p0;
import com.tencent.mm.plugin.appbrand.utils.q4;
import com.tencent.mm.plugin.appbrand.utils.r4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class a extends z0 {
    public static final int CTRL_INDEX = 1184;
    public static final String NAME = "awaitLoadSubPackageTask";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.z0
    public String z(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject) throws JSONException {
        boolean z16;
        q4 q4Var;
        String strOptString = jSONObject.optString("loadTaskId");
        if (x8.K0(strOptString)) {
            m2.e("MicroMsg.JsApiAwaitLoadSubPackageTask", "null or nil loadTaskId", null);
            String str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
            if (str == null) {
                str = "";
            }
            String str2 = z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 101);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            return u(str, jSONObject2);
        }
        int iOptInt = jSONObject.optInt("timeout", 10000);
        m2.j("MicroMsg.JsApiAwaitLoadSubPackageTask", "await taskId: %s, timeout: %d", strOptString, Integer.valueOf(iOptInt));
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String tag = "AwaitTagLoadSubPackage_" + strOptString;
        long j16 = iOptInt;
        r4 r4Var = (r4) p0.a(lVar);
        kotlin.jvm.internal.o.g(tag, "tag");
        ConcurrentHashMap concurrentHashMap = r4Var.f85291d;
        if (!(concurrentHashMap.get(tag) != null) || (q4Var = (q4) concurrentHashMap.get(tag)) == null) {
            z16 = true;
        } else {
            ReentrantLock reentrantLock = q4Var.f85281a;
            reentrantLock.lock();
            try {
                try {
                    q4Var.f85282b.await(j16, TimeUnit.MILLISECONDS);
                    z16 = true;
                } catch (InterruptedException unused) {
                    m2.e("MicroMsg.SyncWaiter", "hy: wait from async fail due to timeout!", null);
                    reentrantLock.unlock();
                    z16 = false;
                }
            } finally {
                reentrantLock.unlock();
            }
        }
        da1.f fVar = (da1.f) r4Var.f85292e.get(tag);
        Object[] objArr = new Object[4];
        objArr[0] = strOptString;
        objArr[1] = Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime);
        objArr[2] = Boolean.valueOf(z16);
        objArr[3] = fVar != null ? fVar.toString() : "null";
        m2.j("MicroMsg.JsApiAwaitLoadSubPackageTask", "await taskId: %s done, using %d ms and is success %b and load result is %s", objArr);
        return q(null, z16 ? fVar == da1.f.OK ? f51.f.f225946a : fVar == da1.f.CANCEL ? f51.f.f225947b : f51.f.f225949d : f51.f.f225950e, null);
    }
}
