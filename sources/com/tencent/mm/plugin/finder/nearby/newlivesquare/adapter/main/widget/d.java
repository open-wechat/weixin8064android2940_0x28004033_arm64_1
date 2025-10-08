package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.widget;

import bv4.n0;
import c75.p;
import com.tencent.mm.plugin.finder.assist.z3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Set;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import ug2.i0;
import wq4.al2;
import wq4.cu2;
import yc2.p0;
import yc2.q3;

/* loaded from: classes3.dex */
public final class d extends p {

    /* renamed from: a */
    public final /* synthetic */ l f115112a;

    public d(l lVar) {
        this.f115112a = lVar;
    }

    @Override // c75.p
    public void b(Set recordsSet) {
        o.g(recordsSet, "recordsSet");
        m2.j("LiveSquareShoppingWidget", "onExposeTimeRecorded: size = " + recordsSet.size(), null);
    }

    @Override // c75.p
    public void c(c75.j item) throws JSONException {
        o.g(item, "item");
        c75.c cVar = item.f20381a;
        i0 i0Var = cVar instanceof i0 ? (i0) cVar : null;
        if (i0Var != null) {
            p0 p0Var = (p0) n0.c(p0.class);
            l lVar = this.f115112a;
            long j16 = lVar.f115134d;
            long j17 = lVar.f115135e;
            String str = lVar.f115136f;
            al2 al2Var = lVar.f115140j;
            String strValueOf = String.valueOf(al2Var.getInteger(5));
            q3 q3Var = q3.f434349e;
            lf0.g gVar = new lf0.g();
            gVar.o("commerceAction", 1);
            gVar.o("reason_type", 2);
            cu2 cu2Var = i0Var.f372853e;
            gVar.p("productid", cu2Var.getLong(0));
            p0Var.Na(j16, j17, str, strValueOf, 12, gVar.toString(), "");
            z3 z3Var = z3.f97244a;
            String strValueOf2 = String.valueOf(al2Var.getInteger(5));
            String string = al2Var.getString(1);
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("liveid_id", Long.valueOf(lVar.f115134d));
            jSONObject.putOpt("productid", Long.valueOf(cu2Var.getLong(0)));
            z3Var.a(strValueOf2, "", string, "topic_page_single_commo_card", jSONObject.toString());
        }
    }
}
