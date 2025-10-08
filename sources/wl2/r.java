package wl2;

import com.tencent.mm.sdk.platformtools.m2;
import g32.z5;
import oe2.s4;
import org.json.JSONObject;
import rg0.j1;
import wq4.ku2;

/* loaded from: classes2.dex */
public final class r extends h42.d {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ w f393443g;

    public r(w wVar) {
        this.f393443g = wVar;
    }

    @Override // h42.d
    public boolean m0(h42.c dispatcher, h42.a event) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(event, "event");
        return event instanceof g42.f;
    }

    @Override // h42.d
    public void n0(h42.a ev5) {
        kotlin.jvm.internal.o.g(ev5, "ev");
        if (ev5 instanceof g42.f) {
            g42.f fVar = (g42.f) ev5;
            if (fVar.f236016d == 3) {
                w wVar = this.f393443g;
                String str = wVar.f393448d;
                StringBuilder sb6 = new StringBuilder("PlayEvent ev.video:");
                s4 s4Var = fVar.f236019g;
                sb6.append(s4Var != null ? s4Var.hashCode() : 0);
                sb6.append(", offset:");
                sb6.append(fVar.f236020h);
                m2.j(str, sb6.toString(), null);
                if (kotlin.jvm.internal.o.b(wVar.f393456o, fVar.f236019g) && Math.abs(fVar.f236020h - wVar.f393457p) <= 2 && wVar.f393457p != fVar.f236020h) {
                    wVar.f393454m++;
                }
                wVar.f393456o = fVar.f236019g;
                wVar.f393457p = fVar.f236020h;
                if (Math.max(wVar.f393452h - wVar.f393454m, 0) > 0 && !wVar.f393455n) {
                    q qVar = wVar.f393450f;
                    if (qVar != null) {
                        ku2 ku2Var = qVar.f393434b;
                        qVar.a();
                        try {
                            String string = ku2Var.getString(5);
                            if (string == null) {
                                string = "";
                            }
                            JSONObject jSONObject = new JSONObject(string);
                            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("weapp_extra_data");
                            if (jSONObjectOptJSONObject == null) {
                                jSONObjectOptJSONObject = new JSONObject();
                            }
                            jSONObject.put("report_type", 1);
                            jSONObject.put("report_link", ku2Var.getString(3));
                            jSONObject.put("viewable", true);
                            jSONObject.put("exposure_type", 1);
                            jSONObjectOptJSONObject.put("exp_time", qVar.f393438f);
                            jSONObjectOptJSONObject.put("clk_time", 0);
                            jSONObject.put("weapp_extra_data", jSONObjectOptJSONObject.toString());
                            String string2 = jSONObject.toString();
                            kotlin.jvm.internal.o.f(string2, "toString(...)");
                            j1.d().g(new z5(1, string2));
                        } catch (Throwable th6) {
                            m2.n(qVar.f393435c, th6, "reportFirstPlay", new Object[0]);
                        }
                    }
                    wVar.f393455n = true;
                }
                ah0.v.V(new s(wVar));
            }
        }
    }
}
