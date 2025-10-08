package com.tencent.mm.plugin.appbrand.jsapi.lbs;

import android.content.Intent;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;

/* loaded from: classes8.dex */
public final class g implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ h f76637a;

    /* renamed from: b */
    public final /* synthetic */ t8 f76638b;

    /* renamed from: c */
    public final /* synthetic */ int f76639c;

    public g(h hVar, t8 t8Var, int i16) {
        this.f76637a = hVar;
        this.f76638b = t8Var;
        this.f76639c = i16;
    }

    @Override // ue.l
    public final boolean a(int i16, int i17, Intent intent) {
        h hVar = this.f76637a;
        if (i16 != hVar.f76642g) {
            return false;
        }
        int i18 = this.f76639c;
        t8 t8Var = this.f76638b;
        if (i17 != -1) {
            if (i17 != 0) {
                t8Var.a(i18, hVar.o("fail"));
                m2.e("MicroMsg.JsApiChoosePOI", "choose failed", null);
            } else {
                t8Var.a(i18, hVar.o("fail cancel"));
                m2.j("MicroMsg.JsApiChoosePOI", "choose canceled", null);
            }
        } else {
            if (intent == null) {
                t8Var.a(i18, hVar.o("fail:internal error"));
                return true;
            }
            HashMap map = new HashMap();
            int intExtra = intent.getIntExtra("get_poi_data_type", 0);
            map.put("type", Integer.valueOf(intExtra));
            if (intExtra == 1) {
                String stringExtra = intent.getStringExtra("get_city");
                kotlin.jvm.internal.o.d(stringExtra);
                map.put("city", stringExtra);
            } else if (intExtra == 2) {
                String stringExtra2 = intent.getStringExtra("get_poi_name");
                kotlin.jvm.internal.o.d(stringExtra2);
                map.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, stringExtra2);
                String stringExtra3 = intent.getStringExtra("get_poi_address");
                kotlin.jvm.internal.o.d(stringExtra3);
                map.put("address", stringExtra3);
                map.put("latitude", Float.valueOf(intent.getFloatExtra("get_lat", -1.0f)));
                map.put("longitude", Float.valueOf(intent.getFloatExtra("get_lng", -1.0f)));
            }
            t8Var.a(i18, hVar.r("ok", map));
        }
        return true;
    }
}
