package vh4;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.plugin.websearch.o1;
import com.tencent.mm.sdk.platformtools.m2;
import gj4.y2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import ph5.c1;
import yt4.e1;
import yt4.n0;

/* loaded from: classes8.dex */
public final class g0 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final g0 f381843d = new g0();

    @Override // gj4.q2
    public boolean a(gj4.j env, y2 msg) {
        yt4.h0 h0Var;
        yt4.g0 g0Var;
        int i16;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        m2.j("MicroMsg.WebSearch.StartAdQRScanJSApi", "handleMsg params: " + msg.f247333a, null);
        Map map = msg.f247333a;
        int iD = o1.d(map, "capability", -1);
        int iD2 = o1.d(map, "authScene", -1);
        if (iD == 1) {
            h0Var = yt4.h0.LOCAION;
        } else if (iD == 6) {
            h0Var = yt4.h0.STORAGE;
        } else {
            if (iD != 11) {
                m2.e("MicroMsg.SystemCapabilityAuthorizationStatusJsApi", "capability error: " + iD, null);
                return true;
            }
            h0Var = yt4.h0.CAMERA;
        }
        if (iD2 == 10) {
            g0Var = yt4.g0.f439607r;
        } else {
            if (iD2 != 11) {
                m2.e("MicroMsg.SystemCapabilityAuthorizationStatusJsApi", "authScene error: " + iD2, null);
                return true;
            }
            g0Var = yt4.g0.f439608s;
        }
        Context context = env.f247396a;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            HashMap map2 = zt4.i.f447424a;
            Set setEntrySet = zt4.i.f447425b.entrySet();
            kotlin.jvm.internal.o.f(setEntrySet, "<get-entries>(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : setEntrySet) {
                if (((Map.Entry) obj).getValue() == h0Var) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add((String) ((Map.Entry) it.next()).getKey());
            }
            Iterator it5 = arrayList2.iterator();
            i16 = -1;
            while (it5.hasNext()) {
                yt4.i0 i0VarPa = ((e1) ((n0) bv4.n0.c(n0.class))).Pa(activity, (String) it5.next(), g0Var.f439617e);
                if (i0VarPa == yt4.i0.SYSTEM_REFUSE) {
                    i16 = 2;
                } else {
                    if (i0VarPa == yt4.i0.BUSINESS_REFUSE) {
                        i16 = 3;
                    }
                    if (i0VarPa == yt4.i0.GRANTED && i16 != 3) {
                        i16 = 1;
                    }
                    if (i0VarPa == yt4.i0.ERROR) {
                        m2.e("MicroMsg.SystemCapabilityAuthorizationStatusJsApi", "IPluginSensitive.PERMISSION_RESULT.ERROR = " + i0VarPa.f439641d, null);
                    }
                }
            }
        } else {
            i16 = -1;
        }
        oh5.l[] lVarArr = new oh5.l[5];
        lVarArr[0] = new oh5.l("retCode", 0);
        lVarArr[1] = new oh5.l("status", Integer.valueOf(i16));
        lVarArr[2] = new oh5.l("locationSystemAuthorizationStatus", 0);
        lVarArr[3] = new oh5.l("accuracyAuthorization", Boolean.FALSE);
        lVarArr[4] = new oh5.l("isLocationAuthExptEnable", Boolean.valueOf(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_websearch_location_req, 0) == 1));
        Map mapJ = c1.j(lVarArr);
        env.f247399d.c(msg.f247558c, msg.f247564i + ":ok", mapJ);
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 10000;
    }

    @Override // gj4.q2
    public String c() {
        return "systemCapabilityAuthorizationStatus";
    }
}
