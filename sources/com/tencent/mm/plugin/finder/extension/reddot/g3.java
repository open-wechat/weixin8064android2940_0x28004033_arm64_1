package com.tencent.mm.plugin.finder.extension.reddot;

import com.tencent.mm.plugin.finder.storage.a20;
import nt0.kc;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.kr2;
import wq4.q10;

/* loaded from: classes9.dex */
public final class g3 {

    /* renamed from: a, reason: collision with root package name */
    public final oh5.g f99731a = oh5.h.a(f3.f99699d);

    /* renamed from: b, reason: collision with root package name */
    public final oh5.g f99732b = oh5.h.a(e3.f99668d);

    /* renamed from: c, reason: collision with root package name */
    public JSONArray f99733c;

    public final synchronized void a(String path, String tipsUuid, ra redDotCtrlInfo) {
        boolean z16;
        Object next;
        oh5.f0 f0Var;
        boolean z17;
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(tipsUuid, "tipsUuid");
        kotlin.jvm.internal.o.g(redDotCtrlInfo, "redDotCtrlInfo");
        kr2 kr2VarP0 = redDotCtrlInfo.P0(path);
        if (kr2VarP0 != null) {
            JSONArray jSONArrayD = this.f99733c;
            if (jSONArrayD == null) {
                jSONArrayD = d();
            }
            this.f99733c = jSONArrayD;
            ys4.b bVar = new ys4.b(jSONArrayD);
            while (true) {
                z16 = true;
                if (!bVar.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = bVar.next();
                    if ((next instanceof JSONObject) && kotlin.jvm.internal.o.b(((JSONObject) next).optString("KEY_TIPS_UUID"), tipsUuid)) {
                        break;
                    }
                }
            }
            JSONObject jSONObject = next instanceof JSONObject ? (JSONObject) next : null;
            if (jSONObject != null) {
                long jOptLong = jSONObject.optLong("KEY_EXPOSE_INTERVAL");
                long jOptLong2 = jSONObject.optLong("KEY_LAST_EXPOSE_TIME");
                if (jOptLong2 > 0) {
                    q10 q10Var = kr2VarP0.f403382q;
                    if (q10Var == null) {
                        q10Var = new q10();
                    }
                    kr2VarP0.f403382q = q10Var;
                    q10Var.f407912n = jOptLong / 1000;
                    q10Var.f407913o = (kc.c() - jOptLong2) / 1000;
                }
                StringBuilder sb6 = new StringBuilder();
                sb6.append("fillExposeInfo path=");
                sb6.append(path);
                sb6.append(",tipsUuid=");
                sb6.append(tipsUuid);
                sb6.append(",cache exposeIntervalMs=");
                q10 q10Var2 = kr2VarP0.f403382q;
                sb6.append(q10Var2 != null ? Long.valueOf(q10Var2.f407912n) : null);
                sb6.append(" lastExposeTime=");
                sb6.append(jOptLong2);
                sb6.append('!');
                com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotExposeHandler", sb6.toString(), null);
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
                    z17 = true;
                } else {
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                    z17 = false;
                }
                if (!z17 && !vs4.c.a()) {
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    z16 = false;
                }
                if (z16) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotExposeHandler", "fillExposeInfo path=" + path + ",tipsUuid=" + tipsUuid + ",cache not found!", null);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(boolean r20, java.lang.String r21, pp2.h9 r22) {
        /*
            Method dump skipped, instructions count: 928
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.extension.reddot.g3.b(boolean, java.lang.String, pp2.h9):void");
    }

    public final synchronized oh5.l c(String path) {
        Object next;
        kotlin.jvm.internal.o.g(path, "path");
        JSONArray jSONArrayD = this.f99733c;
        if (jSONArrayD == null) {
            jSONArrayD = d();
        }
        this.f99733c = jSONArrayD;
        ys4.b bVar = new ys4.b(jSONArrayD);
        while (true) {
            if (!bVar.hasNext()) {
                next = null;
                break;
            }
            next = bVar.next();
            if ((next instanceof JSONObject) && kotlin.jvm.internal.o.b(((JSONObject) next).optString("KEY_REDDOT_PATH"), path)) {
                break;
            }
        }
        JSONObject jSONObject = next instanceof JSONObject ? (JSONObject) next : null;
        if (jSONObject != null) {
            return new oh5.l(Long.valueOf(jSONObject.optLong("KEY_EXPOSE_INTERVAL")), Long.valueOf(jSONObject.optLong("KEY_LAST_EXPOSE_TIME")));
        }
        return null;
    }

    public final JSONArray d() {
        Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_FINDER_REDDOT_EXPOSE_CONF_STRING_SYNC, "");
        kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.String");
        try {
            JSONArray jSONArray = new JSONArray((String) objM);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotExposeHandler", "getExposeInfo:" + jSONArray, null);
            return jSONArray;
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.RedDotExposeHandler", e16.getMessage(), null);
            return new JSONArray();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0256  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(com.tencent.mm.autogen.events.RedDotExposureEventEvent r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 694
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.extension.reddot.g3.e(com.tencent.mm.autogen.events.RedDotExposureEventEvent):void");
    }
}
