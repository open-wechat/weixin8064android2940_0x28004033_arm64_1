package fk2;

import android.text.TextUtils;
import android.util.ArrayMap;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.kc;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.u06;
import wq4.xj6;

/* loaded from: classes2.dex */
public final class j3 {

    /* renamed from: a, reason: collision with root package name */
    public static final j3 f230382a = new j3();

    /* renamed from: b, reason: collision with root package name */
    public static final ArrayMap f230383b = new ArrayMap();

    /* renamed from: c, reason: collision with root package name */
    public static d4 f230384c;

    public static JSONObject c(j3 j3Var, String contextId, String str, int i16, Object obj) throws JSONException {
        JSONArray jSONArrayB;
        if ((i16 & 1) != 0) {
            contextId = "";
        }
        if ((i16 & 2) != 0) {
            d4 d4Var = f230384c;
            str = ah0.v.t(d4Var != null ? d4Var.f230251a : 0L);
        }
        j3Var.getClass();
        kotlin.jvm.internal.o.g(contextId, "contextId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("referrer_feed_id", str);
        j3 j3Var2 = f230382a;
        synchronized (j3Var2) {
            int i17 = uk.b.f373543a;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.SearchFeedInfoCollector", "reportBatch count:10", null);
            Collection collectionValues = f230383b.values();
            kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
            jSONArrayB = j3Var2.b(ph5.n0.I0(ph5.n0.D0(collectionValues, new i3()), 10));
        }
        jSONObject.put("finderInfo", jSONArrayB);
        if (!TextUtils.isEmpty(contextId)) {
            jSONObject.put("contextID", contextId);
        }
        return jSONObject;
    }

    public final synchronized void a(LinkedList status) {
        kotlin.jvm.internal.o.g(status, "status");
        long jC = kc.c();
        Iterator it = status.iterator();
        while (it.hasNext()) {
            u06 u06Var = (u06) it.next();
            xj6 xj6Var = (xj6) u06Var.getCustom(2);
            long j16 = xj6Var != null ? xj6Var.getLong(2) : 0L;
            xj6 xj6Var2 = (xj6) u06Var.getCustom(2);
            long j17 = xj6Var2 != null ? xj6Var2.getLong(6) : 0L;
            if (j16 == 0 && j17 > 0) {
                j16 = jC - j17;
            }
            long j18 = j16;
            long j19 = u06Var.getLong(0);
            String strT = ah0.v.t(j19);
            int i16 = uk.b.f373543a;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.SearchFeedInfoCollector", "stayTimeMs:" + j18 + " id:" + strT, null);
            ArrayMap arrayMap = f230383b;
            h3 h3Var = (h3) arrayMap.get(Long.valueOf(j19));
            if (h3Var == null) {
            } else if (h3Var.f230352b < j18) {
                h3Var.f230352b = j18;
                h3Var.f230353c = j17;
            }
        }
    }

    public final JSONArray b(Collection collection) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        try {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                h3 h3Var = (h3) it.next();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("feed_id", h3Var.f230351a);
                jSONObject.put("start_play_time_ms", h3Var.f230353c);
                jSONObject.put("stay_time_ms", h3Var.f230352b);
                jSONArray.put(jSONObject);
            }
        } catch (Exception e16) {
            int i16 = uk.b.f373543a;
            com.tencent.mm.sdk.platformtools.m2.n("Finder.SearchFeedInfoCollector", e16, "report", new Object[0]);
        }
        int i17 = uk.b.f373543a;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SearchFeedInfoCollector", "report:" + jSONArray, null);
        return jSONArray;
    }
}
