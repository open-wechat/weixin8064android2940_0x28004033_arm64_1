package s51;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.appcache.ModulePkgInfo;
import com.tencent.mm.plugin.appbrand.jsapi.z0;
import com.tencent.mm.plugin.appbrand.jsruntime.f0;
import com.tencent.mm.plugin.appbrand.y;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.b1;
import ph5.c0;

/* loaded from: classes6.dex */
public final class l extends z0 implements s {
    public static final int CTRL_INDEX = 467;
    public static final String NAME = "batchCreateLoadSubPackageTask";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.z0
    public String z(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject data) throws JSONException {
        LinkedList linkedList;
        f0 f0Var;
        Object next;
        String str;
        String str2;
        y env = (y) lVar;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        JSONArray jSONArrayOptJSONArray = data.optJSONArray("moduleNameList");
        if (jSONArrayOptJSONArray != null) {
            linkedList = new LinkedList();
            je.e.b(jSONArrayOptJSONArray, new k(linkedList));
        } else {
            linkedList = null;
        }
        if (linkedList == null || linkedList.isEmpty()) {
            str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
            str2 = str != null ? str : "";
            String str3 = z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 101);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            String strU = u(str2, jSONObject);
            kotlin.jvm.internal.o.f(strU, "makeReturnJson(...)");
            return strU;
        }
        AppBrandRuntime runtime = env.getRuntime();
        da1.g gVar = runtime != null ? runtime.Q : null;
        if (gVar == null) {
            str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str != null ? str : "";
            String str4 = z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 4);
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            String strU2 = u(str2, jSONObject2);
            kotlin.jvm.internal.o.f(strU2, "makeReturnJson(...)");
            return strU2;
        }
        if (!gVar.e()) {
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (!kotlin.jvm.internal.o.b((String) next, ModulePkgInfo.MAIN_MODULE_NAME)) {
                    break;
                }
            }
            if (next != null) {
                str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
                str2 = str != null ? str : "";
                String str5 = z.f182616a;
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("errno", 101);
                } catch (Exception e18) {
                    m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
                }
                String strU3 = u(str2, jSONObject3);
                kotlin.jvm.internal.o.f(strU3, "makeReturnJson(...)");
                return strU3;
            }
        }
        da1.a aVarB = gVar.b();
        kotlin.jvm.internal.o.f(aVarB, "createBatchLoadModuleTransaction(...)");
        int[] iArr = new int[linkedList.size()];
        boolean[] zArr = new boolean[1];
        b bVar = new b();
        int i16 = 0;
        for (Object obj : linkedList) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            String str6 = (String) obj;
            int iH = s.h();
            iArr[i16] = iH;
            aVarB.a(str6, new g(bVar, zArr, env, iH, str6), new h(env, iH, str6), false);
            i16 = i17;
        }
        aVarB.commit();
        if (zArr[0]) {
            String strO = o("fail");
            kotlin.jvm.internal.o.d(strO);
            return strO;
        }
        Map mapD = b1.d(new oh5.l("loadTaskIdList", iArr));
        String str7 = z.f182616a;
        if (!(mapD instanceof HashMap)) {
            mapD = new HashMap(mapD);
        }
        mapD.put("errno", 0);
        String strT = t("ok", mapD);
        com.tencent.mm.plugin.appbrand.jsruntime.t f139120e = env.getF139120e();
        if (f139120e == null || (f0Var = (f0) f139120e.r0(f0.class)) == null) {
            env.L().post(new j(bVar));
        } else {
            f0Var.post(new i(bVar));
        }
        kotlin.jvm.internal.o.d(strT);
        return strT;
    }
}
