package com.tencent.mm.plugin.expt.hellhound.ext.session.config;

import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.SessionUBAConfigChangeEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import dl.wt;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.ap5;
import wq4.bp5;
import wq4.js4;

/* loaded from: classes9.dex */
public final class f {

    /* renamed from: b, reason: collision with root package name */
    public static f f94250b;

    /* renamed from: a, reason: collision with root package name */
    public final IListener f94251a;

    public f() {
        final b0 b0Var = b0.f50648d;
        this.f94251a = new IListener<SessionUBAConfigChangeEvent>(b0Var) { // from class: com.tencent.mm.plugin.expt.hellhound.ext.session.config.HellSessionUBACloudConfig$1
            {
                this.__eventId = -2095890790;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r12v1, types: [org.json.JSONArray] */
            /* JADX WARN: Type inference failed for: r15v0 */
            /* JADX WARN: Type inference failed for: r15v1, types: [int] */
            /* JADX WARN: Type inference failed for: r15v3 */
            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ArrayList arrayList;
                JSONArray jSONArrayOptJSONArray;
                int length;
                JSONArray jSONArray;
                int length2;
                JSONArray jSONArray2;
                SessionUBAConfigChangeEvent sessionUBAConfigChangeEvent = (SessionUBAConfigChangeEvent) iEvent;
                boolean z16 = false;
                if (sessionUBAConfigChangeEvent != null) {
                    wt wtVar = sessionUBAConfigChangeEvent.f52104g;
                    m2.j("HABBYGE-MALI.HellSessionUBACloudConfig", "mSessionUBAListener: %b, %s", wtVar.f214499b, wtVar.f214498a);
                    if (wtVar.f214499b.booleanValue()) {
                        ap5 ap5VarA = cy1.g.a();
                        if (ap5VarA == null) {
                            ap5VarA = new ap5();
                        }
                        ap5VarA.f394988d = true;
                        try {
                            gx1.c.d("mkv_k_hellsubascld", ap5VarA.toByteArray());
                        } catch (Exception e16) {
                            m2.n("HABBYGE-MALI.HellSessionUBACloudConfigDao", e16, "HellSessionUBACloudConfigDao writeBack", new Object[0]);
                        }
                    } else {
                        ap5 ap5Var = new ap5();
                        ap5Var.f394988d = false;
                        String str = wtVar.f214498a;
                        if (str != null && !str.isEmpty()) {
                            String str2 = wtVar.f214498a;
                            this.f94237d.getClass();
                            try {
                                jSONArrayOptJSONArray = new JSONObject(str2).optJSONArray("sessionUBAConfigs");
                            } catch (JSONException e17) {
                                m2.n("HABBYGE-MALI.HellSessionUBACloudConfig", e17, "HellSessionUBACloudConfig parse crash", new Object[0]);
                            }
                            if (jSONArrayOptJSONArray == null || (length = jSONArrayOptJSONArray.length()) <= 0) {
                                arrayList = null;
                            } else {
                                arrayList = new ArrayList();
                                int i16 = 0;
                                while (i16 < length) {
                                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i16);
                                    if (jSONObjectOptJSONObject == null) {
                                        jSONArray = jSONArrayOptJSONArray;
                                    } else {
                                        bp5 bp5Var = new bp5();
                                        bp5Var.f395807d = jSONObjectOptJSONObject.optString("pageName");
                                        ?? OptJSONArray = jSONObjectOptJSONObject.optJSONArray("businessParams");
                                        if (OptJSONArray != 0 && (length2 = OptJSONArray.length()) > 0) {
                                            for (?? r152 = z16; r152 < length2; r152++) {
                                                JSONObject jSONObjectOptJSONObject2 = OptJSONArray.optJSONObject(r152);
                                                if (jSONObjectOptJSONObject2 == null) {
                                                    jSONArray2 = jSONArrayOptJSONArray;
                                                } else {
                                                    js4 js4Var = new js4();
                                                    jSONArray2 = jSONArrayOptJSONArray;
                                                    js4Var.f402672d = jSONObjectOptJSONObject2.optString("className");
                                                    js4Var.f402673e = jSONObjectOptJSONObject2.optString("dataPath");
                                                    js4Var.f402674f = jSONObjectOptJSONObject2.optString("action");
                                                    bp5Var.f395808e.add(js4Var);
                                                }
                                                jSONArrayOptJSONArray = jSONArray2;
                                            }
                                        }
                                        jSONArray = jSONArrayOptJSONArray;
                                        arrayList.add(bp5Var);
                                    }
                                    i16++;
                                    jSONArrayOptJSONArray = jSONArray;
                                    z16 = false;
                                }
                            }
                            if (arrayList != null && !arrayList.isEmpty()) {
                                ap5Var.f394989e.addAll(arrayList);
                            }
                        }
                        try {
                            gx1.c.d("mkv_k_hellsubascld", ap5Var.toByteArray());
                            z16 = false;
                        } catch (Exception e18) {
                            z16 = false;
                            m2.n("HABBYGE-MALI.HellSessionUBACloudConfigDao", e18, "HellSessionUBACloudConfigDao writeBack", new Object[0]);
                        }
                        m2.j("HABBYGE-MALI.HellSessionUBACloudConfig", "mSessionUBAListener callback: END", null);
                    }
                }
                return z16;
            }
        };
    }

    public static f a() {
        if (f94250b == null) {
            synchronized (f.class) {
                if (f94250b == null) {
                    f94250b = new f();
                }
            }
        }
        return f94250b;
    }
}
