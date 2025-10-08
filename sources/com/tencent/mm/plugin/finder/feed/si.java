package com.tencent.mm.plugin.finder.feed;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.ui.MMActivity;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;
import wq4.bm2;

/* loaded from: classes2.dex */
public final class si implements c75.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ dj f103158d;

    public si(dj djVar) {
        this.f103158d = djVar;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) throws JSONException, Resources.NotFoundException {
        String string;
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        int iX = i16 - ((c75.n0) adapter).X();
        if (iX >= 0) {
            dj djVar = this.f103158d;
            if (iX < djVar.f100709b.e().getSize()) {
                zk zkVar = djVar.f100709b;
                zkVar.getClass();
                sf2.r1 r1Var = (sf2.r1) holder.f20435i;
                Object obj = zkVar.f().f20435i;
                BaseFinderFeed baseFinderFeed = obj instanceof BaseFinderFeed ? (BaseFinderFeed) obj : null;
                if (baseFinderFeed != null && baseFinderFeed.getItemId() == r1Var.getItemId()) {
                    com.tencent.mm.sdk.platformtools.m2.j("FinderLongVideoShareContract", "onGridItemClick: click same item, position = " + iX + ", id = " + ah0.v.t(r1Var.getItemId()), null);
                    return;
                }
                zkVar.f105447s.f102006a = null;
                com.tencent.mm.sdk.platformtools.m2.j("FinderLongVideoShareContract", "onGridItemClick: position = " + iX + ", id = " + ah0.v.t(r1Var.getItemId()), null);
                zk.b(zkVar, r1Var, null, iX, 2, null);
                MMActivity context = zkVar.f105435d;
                if (context.getIntent().getIntExtra("key_reuqest_scene", 0) == 40) {
                    long j16 = we2.u0.f391426a.j(r1Var.getFeedObject());
                    if (j16 > 0) {
                        Object obj2 = zkVar.f().f20435i;
                        sf2.r1 r1Var2 = obj2 instanceof sf2.r1 ? (sf2.r1) obj2 : null;
                        if (r1Var2 != null) {
                            r1Var2.f355561f = true;
                        }
                        FinderVideoLayout finderVideoLayout = (FinderVideoLayout) zkVar.f().n(R.id.e_k);
                        if (finderVideoLayout != null) {
                            FinderVideoLayout.Z(finderVideoLayout, j16, 3, 0.0f, false, null, 28, null);
                        }
                    }
                }
                zkVar.e().f101566d = r1Var.getFeedObject().getId();
                zkVar.e().d(r1Var.getFeedObject().getObjectNonceId());
                fk2.p5 p5Var = fk2.p5.f230556a;
                kotlin.jvm.internal.o.g(context, "context");
                com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
                al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("feedid", ah0.v.t(zkVar.e().f101566d));
                jSONObject.put("feed_location_id", iX);
                bm2 flow_card_recommand_reason = r1Var.getFeedObject().getFeedObject().getFlow_card_recommand_reason();
                if (flow_card_recommand_reason == null || (string = flow_card_recommand_reason.getString(0)) == null) {
                    string = "";
                }
                jSONObject.put("recommend_reason", string);
                fk2.p5.e(p5Var, al2VarJ3, "more_recommend_feed", 1, jSONObject, false, 16, null);
                fk2.i0.f230361a.a(context, r1Var, 54);
            }
        }
    }
}
