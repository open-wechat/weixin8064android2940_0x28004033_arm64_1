package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;

/* loaded from: classes2.dex */
public final class ba implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97434d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f97435e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ od f97436f;

    public ba(c75.s0 s0Var, BaseFinderFeed baseFinderFeed, od odVar) {
        this.f97434d = s0Var;
        this.f97435e = baseFinderFeed;
        this.f97436f = odVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        String str;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$onBindViewHolder$onAvatarClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c75.s0 s0Var = this.f97434d;
        int adapterPosition = s0Var.getAdapterPosition();
        Context context = s0Var.f20431e;
        if (adapterPosition == 0) {
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            wl2.q qVar = ((wl2.w) zVar.a((AppCompatActivity) context).a(wl2.w.class)).f393450f;
            if (qVar != null) {
                qVar.a();
                qVar.b("headimage");
            }
        }
        BaseFinderFeed baseFinderFeed = this.f97435e;
        if (!j42.b0.f(baseFinderFeed.getFeedObject().getFeedObject(), s0Var, null)) {
            od.A(this.f97436f, this.f97434d, 5, false, 0, 8, null);
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar2 = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            com.tencent.mm.plugin.finder.viewmodel.component.b1 b1Var = (com.tencent.mm.plugin.finder.viewmodel.component.b1) zVar2.a((AppCompatActivity) context).e(com.tencent.mm.plugin.finder.viewmodel.component.b1.class);
            if (b1Var != null) {
                b1Var.O3(s0Var);
            }
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) zVar2.a((AppCompatActivity) context).a(jz.class) : null;
            al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
            if (al2VarJ3 != null) {
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).gc("feed_avatar", "view_clk", ph5.c1.j(new oh5.l("feed_id", ah0.v.t(baseFinderFeed.getItemId())), new oh5.l("finder_context_id", al2VarJ3.getString(1)), new oh5.l("finder_tab_context_id", al2VarJ3.getString(2)), new oh5.l("comment_scene", Integer.valueOf(al2VarJ3.getInteger(5))), new oh5.l("session_buffer", wk5.i0.r(((fk2.f3) bv4.n0.c(fk2.f3.class)).Md(baseFinderFeed.getItemId(), al2VarJ3.getInteger(5)), ",", ";", false)), new oh5.l("finder_username", baseFinderFeed.getFeedObject().getUserName()), new oh5.l("extra_info", al2VarJ3.getString(11))), 1, false);
                str = "(Landroid/view/View;)V";
            } else {
                str = "(Landroid/view/View;)V";
            }
            ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$onBindViewHolder$onAvatarClickListener$1", "android/view/View$OnClickListener", "onClick", str);
            return;
        }
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar2 = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        ((yc2.h0) ((pp2.qa) bv4.n0.c(pp2.qa.class))).sb(baseFinderFeed, s0Var.getAdapterPosition(), String.valueOf(jzVar2 != null ? jzVar2.f126830m : 0));
        if (context instanceof MMActivity) {
            ((fk2.f3) bv4.n0.c(fk2.f3.class)).ga(s0Var, baseFinderFeed.getItemId(), baseFinderFeed.getFeedObject());
            w7 w7Var = od.N;
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            w7Var.c((MMActivity) context, baseFinderFeed, false);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("finderusername", baseFinderFeed.getFeedObject().getUserName());
        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        fk2.f3 f3Var = (fk2.f3) mVarC;
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String strR = wk5.i0.r(string, ",", ";", false);
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar3 = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        fk2.f3.Ma(f3Var, 1, "link_avatar_profile", strR, jzVar3 != null ? jzVar3.J3() : null, null, 16, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$onBindViewHolder$onAvatarClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
