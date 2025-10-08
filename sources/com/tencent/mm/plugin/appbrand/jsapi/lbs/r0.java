package com.tencent.mm.plugin.appbrand.jsapi.lbs;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.location.model.LocationInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class r0 extends b {
    public static final int CTRL_INDEX = 902;
    public static final String NAME = "openMapApp";

    /* renamed from: t, reason: collision with root package name */
    public static final ArrayList f76664t = new h0();

    /* renamed from: h, reason: collision with root package name */
    public Map f76665h;

    /* renamed from: r, reason: collision with root package name */
    public r40.e0 f76672r;

    /* renamed from: i, reason: collision with root package name */
    public double f76666i = 0.0d;

    /* renamed from: m, reason: collision with root package name */
    public double f76667m = 0.0d;

    /* renamed from: n, reason: collision with root package name */
    public final HashMap f76668n = new HashMap();

    /* renamed from: o, reason: collision with root package name */
    public final y0 f76669o = new y0();

    /* renamed from: p, reason: collision with root package name */
    public final LocationInfo f76670p = new LocationInfo(false);

    /* renamed from: q, reason: collision with root package name */
    public final LocationInfo f76671q = new LocationInfo(false);

    /* renamed from: s, reason: collision with root package name */
    public boolean f76673s = false;

    static {
        new i0();
        new j0();
        new k0();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.lbs.b
    public void D(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        t8 t8Var = (t8) lVar;
        LocationInfo locationInfo = this.f76670p;
        if (jSONObject == null) {
            m2.e("MicroMsg.JsApiOpenMapApp", "data is null", null);
            t8Var.a(i16, o("fail:invalid data"));
            return;
        }
        m2.j("MicroMsg.JsApiOpenMapApp", "data:%s", jSONObject);
        if (!C(t8Var)) {
            HashMap map = new HashMap(1);
            map.put("errCode", -2);
            t8Var.a(i16, r("fail:system permission denied", map));
            return;
        }
        try {
            this.f76666i = jSONObject.getDouble("latitude");
            this.f76667m = jSONObject.getDouble("longitude");
            String string = jSONObject.getString(oa.b.DESTINATION);
            jSONObject.optString("preferApplication");
            locationInfo.f135915e = this.f76666i;
            locationInfo.f135916f = this.f76667m;
            locationInfo.f135918h = string;
            locationInfo.f135917g = 15;
            HashMap map2 = this.f76668n;
            map2.clear();
            if (jSONObject.has("poiId") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("poiId")) != null) {
                int i17 = 0;
                while (true) {
                    ArrayList arrayList = f76664t;
                    if (i17 >= arrayList.size()) {
                        break;
                    }
                    String strOptString = jSONObjectOptJSONObject.optString((String) arrayList.get(i17));
                    if (!x8.K0(strOptString)) {
                        map2.put((String) arrayList.get(i17), strOptString);
                    }
                    i17++;
                }
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.JsApiOpenMapApp", e16, "", new Object[0]);
        }
        String strN = k2.n(a3.d(), t8Var.getContext());
        if (strN.equals("language_default")) {
            k2.t(t8Var.getContext(), Locale.ENGLISH);
            strN = "en";
        } else {
            k2.t(t8Var.getContext(), k2.r(strN));
        }
        locationInfo.f135919i = strN;
        this.f76671q.f135919i = strN;
        if (this.f76672r == null) {
            r40.d0 d0Var = (r40.d0) bv4.n0.c(r40.d0.class);
            Context context = t8Var.getContext();
            ((q40.i0) d0Var).getClass();
            this.f76672r = new b13.d(context);
        }
        this.f76669o.a(t8Var.getRuntime());
        Bundle bundle = new Bundle();
        cd1.c cVar = (cd1.c) t8Var.B(cd1.c.class);
        if (cVar != null) {
            ((se.e) cVar).b("gcj02", new m0(this, t8Var, i16), bundle);
        }
    }
}
