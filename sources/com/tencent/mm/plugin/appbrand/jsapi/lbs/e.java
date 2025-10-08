package com.tencent.mm.plugin.appbrand.jsapi.lbs;

import android.content.Intent;
import com.tencent.mm.modelgeo.Addr;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;

/* loaded from: classes.dex */
public class e implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ t8 f76620a;

    /* renamed from: b */
    public final /* synthetic */ int f76621b;

    /* renamed from: c */
    public final /* synthetic */ f f76622c;

    public e(f fVar, t8 t8Var, int i16) {
        this.f76622c = fVar;
        this.f76620a = t8Var;
        this.f76621b = i16;
    }

    @Override // ue.l
    public boolean a(int i16, int i17, Intent intent) {
        f fVar = this.f76622c;
        if (i16 != fVar.f76623g) {
            return false;
        }
        int i18 = this.f76621b;
        t8 t8Var = this.f76620a;
        if (i17 == -1) {
            if (intent == null) {
                t8Var.a(i18, fVar.o("fail"));
                m2.e("MicroMsg.JsApiChooseLocation", "location result is empty!", null);
                return true;
            }
            Addr addr = (Addr) intent.getParcelableExtra("key_pick_addr");
            HashMap map = new HashMap();
            if (addr != null) {
                m2.j("MicroMsg.JsApiChooseLocation", "addr: " + addr.toString(), null);
                map.put("address", addr.a());
                map.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, addr.c());
                map.put("latitude", Float.valueOf(addr.f66786t));
                map.put("longitude", Float.valueOf(addr.f66787u));
                map.get("address");
                map.get(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
                t8Var.a(i18, fVar.r("ok", map));
            } else {
                t8Var.a(i18, fVar.o("fail"));
                m2.e("MicroMsg.JsApiChooseLocation", "location result is empty!", null);
            }
        } else if (i17 == 0) {
            t8Var.a(i18, fVar.o("fail:cancel"));
            m2.e("MicroMsg.JsApiChooseLocation", "location result is cancel!", null);
        } else {
            t8Var.a(i18, fVar.o("fail"));
            m2.e("MicroMsg.JsApiChooseLocation", "location result is fail!", null);
        }
        return true;
    }
}
