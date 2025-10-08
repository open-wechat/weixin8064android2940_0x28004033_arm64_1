package com.tencent.mm.plugin.finder.assist;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import dz0.pa;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;
import wq4.al2;
import wq4.cu2;
import wq4.hj0;

/* loaded from: classes2.dex */
public final class u3 {

    /* renamed from: a */
    public static final u3 f97096a = new u3();

    public final void a(al2 al2Var, BaseFinderFeed feed, String actionValue) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(actionValue, "actionValue");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveFeedExptReportUtil", "doExtStatsReport actionValue: ".concat(actionValue), null);
        hj0 hj0Var = new hj0();
        hj0Var.set(0, Long.valueOf(feed.getFeedObject().getId()));
        hj0Var.set(1, feed.getFeedObject().field_username);
        hj0Var.set(2, feed.c0());
        hj0Var.set(3, actionValue);
        ((j00.m) ((m00.h0) bv4.n0.c(m00.h0.class))).da(al2Var, 18054, hj0Var);
    }

    public final void b(al2 al2Var, BaseFinderFeed feed, List actionValue) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(actionValue, "actionValue");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveFeedExptReportUtil", "doExtStatsReport actionValue: " + actionValue, null);
        LinkedList linkedList = new LinkedList();
        Iterator it = actionValue.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            hj0 hj0Var = new hj0();
            hj0Var.set(0, Long.valueOf(feed.getFeedObject().getId()));
            hj0Var.set(1, feed.getFeedObject().field_username);
            hj0Var.set(2, feed.c0());
            hj0Var.set(3, str);
            linkedList.add(hj0Var);
        }
        ((j00.m) ((m00.h0) bv4.n0.c(m00.h0.class))).getClass();
        ((dz0.d2) ((pa) bv4.n0.c(pa.class))).getClass();
        rg0.j1.d().g(new g32.u4(al2Var, 18054, linkedList, (String) null));
    }

    public final void c(al2 al2Var, yc2.r1 eid, HashMap reportMap) {
        kotlin.jvm.internal.o.g(eid, "eid");
        kotlin.jvm.internal.o.g(reportMap, "reportMap");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveFeedExptReportUtil", "report23057 map: " + reportMap, null);
        bv4.m mVarC = bv4.n0.c(qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.w4((qa) mVarC, eid, reportMap, al2Var != null ? al2Var.getString(1) : null, al2Var != null ? Integer.valueOf(al2Var.getInteger(5)).toString() : null, null, null, false, 112, null);
    }

    public final void d(al2 al2Var, yc2.q1 eid, HashMap reportMap) {
        kotlin.jvm.internal.o.g(eid, "eid");
        kotlin.jvm.internal.o.g(reportMap, "reportMap");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveFeedExptReportUtil", "report23059 map: " + reportMap, null);
        bv4.m mVarC = bv4.n0.c(qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.j5((qa) mVarC, eid, reportMap, al2Var != null ? al2Var.getString(1) : null, al2Var != null ? Integer.valueOf(al2Var.getInteger(5)).toString() : null, null, null, false, 112, null);
    }

    public final void e(cu2 product, int i16) throws JSONException {
        kotlin.jvm.internal.o.g(product, "product");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("reason_type", 1);
        jSONObject.put("click_type", i16);
        jSONObject.put("buy_btn_word", product.getString(15));
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.Zb((yc2.p0) mVarC, yc2.u3.f434608f, null, String.valueOf(product.getLong(0)), null, null, null, 0, 0L, jSONObject, null, null, null, false, null, 16120, null);
    }

    public final void f(cu2 product) throws JSONException {
        kotlin.jvm.internal.o.g(product, "product");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("reason_type", 1);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.Zb((yc2.p0) mVarC, yc2.u3.f434607e, null, String.valueOf(product.getLong(0)), null, null, null, 0, 0L, jSONObject, null, null, null, false, null, 16120, null);
    }
}
