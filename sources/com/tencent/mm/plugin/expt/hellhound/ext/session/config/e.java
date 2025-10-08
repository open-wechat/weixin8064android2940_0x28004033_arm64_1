package com.tencent.mm.plugin.expt.hellhound.ext.session.config;

import android.text.TextUtils;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.SessionPageConfigChangeEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import fy1.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import wq4.js4;
import wq4.qm6;
import wq4.ro5;
import wq4.so5;
import wq4.vo5;
import wq4.vt3;

/* loaded from: classes14.dex */
public class e {

    /* renamed from: b, reason: collision with root package name */
    public static e f94248b;

    /* renamed from: a, reason: collision with root package name */
    public final IListener f94249a;

    public e() {
        final b0 b0Var = b0.f50648d;
        this.f94249a = new IListener<SessionPageConfigChangeEvent>(b0Var) { // from class: com.tencent.mm.plugin.expt.hellhound.ext.session.config.HellSessionPageCloudConfig$1
            {
                this.__eventId = -2053259629;
            }

            /* JADX WARN: Removed duplicated region for block: B:126:0x034b  */
            @Override // com.tencent.mm.sdk.event.IListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public boolean callback(com.tencent.mm.sdk.event.IEvent r27) {
                /*
                    Method dump skipped, instructions count: 977
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.expt.hellhound.ext.session.config.HellSessionPageCloudConfig$1.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
    }

    public static e a() {
        if (f94248b == null) {
            synchronized (e.class) {
                if (f94248b == null) {
                    f94248b = new e();
                }
            }
        }
        return f94248b;
    }

    public vo5 b(long j16) {
        so5 so5VarA = cy1.e.a();
        if (so5VarA != null) {
            LinkedList linkedList = so5VarA.f410053d;
            if (!linkedList.isEmpty()) {
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    vo5 vo5Var = (vo5) it.next();
                    if (vo5Var != null && vo5Var.f412693e == j16) {
                        return vo5Var;
                    }
                }
            }
        }
        return null;
    }

    public final void c(js4 js4Var, List list, boolean z16) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (Object obj : list) {
            if (obj instanceof vt3) {
                vt3 vt3Var = (vt3) obj;
                if (js4Var.f402672d.equals(vt3Var.f412840e)) {
                    String str = vt3Var.f412841f;
                    js4Var.f402675g = str;
                    if (TextUtils.isEmpty(str)) {
                        k.b(124L);
                    } else {
                        k.b(138L);
                    }
                    m2.j("HABBYGE-MALI.HellSessionPageCloudConfig", "paramPaoguard, classNameProguard: %s, %s, %b", vt3Var.f412840e, vt3Var.f412841f, Boolean.valueOf(z16));
                } else if (js4Var.f402673e.equals(vt3Var.f412840e)) {
                    vt3 vt3Var2 = new vt3();
                    js4Var.f402676h = vt3Var2;
                    vt3Var2.f412839d = !z16 ? 1 : 0;
                    String str2 = js4Var.f402673e;
                    vt3Var2.f412840e = str2;
                    vt3Var2.f412841f = vt3Var.f412841f;
                    if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(vt3Var.f412841f)) {
                        k.b(125L);
                    } else {
                        k.b(139L);
                    }
                    m2.j("HABBYGE-MALI.HellSessionPageCloudConfig", "paramPaoguard, dataPathProguard: type=%s, key=%s, val=%s, isView=%b", Integer.valueOf(js4Var.f402676h.f412839d), js4Var.f402673e, vt3Var.f412841f, Boolean.valueOf(z16));
                }
            }
        }
    }

    public final void d(JSONObject jSONObject, List list, ro5 ro5Var) {
        int length;
        int length2;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("viewOp");
        if (jSONArrayOptJSONArray == null || (length = jSONArrayOptJSONArray.length()) <= 0) {
            return;
        }
        m2.j("HABBYGE-MALI.HellSessionPageCloudConfig", "viewOp, viewOpArrayLength=%d", Integer.valueOf(length));
        for (int i16 = 0; i16 < length; i16++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i16);
            if (jSONObjectOptJSONObject != null) {
                qm6 qm6Var = new qm6();
                qm6Var.f408396e = jSONObjectOptJSONObject.optInt("type");
                qm6Var.f408400i = jSONObjectOptJSONObject.optString("viewId");
                qm6Var.f408397f = jSONObjectOptJSONObject.optString("class");
                qm6Var.f408398g = jSONObjectOptJSONObject.optInt("action");
                m2.j("HABBYGE-MALI.HellSessionPageCloudConfig", "viewOp, class=%s, resName=%s, type=%d", qm6Var.f408397f, qm6Var.f408400i, Integer.valueOf(qm6Var.f408396e));
                if (list != null && !list.isEmpty()) {
                    for (Object obj : list) {
                        if (obj instanceof vt3) {
                            vt3 vt3Var = (vt3) obj;
                            m2.j("HABBYGE-MALI.HellSessionPageCloudConfig", "viewOp, resName=%s, key=%s, val=%s", qm6Var.f408400i, vt3Var.f412840e, vt3Var.f412841f);
                            if (qm6Var.f408400i.equals(vt3Var.f412840e)) {
                                boolean zIsEmpty = TextUtils.isEmpty(vt3Var.f412841f);
                                qm6Var.f408395d = zIsEmpty ? qm6Var.f408400i : vt3Var.f412841f;
                                if (zIsEmpty) {
                                    k.b(126L);
                                } else {
                                    k.b(136L);
                                }
                            } else if (qm6Var.f408397f.equals(vt3Var.f412840e)) {
                                String str = vt3Var.f412841f;
                                qm6Var.f408401m = str;
                                if (TextUtils.isEmpty(str)) {
                                    k.b(127L);
                                } else {
                                    k.b(137L);
                                }
                            }
                        }
                    }
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("businessParams");
                if (jSONArrayOptJSONArray2 != null && (length2 = jSONArrayOptJSONArray2.length()) > 0) {
                    m2.j("HABBYGE-MALI.HellSessionPageCloudConfig", "viewOp, viewOpParamJArraySize=%d", Integer.valueOf(length2));
                    ArrayList arrayList = new ArrayList();
                    for (int i17 = 0; i17 < length2; i17++) {
                        JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i17);
                        if (jSONObjectOptJSONObject2 != null) {
                            js4 js4Var = new js4();
                            js4Var.f402672d = jSONObjectOptJSONObject2.optString("className");
                            js4Var.f402673e = jSONObjectOptJSONObject2.optString("dataPath");
                            c(js4Var, list, true);
                            m2.j("HABBYGE-MALI.HellSessionPageCloudConfig", "viewOp, pageParam.className=%s, pageParam.dataPath=%s, ", js4Var.f402672d, js4Var.f402673e);
                            arrayList.add(js4Var);
                        }
                    }
                    LinkedList linkedList = qm6Var.f408399h;
                    linkedList.addAll(arrayList);
                    m2.j("HABBYGE-MALI.HellSessionPageCloudConfig", "viewOp, viewOp.businessParams=%d", Integer.valueOf(linkedList.size()));
                }
                ro5Var.f409208f.addLast(qm6Var);
            }
        }
    }
}
