package vq1;

import bv4.n0;
import com.tencent.mm.autogen.events.JsSdkCgiReportEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.yh;
import iw1.c0;
import iw1.e0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import oh5.f0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.b0;
import ph5.c1;
import wk5.h0;

/* loaded from: classes6.dex */
public final class x extends com.tencent.mm.sdk.event.n {

    /* renamed from: d, reason: collision with root package name */
    public Set f385496d;

    public x() {
        super(0);
    }

    public final boolean b(int i16) {
        Set set;
        if (this.f385496d == null) {
            this.f385496d = new LinkedHashSet();
            String strFa = ((oy1.e) ((e0) n0.c(e0.class))).Fa(c0.clicfg_data_report_sdk_cgi_liteapp_collect_report, "13", true);
            if (!kotlin.jvm.internal.o.b(strFa, "")) {
                kotlin.jvm.internal.o.d(strFa);
                Iterator it = ph5.n0.Q0(wk5.n0.b0(strFa, new String[]{"|"}, false, 0, 6, null)).iterator();
                while (it.hasNext()) {
                    Integer numG = h0.g((String) it.next());
                    if (numG != null && (set = this.f385496d) != null) {
                        set.add(numG);
                    }
                }
            }
        }
        Set set2 = this.f385496d;
        if (set2 != null) {
            return set2.contains(Integer.valueOf(i16));
        }
        return false;
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        JsSdkCgiReportEvent event = (JsSdkCgiReportEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        yh yhVar = event.f51795g;
        if (yhVar != null) {
            if (yhVar.f214645a <= 0) {
                m2.e("MicroMsg.JsCgiReportListener", "bizId err !! " + yhVar + ".businessId", null);
            } else {
                String str = yhVar.f214647c;
                if (str == null || str.length() == 0) {
                    m2.e("MicroMsg.JsCgiReportListener", "jsonInfoStringList empty !!", null);
                } else {
                    try {
                        JSONArray jSONArray = new JSONArray(yhVar.f214647c);
                        if (jSONArray.length() <= 0) {
                            m2.e("MicroMsg.JsCgiReportListener", "jsonArray empty !!", null);
                        } else {
                            n(yhVar.f214645a, yhVar.f214646b, jSONArray);
                        }
                    } catch (Exception unused) {
                        m2.e("MicroMsg.JsCgiReportListener", "parse json err !!", null);
                    }
                }
            }
        }
        return false;
    }

    public final List f(JSONArray jSONArray, int i16) {
        if (i16 >= 50) {
            m2.e("MicroMsg.JsCgiReportListener", "parseJsonArray get JSONArray data err! more than 50", null);
            return b0.c("more than 50");
        }
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i17 = 0; i17 < length; i17++) {
            Object objOpt = jSONArray.opt(i17);
            if (objOpt instanceof JSONObject) {
                arrayList.add(l((JSONObject) objOpt, i16 + 1));
            } else if (objOpt instanceof JSONArray) {
                kotlin.jvm.internal.o.d(objOpt);
                arrayList.add(f((JSONArray) objOpt, i16 + 1));
            } else {
                arrayList.add(objOpt);
            }
        }
        return arrayList;
    }

    public final Map l(JSONObject jSONObject, int i16) {
        Object objOpt;
        JSONObject jSONObject2;
        f0 f0Var;
        if (jSONObject == null) {
            return null;
        }
        if (i16 >= 50) {
            m2.e("MicroMsg.JsCgiReportListener", "parseJsonToMapString get JSONArray data err! more than 50 ", null);
            return c1.k(new oh5.l("__ERROR__", "more than 50"));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObject.keys();
        kotlin.jvm.internal.o.f(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String str = next instanceof String ? next : null;
            if (str != null && (objOpt = jSONObject.opt(str)) != null) {
                if (objOpt instanceof String) {
                    String strOptString = jSONObject.optString(str);
                    kotlin.jvm.internal.o.d(strOptString);
                    try {
                        jSONObject2 = new JSONObject(strOptString);
                    } catch (JSONException unused) {
                        jSONObject2 = null;
                    }
                    if (jSONObject2 != null) {
                        linkedHashMap.put(str, l(jSONObject2, i16 + 1));
                        f0Var = f0.f319900a;
                    } else {
                        f0Var = null;
                    }
                    if (f0Var == null) {
                        linkedHashMap.put(str, strOptString);
                    }
                } else if (objOpt instanceof Integer) {
                    linkedHashMap.put(str, Integer.valueOf(jSONObject.optInt(str)));
                } else if (objOpt instanceof Long) {
                    linkedHashMap.put(str, Long.valueOf(jSONObject.optLong(str)));
                } else if (objOpt instanceof Double) {
                    linkedHashMap.put(str, Double.valueOf(jSONObject.optDouble(str)));
                } else if (objOpt instanceof Boolean) {
                    linkedHashMap.put(str, Boolean.valueOf(jSONObject.optBoolean(str)));
                } else if (objOpt instanceof JSONArray) {
                    ArrayList arrayList = new ArrayList();
                    JSONArray jSONArray = (JSONArray) objOpt;
                    int length = jSONArray.length();
                    for (int i17 = 0; i17 < length; i17++) {
                        Object objOpt2 = jSONArray.opt(i17);
                        if (objOpt2 instanceof JSONObject) {
                            Map mapL = l((JSONObject) objOpt2, i16 + 1);
                            if (mapL != null) {
                                arrayList.add(mapL);
                            }
                        } else if (objOpt2 instanceof JSONArray) {
                            kotlin.jvm.internal.o.d(objOpt2);
                            arrayList.add(f((JSONArray) objOpt2, i16 + 1));
                        } else {
                            arrayList.add(objOpt2);
                        }
                    }
                    linkedHashMap.put(str, arrayList);
                } else if (objOpt instanceof JSONObject) {
                    linkedHashMap.put(str, l((JSONObject) objOpt, i16 + 1));
                } else {
                    linkedHashMap.put(str, objOpt);
                }
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x0165 A[Catch: Exception -> 0x02d2, TryCatch #4 {Exception -> 0x02d2, blocks: (B:3:0x0012, B:8:0x0020, B:10:0x0026, B:12:0x003e, B:14:0x004c, B:17:0x005a, B:18:0x005d, B:24:0x006d, B:28:0x0076, B:30:0x007f, B:35:0x008c, B:37:0x00a9, B:40:0x00b9, B:41:0x00bc, B:47:0x00cb, B:49:0x00d1, B:52:0x00da, B:54:0x00f3, B:56:0x0100, B:57:0x0103, B:63:0x0110, B:65:0x0116, B:68:0x011f, B:69:0x0135, B:71:0x0142, B:72:0x0145, B:76:0x014e, B:78:0x015b, B:82:0x0165, B:84:0x0180, B:88:0x01a8, B:90:0x01b7, B:91:0x01c3, B:99:0x0238, B:92:0x01ea, B:96:0x021e, B:31:0x0083, B:100:0x0243, B:102:0x024d, B:103:0x0255, B:105:0x025b, B:107:0x02be), top: B:120:0x0012 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void n(int r32, boolean r33, org.json.JSONArray r34) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 747
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vq1.x.n(int, boolean, org.json.JSONArray):void");
    }
}
