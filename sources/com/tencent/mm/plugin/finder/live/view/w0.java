package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import wq4.al2;
import wq4.i52;

/* loaded from: classes9.dex */
public final class w0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveAfterPluginRecommendLiveView f110341d;

    /* renamed from: e */
    public final /* synthetic */ i52 f110342e;

    public w0(FinderLiveAfterPluginRecommendLiveView finderLiveAfterPluginRecommendLiveView, i52 i52Var) {
        this.f110341d = finderLiveAfterPluginRecommendLiveView;
        this.f110342e = i52Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        String string2;
        String string3;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLiveAfterPluginRecommendLiveView$renderMoreBtn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = FinderLiveAfterPluginRecommendLiveView.f109381w;
        FinderLiveAfterPluginRecommendLiveView finderLiveAfterPluginRecommendLiveView = this.f110341d;
        finderLiveAfterPluginRecommendLiveView.getClass();
        ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
        yc2.h4 h4Var = yc2.h0.f433913i;
        yc2.x3 x3Var = yc2.x3.f434694o;
        h4Var.getClass();
        h4Var.I = x3Var;
        al2 al2Var = finderLiveAfterPluginRecommendLiveView.reportObj;
        if (al2Var == null || (string = al2Var.getString(1)) == null) {
            string = "";
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveAfterPluginRecommendLiveView", "#gotoMoreLiveImpl contextId:".concat(string), null);
        HashMap map = new HashMap();
        i52 i52Var = this.f110342e;
        if (i52Var == null || (string2 = Integer.valueOf(i52Var.getInteger(0)).toString()) == null) {
            string2 = "";
        }
        map.put("tab_id", string2);
        dc5.g gVar = (dc5.g) bv4.n0.c(dc5.g.class);
        Context context = finderLiveAfterPluginRecommendLiveView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        Intent intent = new Intent();
        if (i52Var != null) {
            intent.putExtra("nearby_live_target_square_page_params_key", i52Var.toByteArray());
        }
        intent.putExtra("key_context_id", string);
        dc5.j[] jVarArr = dc5.j.f210113d;
        intent.putExtra("nearby_live_enter_source_params_key", 6);
        ((vf2.k) gVar).fa(context, intent);
        al2 al2Var2 = finderLiveAfterPluginRecommendLiveView.reportObj;
        String str = (al2Var2 == null || (string3 = al2Var2.getString(1)) == null) ? "" : string3;
        ((yc2.p0) bv4.n0.c(yc2.p0.class)).getClass();
        HashMap map2 = new HashMap();
        map2.put("page_id", "1002");
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa.j5((pp2.qa) mVarC, yc2.q1.G1, map2, str, null, null, null, false, 120, null);
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "#reportLiveEndRecommendLiveMoreClicked report23059, page_id = " + ((String) map2.get("page_id")) + '}', null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLiveAfterPluginRecommendLiveView$renderMoreBtn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
