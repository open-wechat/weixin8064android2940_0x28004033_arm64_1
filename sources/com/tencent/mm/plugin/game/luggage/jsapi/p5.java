package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import android.os.SystemClock;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class p5 extends com.tencent.mm.plugin.webview.luggage.jsapi.r5 {
    @Override // zc.c
    public String b() {
        return "updateClientReport";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
        long jElapsedRealtime;
        if (bVar == null) {
            return;
        }
        JSONObject jSONObject = bVar.f443392b.f380908c;
        Object[] objArr = null;
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.e("updateClientReport", "data is null", null);
            bVar.c("null_data", null);
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("clientReportDict");
        if (jSONObjectOptJSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.e("updateClientReport", "clientReportDict is null", null);
            bVar.c("clientReportDict is null", null);
            return;
        }
        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(next);
            if (jSONObjectOptJSONObject2 != null) {
                int iOptInt = jSONObjectOptJSONObject2.optInt("logId", 27792);
                IPCBoolean iPCBoolean = (IPCBoolean) com.tencent.mm.ipcinvoker.d0.f(z9.f182649a, new IPCInteger(iOptInt), o5.class);
                boolean z16 = true;
                if (iPCBoolean == null ? true : iPCBoolean.f64400d) {
                    boolean zOptBoolean = jSONObjectOptJSONObject2.optBoolean("reportOnExit", false);
                    String strOptString = jSONObjectOptJSONObject2.optString("reportStr", "");
                    String strOptString2 = jSONObjectOptJSONObject2.optString("timePlaceHolderKey", "");
                    long jOptLong = jSONObjectOptJSONObject2.optLong("reportDuration", 0L);
                    boolean zOptBoolean2 = jSONObjectOptJSONObject2.optBoolean("isTimeMillSecond", false);
                    boolean zOptBoolean3 = jSONObjectOptJSONObject2.optBoolean("markTimeStart", false);
                    boolean zOptBoolean4 = jSONObjectOptJSONObject2.optBoolean("isReportNow", false);
                    boolean zOptBoolean5 = jSONObjectOptJSONObject2.optBoolean("recordOpenOtherPage", false);
                    if (strOptString == null || strOptString.length() == 0) {
                        com.tencent.mm.sdk.platformtools.m2.e("updateClientReport", "gamelog.jsapi, updateClientReport , reportStr is null", objArr);
                    } else {
                        kotlin.jvm.internal.o.d(next);
                        kotlin.jvm.internal.o.d(strOptString);
                        if (zOptBoolean3) {
                            boolean z17 = x8.f182599a;
                            jElapsedRealtime = SystemClock.elapsedRealtime();
                        } else {
                            jElapsedRealtime = 0;
                        }
                        JSONObject jSONObject2 = jSONObjectOptJSONObject;
                        nv2.c cVar = new nv2.c(next, iOptInt, zOptBoolean, strOptString, strOptString2, zOptBoolean3, zOptBoolean4, jOptLong, zOptBoolean2, jElapsedRealtime, zOptBoolean5);
                        String strT = cVar.f314807d;
                        int i16 = cVar.f314805b;
                        if (zOptBoolean) {
                            nv2.b bVar2 = nv2.b.f314801a;
                            int iHashCode = bVar.f443391a.hashCode();
                            ConcurrentHashMap concurrentHashMap = nv2.b.f314802b;
                            ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) concurrentHashMap.get(Integer.valueOf(iHashCode));
                            if (concurrentHashMap2 == null) {
                                concurrentHashMap2 = new ConcurrentHashMap();
                            }
                            concurrentHashMap2.put(cVar.f314804a, cVar);
                            concurrentHashMap.put(Integer.valueOf(iHashCode), concurrentHashMap2);
                            nv2.b.f314803c.alive();
                            objArr = null;
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GamePageTimeReport", "gamelog.report, logId = " + i16 + ", recordReportData, reportContent = " + strT, null);
                            jSONObjectOptJSONObject = jSONObject2;
                        } else {
                            nv2.b bVar3 = nv2.b.f314801a;
                            ConcurrentHashMap concurrentHashMap3 = (ConcurrentHashMap) nv2.b.f314802b.get(Integer.valueOf(bVar.f443391a.hashCode()));
                            if (concurrentHashMap3 == null) {
                                concurrentHashMap3 = new ConcurrentHashMap();
                            }
                            if (concurrentHashMap3.containsKey(next)) {
                                concurrentHashMap3.remove(next);
                                String str = cVar.f314808e;
                                if (str != null && str.length() != 0) {
                                    z16 = false;
                                }
                                if (!z16) {
                                    strT = wk5.i0.t(cVar.f314807d, cVar.f314808e, String.valueOf(cVar.f314811h), false, 4, null);
                                }
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GamePageTimeReport", "gamelog.report, logId = " + i16 + ", reportNow, reportDuration:" + cVar.f314811h + ", reportContent = " + strT, null);
                                ql3.f.INSTANCE.e(i16, strT, cVar.f314810g, false);
                            } else {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GamePageTimeReport", "gamelog.report, logId = " + i16 + ", reportNow fail: recordData is null", null);
                            }
                            jSONObjectOptJSONObject = jSONObject2;
                            objArr = null;
                        }
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("updateClientReport", "gamelog.jsapi, updateClientReport , logId = " + iOptInt + "  not exist in globalConfig FrontEndReport", objArr);
                }
            }
        }
        bVar.a();
    }
}
