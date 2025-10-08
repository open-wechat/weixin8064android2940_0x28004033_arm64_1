package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class yb implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f99306d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f99307e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ od f99308f;

    public yb(c75.s0 s0Var, BaseFinderFeed baseFinderFeed, od odVar) {
        this.f99306d = s0Var;
        this.f99307e = baseFinderFeed;
        this.f99308f = odVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$refreshNickname$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c75.s0 s0Var = this.f99306d;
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
                qVar.b("nickname");
            }
        }
        BaseFinderFeed baseFinderFeed = this.f99307e;
        if (!j42.b0.f(baseFinderFeed.getFeedObject().getFeedObject(), s0Var, null)) {
            View viewN = s0Var.n(R.id.sxc);
            od.A(this.f99308f, this.f99306d, 0, viewN != null && viewN.getVisibility() == 0, 2, 2, null);
            ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$refreshNickname$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        ((yc2.h0) ((pp2.qa) bv4.n0.c(pp2.qa.class))).sb(baseFinderFeed, s0Var.getAdapterPosition(), String.valueOf(jzVar != null ? jzVar.f126830m : 0));
        if (context instanceof MMActivity) {
            ((fk2.f3) bv4.n0.c(fk2.f3.class)).ga(s0Var, baseFinderFeed.getItemId(), baseFinderFeed.getFeedObject());
            w7 w7Var = od.N;
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            w7Var.c((MMActivity) context, baseFinderFeed, true);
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
        jz jzVar2 = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        fk2.f3.Ma(f3Var, 1, "link_avatar_profile", strR, jzVar2 != null ? jzVar2.J3() : null, null, 16, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$refreshNickname$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
