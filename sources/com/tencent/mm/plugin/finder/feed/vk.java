package com.tencent.mm.plugin.finder.feed;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.ui.MMActivity;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;
import wq4.bm2;
import wq4.kg2;

/* loaded from: classes2.dex */
public final class vk extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zk f105048d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sf2.r1 f105049e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderItem f105050f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f105051g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vk(zk zkVar, sf2.r1 r1Var, FinderItem finderItem, c75.s0 s0Var) {
        super(0);
        this.f105048d = zkVar;
        this.f105049e = r1Var;
        this.f105050f = finderItem;
        this.f105051g = s0Var;
    }

    @Override // di5.a
    public Object invoke() throws JSONException, Resources.NotFoundException {
        String string;
        fk2.p5 p5Var = fk2.p5.f230556a;
        zk zkVar = this.f105048d;
        MMActivity context = zkVar.f105435d;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("first_feedid", ah0.v.t(zkVar.f105450v));
        jSONObject.put("feedid", ah0.v.t(((sf2.j5) this.f105051g.f20435i).getItemId()));
        sf2.r1 r1Var = this.f105049e;
        jSONObject.put("next_feedid", ah0.v.t(r1Var.getItemId()));
        bm2 flow_card_recommand_reason = r1Var.getFeedObject().getFeedObject().getFlow_card_recommand_reason();
        if (flow_card_recommand_reason == null || (string = flow_card_recommand_reason.getString(0)) == null) {
            string = "";
        }
        jSONObject.put("recommend_reason", string);
        fk2.p5.e(p5Var, al2VarJ3, "next_feed_play", 1, jSONObject, false, 16, null);
        zk.b(this.f105048d, this.f105049e, null, 0, 6, null);
        we2.u0 u0Var = we2.u0.f391426a;
        FinderItem finderItem = this.f105050f;
        long j16 = u0Var.j(finderItem);
        if (j16 <= 0) {
            kg2 playhistory_info = finderItem.getFeedObject().getPlayhistory_info();
            j16 = playhistory_info != null ? playhistory_info.getInteger(0) : 0;
        }
        long j17 = j16;
        FinderVideoLayout finderVideoLayout = (FinderVideoLayout) zkVar.f().n(R.id.e_k);
        if (finderVideoLayout != null) {
            FinderVideoLayout.Z(finderVideoLayout, j17, 3, 0.0f, false, null, 28, null);
        }
        fk2.i0.f230361a.a(zkVar.f105435d, r1Var, 54);
        return oh5.f0.f319900a;
    }
}
