package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.content.res.Resources;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.view.drawer.FinderDraggableLayout;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;
import wq4.bm2;

/* loaded from: classes2.dex */
public final class dn implements c75.x {

    /* renamed from: d */
    public final /* synthetic */ pn f126134d;

    public dn(pn pnVar) {
        this.f126134d = pnVar;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) throws JSONException, Resources.NotFoundException {
        String string;
        List dataListJustForAdapter;
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        int iX = i16 - ((c75.n0) adapter).X();
        if (iX >= 0) {
            pn pnVar = this.f126134d;
            if (iX < pnVar.F3().getSize()) {
                sf2.r1 r1Var = (sf2.r1) holder.f20435i;
                com.tencent.mm.plugin.finder.feed.cc ccVar = pnVar.f127431h;
                if (ccVar == null) {
                    kotlin.jvm.internal.o.o("presenter");
                    throw null;
                }
                BaseFeedLoader baseFeedLoader = ccVar.f101244s;
                sf2.j5 j5Var = (baseFeedLoader == null || (dataListJustForAdapter = baseFeedLoader.getDataListJustForAdapter()) == null) ? null : (sf2.j5) ph5.n0.X(dataListJustForAdapter);
                BaseFinderFeed baseFinderFeed = j5Var instanceof BaseFinderFeed ? (BaseFinderFeed) j5Var : null;
                if (baseFinderFeed != null && baseFinderFeed.getItemId() == r1Var.getItemId()) {
                    com.tencent.mm.sdk.platformtools.m2.j("FinderHorizontalVideoNewFormUIC", "onGridItemClick: click same item, position = " + iX + ", id = " + ah0.v.t(r1Var.getItemId()), null);
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.j("FinderHorizontalVideoNewFormUIC", "onGridItemClick: position = " + iX + ", id = " + ah0.v.t(r1Var.getItemId()), null);
                Activity context = pnVar.getContext();
                kotlin.jvm.internal.o.g(context, "context");
                d05.z zVar = d05.z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                FinderDraggableLayout.b(((FinderHorizontalVideoDrawerUIC) zVar.a((AppCompatActivity) context).a(FinderHorizontalVideoDrawerUIC.class)).D3(), false, null, false, null, 14, null);
                pnVar.C3(r1Var);
                pnVar.F3().f101566d = r1Var.getFeedObject().getId();
                pnVar.F3().d(r1Var.getFeedObject().getObjectNonceId());
                fk2.p5 p5Var = fk2.p5.f230556a;
                Activity context2 = pnVar.getContext();
                kotlin.jvm.internal.o.g(context2, "context");
                jz jzVar = context2 instanceof MMFragmentActivity ? (jz) zVar.a((AppCompatActivity) context2).a(jz.class) : null;
                al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("feedid", ah0.v.t(pnVar.f127427d));
                jSONObject.put("recommend_feedid", ah0.v.t(pnVar.f127427d));
                jSONObject.put("recommend_feed_location_id", iX);
                bm2 flow_card_recommand_reason = r1Var.getFeedObject().getFeedObject().getFlow_card_recommand_reason();
                if (flow_card_recommand_reason == null || (string = flow_card_recommand_reason.getString(0)) == null) {
                    string = "";
                }
                jSONObject.put("recommend_reason", string);
                jSONObject.put("expose_type", pnVar.f127428e);
                fk2.p5.e(p5Var, al2VarJ3, "more_recommend_feed", 1, jSONObject, false, 16, null);
                fk2.i0.f230361a.a(pnVar.getContext(), r1Var, 54);
            }
        }
    }
}
