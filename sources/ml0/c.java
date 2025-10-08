package ml0;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wcdb.database.SQLiteDatabase;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import rd5.t0;
import rg0.j1;
import xu4.a0;
import xu4.o;

/* loaded from: classes10.dex */
public class c implements k {

    /* renamed from: a, reason: collision with root package name */
    public static long f305751a;

    static {
        new Handler(Looper.getMainLooper()).post(new a());
    }

    @Override // ml0.k
    public void a(i iVar) {
        String str = iVar.f436677b;
        String str2 = iVar.f436678c;
        JSONObject jSONObject = iVar.f436679d;
        long jUptimeMillis = SystemClock.uptimeMillis();
        try {
            if (str.equals("Trace")) {
                if (iVar.f436677b.equalsIgnoreCase("Trace_EvilMethod") && jSONObject.getString("detail").equalsIgnoreCase("ANR")) {
                    b(x8.E1(str2), x8.E1(jSONObject.getString("cost")), jSONObject);
                }
            }
        } catch (JSONException e16) {
            m2.n("MicroMsg.AnrReportListener", e16, "", new Object[0]);
        } finally {
            m2.j("MicroMsg.AnrReportListener", "[report] cost:%sms", Long.valueOf(SystemClock.uptimeMillis() - jUptimeMillis));
        }
    }

    public final void b(long j16, long j17, JSONObject jSONObject) throws JSONException {
        xu4.f fVar;
        SQLiteDatabase sQLiteDatabase;
        int i16;
        String str;
        long j18;
        JSONObject jSONObject2;
        long j19;
        JSONObject jSONObject3 = jSONObject;
        if (j1.a()) {
            a0 a0Var = j1.u().f345459f;
            if (a0Var == null || (fVar = a0Var.f427745b) == null) {
                m2.s("MicroMsg.AnrReportListener", "sqliteDB is null!", null);
            } else {
                fVar.getClass();
                o oVar = xu4.f.f427805n;
                synchronized (oVar) {
                    sQLiteDatabase = oVar.f427834a;
                    i16 = oVar.f427835b;
                    str = oVar.f427836c;
                    j18 = oVar.f427837d;
                }
                m2.j("MicroMsg.AnrReportListener", "[happen] threadStatus:%s sql:%s time:%s db:%s", Integer.valueOf(i16), str, Long.valueOf(j18), sQLiteDatabase);
                if (sQLiteDatabase != null) {
                    long jCurrentTimeMillis = (System.currentTimeMillis() - j17) - (SystemClock.uptimeMillis() - (j16 + j17));
                    JSONObject jSONObject4 = new JSONObject();
                    int i17 = 0;
                    JSONObject jSONObjectDumpJSON = sQLiteDatabase.dumpJSON(false);
                    m2.j("MicroMsg.AnrReportListener", "[happen] db raw json:%s", jSONObjectDumpJSON);
                    JSONArray jSONArray = jSONObjectDumpJSON.getJSONArray("availableNonPrimary");
                    long j26 = 0;
                    long j27 = 0;
                    int i18 = 0;
                    while (i17 < jSONArray.length()) {
                        JSONObject jSONObject5 = jSONArray.getJSONObject(i17);
                        JSONArray jSONArray2 = jSONObject5.getJSONArray("operations");
                        JSONArray jSONArray3 = jSONArray;
                        JSONArray jSONArray4 = new JSONArray();
                        int i19 = i18;
                        jSONObject5.put("operations", jSONArray4);
                        if (i17 == 0 && i16 == 3) {
                            JSONObject jSONObject6 = new JSONObject();
                            jSONArray2.put(jSONObject6);
                            jSONObject6.put("start", j18);
                            jSONObject2 = jSONObject4;
                            jSONObject6.put("duration", Math.min(j17, (jCurrentTimeMillis + j17) - j18));
                            j19 = j18;
                            jSONObject6.put("tid", f305751a);
                            m2.j("MicroMsg.AnrReportListener", "[happen] add executing:%s", jSONObject6);
                        } else {
                            jSONObject2 = jSONObject4;
                            j19 = j18;
                        }
                        i18 = i19;
                        int i26 = 0;
                        while (i26 < jSONArray2.length()) {
                            JSONObject jSONObject7 = jSONArray2.getJSONObject(i26);
                            long j28 = jSONObject7.getLong("start");
                            JSONArray jSONArray5 = jSONArray2;
                            long j29 = jSONObject7.getLong("duration");
                            int i27 = i16;
                            long j36 = jSONObject7.getLong("tid");
                            if (jCurrentTimeMillis <= j28) {
                                i18++;
                                j27 += j29;
                                if (j29 >= j17 * 0.1f) {
                                    jSONArray4.put(jSONObject7);
                                }
                                if (f305751a == j36) {
                                    j26 += j29;
                                }
                            }
                            i26++;
                            jSONArray2 = jSONArray5;
                            i16 = i27;
                        }
                        i17++;
                        jSONArray = jSONArray3;
                        j18 = j19;
                        jSONObject4 = jSONObject2;
                    }
                    JSONObject jSONObject8 = jSONObject4;
                    int i28 = i18;
                    boolean z16 = ((float) j26) >= ((float) j17) * 0.5f;
                    jSONObject8.put("isDbBusy", z16);
                    jSONObject3 = jSONObject;
                    jSONObject3.put("isDbBusy", z16);
                    jSONObject8.put("execSqlCount", i28);
                    jSONObject8.put("mainThreadAllSqlCost", j26);
                    jSONObject8.put("allSqlCost", j27);
                    jSONObject8.put("detail", z16 ? jSONObjectDumpJSON : new JSONObject());
                    jSONObject3.put("dbInfo", jSONObject8);
                } else {
                    m2.j("MicroMsg.AnrReportListener", "has't any db operation in time!", null);
                }
            }
            ((t0) t0.f344539d).g(new b(this, jSONObject3));
        }
    }
}
