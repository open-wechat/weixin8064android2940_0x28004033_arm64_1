package com.tencent.mm.plugin.expt.hellhound.ext.session.config;

import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.SessionConfigChangeEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dl.st;
import h65.j;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.jo5;
import wq4.ko5;
import wq4.lo5;
import wq4.mo5;
import wq4.no5;
import wq4.oo5;

/* loaded from: classes14.dex */
public final class d {

    /* renamed from: b, reason: collision with root package name */
    public static d f94246b;

    /* renamed from: a, reason: collision with root package name */
    public final IListener f94247a;

    public d() {
        final b0 b0Var = b0.f50648d;
        this.f94247a = new IListener<SessionConfigChangeEvent>(b0Var) { // from class: com.tencent.mm.plugin.expt.hellhound.ext.session.config.HellSessionCloudConfig$1
            {
                this.__eventId = 1791753826;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                int i16;
                h65.d dVarE;
                JSONArray jSONArray;
                int i17;
                JSONArray jSONArray2;
                SessionConfigChangeEvent sessionConfigChangeEvent = (SessionConfigChangeEvent) iEvent;
                if (sessionConfigChangeEvent == null) {
                    return false;
                }
                st stVar = sessionConfigChangeEvent.f52100g;
                m2.j("HABBYGE-MALI.HellSessionCloudConfig", "mSessionConfigChangeEvent callback json: %s", stVar.f214124a);
                m2.j("HABBYGE-MALI.HellSessionCloudConfig", "mSessionConfigChangeEvent callback isDel: %b", stVar.f214126c);
                m2.j("HABBYGE-MALI.HellSessionCloudConfig", "mSessionConfigChangeEvent callback: %b", stVar.f214125b);
                if (stVar.f214126c.booleanValue()) {
                    ko5 ko5VarA = cy1.b.a();
                    if (ko5VarA == null) {
                        ko5VarA = new ko5();
                    }
                    ko5VarA.f403313d = true;
                    ko5VarA.f403314e = false;
                    cy1.b.b(ko5VarA);
                    return false;
                }
                ko5 ko5Var = new ko5();
                ko5Var.f403313d = false;
                ko5Var.f403314e = stVar.f214125b.booleanValue();
                String str = stVar.f214124a;
                if (str == null || str.isEmpty()) {
                    return false;
                }
                String str2 = stVar.f214124a;
                this.f94235d.getClass();
                try {
                    JSONArray jSONArrayOptJSONArray = new JSONObject(str2).optJSONArray("sessions");
                    LinkedList linkedList = new LinkedList();
                    LinkedList linkedList2 = new LinkedList();
                    LinkedList linkedList3 = new LinkedList();
                    int length = jSONArrayOptJSONArray.length();
                    int i18 = 0;
                    lo5 lo5Var = null;
                    while (i18 < length) {
                        try {
                            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i18);
                            if (jSONObjectOptJSONObject == null) {
                                jSONArray = jSONArrayOptJSONArray;
                            } else {
                                String sid = jSONObjectOptJSONObject.optString(TPReportKeys.LiveExKeys.LIVE_EX_STREAM_ID);
                                jSONArray = jSONArrayOptJSONArray;
                                if (c.f94238a.h(sid)) {
                                    jo5 jo5Var = new jo5();
                                    jo5Var.f402585d = sid;
                                    jo5Var.f402586e = jSONObjectOptJSONObject.optString("prePage");
                                    jo5Var.f402587f = jSONObjectOptJSONObject.optString("pageName");
                                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("sessionParams");
                                    if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                                        jo5Var.f402588g = jSONArrayOptJSONArray2.optJSONObject(0).optString("expect");
                                    }
                                    linkedList2.add(jo5Var);
                                } else {
                                    o.g(sid, "sid");
                                    if (o.b("131", sid)) {
                                        lo5Var = new lo5();
                                        lo5Var.f404287d = sid;
                                        lo5Var.f404288e = jSONObjectOptJSONObject.optString("prePage");
                                        lo5Var.f404289f = jSONObjectOptJSONObject.optString("pageName");
                                        JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject.optJSONArray("sessionParams");
                                        if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() > 1) {
                                            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray3.optJSONObject(0);
                                            JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray3.optJSONObject(1);
                                            lo5Var.f404290g = jSONObjectOptJSONObject2.optString("expect");
                                            lo5Var.f404291h = jSONObjectOptJSONObject3.optString("expect");
                                        }
                                    } else {
                                        JSONArray jSONArrayOptJSONArray4 = jSONObjectOptJSONObject.optJSONArray("sessionParams");
                                        if (jSONArrayOptJSONArray4 == null || jSONArrayOptJSONArray4.length() <= 0) {
                                            mo5 mo5Var = new mo5();
                                            mo5Var.f405057d = sid;
                                            mo5Var.f405058e = jSONObjectOptJSONObject.optString("prePage");
                                            mo5Var.f405059f = jSONObjectOptJSONObject.optString("pageName");
                                            linkedList.add(mo5Var);
                                        } else {
                                            oo5 oo5Var = new oo5();
                                            oo5Var.f406705d = sid;
                                            oo5Var.f406706e = jSONObjectOptJSONObject.optString("prePage");
                                            oo5Var.f406707f = jSONObjectOptJSONObject.optString("pageName");
                                            int length2 = jSONArrayOptJSONArray4.length();
                                            ArrayList arrayList = new ArrayList();
                                            int i19 = 0;
                                            while (i19 < length2) {
                                                JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray4.optJSONObject(i19);
                                                if (jSONObjectOptJSONObject4 == null) {
                                                    i17 = length2;
                                                    jSONArray2 = jSONArrayOptJSONArray4;
                                                } else {
                                                    i17 = length2;
                                                    no5 no5Var = new no5();
                                                    jSONArray2 = jSONArrayOptJSONArray4;
                                                    no5Var.f405879d = jSONObjectOptJSONObject4.optString("className");
                                                    no5Var.f405880e = jSONObjectOptJSONObject4.optString("dataPath");
                                                    no5Var.f405881f = jSONObjectOptJSONObject4.optString("expect");
                                                    arrayList.add(no5Var);
                                                }
                                                i19++;
                                                length2 = i17;
                                                jSONArrayOptJSONArray4 = jSONArray2;
                                            }
                                            if (!arrayList.isEmpty()) {
                                                oo5Var.f406708g.addAll(arrayList);
                                            }
                                            linkedList3.add(oo5Var);
                                        }
                                    }
                                }
                            }
                            i18++;
                            jSONArrayOptJSONArray = jSONArray;
                        } catch (Exception e16) {
                            m2.n("HABBYGE-MALI.HellSessionCloudConfig", e16, "SessionConfigJson parse2 crash", new Object[0]);
                            i16 = 0;
                            dVarE = null;
                            return dVarE == null ? false : false;
                        }
                    }
                    dVarE = j.e(linkedList, linkedList2, lo5Var, linkedList3);
                    i16 = 0;
                } catch (JSONException e17) {
                    i16 = 0;
                    m2.n("HABBYGE-MALI.HellSessionCloudConfig", e17, "SessionConfigJson parse1 crash", new Object[0]);
                }
                if (dVarE == null && dVarE.h() > 0) {
                    ko5Var.f403315f.addAll((Collection) dVarE.a(i16));
                    ko5Var.f403316g.addAll((Collection) dVarE.a(1));
                    ko5Var.f403317h = (lo5) dVarE.a(2);
                    ko5Var.f403318i.addAll((Collection) dVarE.a(3));
                    cy1.b.b(ko5Var);
                    m2.j("HABBYGE-MALI.HellSessionCloudConfig", "mSessionConfigChangeEvent callback: END", null);
                    return false;
                }
            }
        };
    }

    public static d a() {
        if (f94246b == null) {
            synchronized (d.class) {
                if (f94246b == null) {
                    f94246b = new d();
                }
            }
        }
        return f94246b;
    }
}
