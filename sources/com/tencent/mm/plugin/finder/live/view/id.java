package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;
import wq4.jp1;
import wq4.mx3;
import wq4.zg0;

/* loaded from: classes2.dex */
public final class id implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderItem f110032d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SimpleLivingCardView f110033e;

    public id(FinderItem finderItem, SimpleLivingCardView simpleLivingCardView) {
        this.f110032d = finderItem;
        this.f110033e = simpleLivingCardView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/SimpleLivingCardView$renderView$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
        FinderItem finderItem = this.f110032d;
        jp1 liveInfo = finderItem.getLiveInfo();
        long j16 = liveInfo != null ? liveInfo.getLong(0) : 0L;
        SimpleLivingCardView simpleLivingCardView = this.f110033e;
        al2 reportObj = simpleLivingCardView.getReportObj();
        String str = (reportObj == null || (string = reportObj.getString(1)) == null) ? "" : string;
        p0Var.getClass();
        HashMap map = new HashMap();
        map.put("page_id", "1002");
        map.put("liveid", String.valueOf(j16));
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa.j5((pp2.qa) mVarC, yc2.q1.F1, map, str, null, null, null, false, 120, null);
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "#reportLiveEndProfileBtnClicked report23059, page_id = " + ((String) map.get("page_id")) + ", liveid = " + ((String) map.get("liveid")), null);
        Context context = simpleLivingCardView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        sf2.s2 s2Var = ((wd2.u5) zVar.a((AppCompatActivity) context).a(wd2.u5.class)).f391123e;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("liveid", ah0.v.t(s2Var.f355588m.getLong(0)));
        jSONObject.put("exposeType", 2);
        String string2 = jSONObject.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        yc2.u1 u1Var = yc2.u1.f434591n;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LivingConvert", "abel end page log, 21053, action=7, extra=".concat(string2), null);
        yc2.h0 h0Var = (yc2.h0) bv4.n0.c(yc2.h0.class);
        long refObjectId = finderItem.getRefObjectId();
        jp1 liveInfo2 = finderItem.getLiveInfo();
        long j17 = liveInfo2 != null ? liveInfo2.getLong(0) : -1L;
        String userName = finderItem.getUserName();
        long integer = finderItem.getLiveInfo() != null ? r15.getInteger(1) : -1L;
        yc2.m1 m1Var = yc2.m1.f434097d;
        h0Var.cb(refObjectId, j17, userName, -1L, integer, u1Var, "temp_30", string2, 1, finderItem.getFeedObject());
        ((mz.m) ((nz.q) bv4.n0.c(nz.q.class))).getClass();
        ex1.a.f("temp_30");
        ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
        yc2.h4 h4Var = yc2.h0.f433913i;
        yc2.x3 x3Var = yc2.x3.f434694o;
        h4Var.getClass();
        h4Var.I = x3Var;
        nz.r rVar = (nz.r) bv4.n0.c(nz.r.class);
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        ((mz.m) rVar).da(fx1.b.c());
        Intent intent = new Intent();
        qb2.nc ncVar = qb2.nc.f334681a;
        xd2.n nVar = qb2.nc.D;
        if (nVar != null) {
            nVar.b(intent);
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(finderItem.getFeedObject());
        intent.putExtra("KEY_FEED_END_PAGE_EXPOSE_TYPE", 2);
        zg0 zg0Var = new zg0();
        zg0Var.set(0, "");
        zg0Var.set(1, "");
        zg0Var.set(2, Boolean.FALSE);
        zg0Var.set(3, -1);
        zg0Var.set(4, -1);
        zg0Var.set(5, 1);
        mx3 mx3Var = new mx3();
        mx3Var.set(5, finderItem.getFeedObject());
        zg0Var.set(6, mx3Var);
        zb5.e0 e0Var = (zb5.e0) bv4.n0.c(zb5.e0.class);
        Context context2 = simpleLivingCardView.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        ((v52.f1) e0Var).ma(context2, intent, arrayList2, 0, zg0Var, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/SimpleLivingCardView$renderView$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
