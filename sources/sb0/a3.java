package sb0;

import android.os.Bundle;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import tq4.lf;

@cv4.b
/* loaded from: classes9.dex */
public class a3 extends ug0.o implements tb0.a1 {

    /* renamed from: m */
    public final Map f354275m = new HashMap();

    public void Ca(ft4.b bVar) {
        ft4.f fVarDa = da();
        ft4.f fVarDa2 = null;
        if (fVarDa != null && (fVarDa.getState() instanceof ub0.x)) {
            fVarDa2 = da();
        }
        if (fVarDa2 != null) {
            fVarDa2.v(bVar);
        }
    }

    public tb0.y0 Fa() {
        return ub0.q.I3(this).f371792h;
    }

    public Map Ia(int i16, boolean z16, int i17, Bundle bundle) throws JSONException {
        String string;
        ub0.s.I3(this);
        ((o10.u) ((q10.q) bv4.n0.c(q10.q.class))).getClass();
        String strValueOf = String.valueOf(es2.n.g(i16));
        if (bundle != null) {
            JSONObject jSONObject = new JSONObject();
            Set<String> setKeySet = bundle.keySet();
            if (setKeySet != null) {
                for (String str : setKeySet) {
                    if (str != null) {
                        if (str.length() > 0) {
                            jSONObject.putOpt(str, bundle.get(str));
                        }
                    }
                }
            }
            string = jSONObject.toString();
        } else {
            string = null;
        }
        ((e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
        Map mapB = mh4.l2.b(i16, z16, i17);
        HashMap map = (HashMap) mapB;
        map.put("sessionId", strValueOf);
        map.put("subSessionId", strValueOf);
        map.put("isSug", "1");
        map.put("wechatVersion", String.valueOf(lf.f366626g));
        if (string == null) {
            string = "";
        }
        map.put("thirdExtParam", eo.r0.b(string, "utf8"));
        return mapB;
    }

    public boolean Ka(String str) {
        ub0.q qVarI3 = ub0.q.I3(this);
        if (!ub0.q.f371789n) {
            return false;
        }
        if ((str == null || str.length() == 0) || !((Set) ((oh5.n) qVarI3.f371790f).getValue()).contains(str)) {
            return false;
        }
        if (kotlin.jvm.internal.o.b(str, "Search.Entrance")) {
            return ub0.q.f371787i;
        }
        if (kotlin.jvm.internal.o.b(str, "Search.MentionEntrance")) {
            return ub0.q.f371788m;
        }
        return false;
    }

    public void Ma(int i16, String str) throws JSONException {
        HashMap map = new HashMap();
        map.put("logid", Integer.valueOf(i16));
        map.put("log_buffer", str);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            jSONArray.put(new JSONObject(map));
            jSONObject2.put("clientversion", lf.f366626g);
            jSONObject2.put(TPReportKeys.Common.COMMON_DEVICE_NAME, lf.f366620a);
            jSONObject2.put(oa.b.ITEM_LIST, jSONArray);
            jSONObject.put("cgiName", "MMDataReport");
            jSONObject.put("data", jSONObject2);
            rg0.j1.d().g(new mh4.m1("test", jSONObject.toString(), -1));
        } catch (JSONException unused) {
        }
    }

    public void Na(String str, boolean z16) {
        ub0.q qVarI3 = ub0.q.I3(this);
        StringBuilder sb6 = new StringBuilder("setRedDotShowingAtPath, isCommonSyncRedDotEnabled: ");
        boolean z17 = ub0.q.f371789n;
        sb6.append(z17);
        sb6.append(", redDotPath: ");
        sb6.append(str);
        sb6.append(", isShowing: ");
        sb6.append(z16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearchCommonSyncRedDotFSC", sb6.toString(), null);
        if (z17) {
            if ((str == null || str.length() == 0) || !((Set) ((oh5.n) qVarI3.f371790f).getValue()).contains(str)) {
                return;
            }
            if (kotlin.jvm.internal.o.b(str, "Search.Entrance")) {
                ub0.q.f371787i = z16;
            } else if (kotlin.jvm.internal.o.b(str, "Search.MentionEntrance")) {
                ub0.q.f371788m = z16;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:214:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x02ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean Pa(android.content.Context r20, int r21, java.util.Map r22) {
        /*
            Method dump skipped, instructions count: 759
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sb0.a3.Pa(android.content.Context, int, java.util.Map):boolean");
    }

    @Override // ug0.o
    public void ga(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        set.add(ub0.y.class);
        set.add(ub0.z.class);
        if (!ub0.q.f371789n) {
            com.tencent.mm.sdk.platformtools.m2.j("WebSearchService", "CommonSyncRedDot disabled.", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("WebSearchService", "CommonSyncRedDot enabled, importing WebSearchCommonSyncRedDotFSC.", null);
            set.add(ub0.q.class);
        }
    }
}
