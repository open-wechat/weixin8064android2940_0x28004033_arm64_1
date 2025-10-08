package com.tencent.mm.ui.chatting.viewitems;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.autogen.events.LocationServerEvent;

/* loaded from: classes7.dex */
public class eo extends com.tencent.mm.ui.chatting.q5 {
    public eo(nx4.c cVar, int i16, com.tencent.mm.storage.i8 i8Var, View view) {
        super(cVar);
        if (i16 == 1) {
            b(new gt(i8Var, cVar.B(), com.tencent.mm.ui.chatting.adapter.p.f186801a, null, false));
        }
    }

    @Override // com.tencent.mm.ui.chatting.q5
    public void a(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        if (com.tencent.mm.sdk.platformtools.i9.SessionLocation.k(view.getContext(), null)) {
            b((gt) view.getTag());
        }
    }

    public final void b(gt gtVar) {
        int iT;
        com.tencent.mm.storage.i8 i8Var = gtVar.f180291a;
        ((we3.x) ((jp1.t) bv4.n0.c(jp1.t.class))).ga(i8Var.V0(), 1);
        String strJ = i8Var.j();
        boolean z16 = i8Var.J0() == 0;
        String strV0 = z16 ? i8Var.V0() : "";
        boolean zE4 = com.tencent.mm.storage.d3.E4(i8Var.V0());
        nx4.c cVar = this.f190062d;
        if (zE4 && z16 && !((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) cVar.f315255c.a(hx4.g.class))).f187075r && (iT = nt0.g9.t(strJ)) != -1) {
            strV0 = strJ.substring(0, iT).trim();
            strJ = strJ.substring(iT + 1).trim();
        }
        com.tencent.mm.storage.e8 e8VarS7 = ((com.tencent.mm.storage.k8) nt0.n8.b().v()).S7(strJ);
        if (!yy0.t1.b(strV0) && com.tencent.mm.storage.d3.E4(strV0)) {
            strV0 = "";
        }
        LocationServerEvent locationServerEvent = new LocationServerEvent();
        dl.fj fjVar = locationServerEvent.f51828g;
        fjVar.f212803a = 1;
        fjVar.f212805c = i8Var;
        locationServerEvent.e();
        dl.gj gjVar = locationServerEvent.f51829h;
        String str = gjVar.f212930a;
        String str2 = gjVar.f212931b;
        if (yy0.t1.b(e8VarS7.f183345f) && !e8VarS7.c()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LocationClickListener", "invalid poi: %s, %s", e8VarS7.f183345f, Boolean.valueOf(e8VarS7.c()));
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("kMsgId", i8Var.getMsgId());
        intent.putExtra("map_view_type", 1);
        intent.putExtra("map_indoor_support", 1);
        intent.putExtra("kwebmap_slat", e8VarS7.f183341b);
        intent.putExtra("kwebmap_lng", e8VarS7.f183342c);
        intent.putExtra("kwebmap_scale", e8VarS7.f183343d);
        intent.putExtra("kPoiName", e8VarS7.f183345f);
        ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
        intent.putExtra("kisUsername", nt0.x1.c(strV0));
        intent.putExtra("Kwebmap_locaion", str);
        intent.putExtra("kimg_path", py2.a.a());
        intent.putExtra("map_talker_name", i8Var.V0());
        intent.putExtra("view_type_key", 0);
        intent.putExtra("kwebmap_from_to", true);
        intent.putExtra("kPoi_url", e8VarS7.f183350k);
        intent.putExtra("kPoiid", e8VarS7.f183351l);
        intent.putExtra("KIsFromPoiList", e8VarS7.f183352m);
        intent.putExtra("KPoiCategoryTips", e8VarS7.f183353n);
        intent.putExtra("kPoiBusinessHour", e8VarS7.f183354o);
        intent.putExtra("KPoiPhone", e8VarS7.f183355p);
        intent.putExtra("KPoiPriceTips", e8VarS7.f183356q);
        intent.putExtra("kBuildingID", e8VarS7.f183357r);
        intent.putExtra("kFloorName", e8VarS7.f183358s);
        intent.putExtra("key_drawer_allow_no_poiid", true);
        String strQ0 = i8Var.Q0();
        if (strQ0 == null) {
            strQ0 = "";
        }
        intent.putExtra("soso_street_view_url", strQ0);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12809, 2, "");
        if (cVar.B()) {
            intent.putExtra("type_tag", 2);
        } else {
            intent.putExtra("type_tag", 1);
        }
        Bundle bundle = new Bundle();
        bundle.putInt("poi_from_chat_type", cVar.B() ? 2 : 1);
        bundle.putInt("poi_from_user_type", z16 ? 1 : 2);
        bundle.putString("poi_from_chat_name", z16 ? i8Var.V0() : rg0.j1.b().k());
        intent.putExtra("poi_from_chat_report_bundle", bundle);
        oq4.l.r(cVar.f315256d, oa.b.LOCATION, ".ui.RedirectUI", intent, 2002, new Cdo(this));
    }
}
