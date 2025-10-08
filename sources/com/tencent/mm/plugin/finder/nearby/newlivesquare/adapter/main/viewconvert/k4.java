package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import dz0.pa;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class k4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f114845d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f114846e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f114847f;

    public k4(String str, Object obj, BaseFinderFeed baseFinderFeed) {
        this.f114845d = str;
        this.f114846e = obj;
        this.f114847f = baseFinderFeed;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/RelatedLivingConvert$bindLive$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.finder.assist.z3 z3Var = com.tencent.mm.plugin.finder.assist.z3.f97244a;
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strC = fx1.b.c();
        yc2.q1 q1Var = yc2.q1.f434282e;
        z3Var.b("94", strC, "square_card_friend_like_word", this.f114845d);
        pa paVar = (pa) bv4.n0.c(pa.class);
        ((dz0.d2) paVar).Qb(this.f114846e, this.f114847f.getFeedObject());
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/RelatedLivingConvert$bindLive$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
