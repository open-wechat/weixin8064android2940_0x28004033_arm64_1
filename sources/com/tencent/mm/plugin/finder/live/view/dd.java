package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class dd implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f109890d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f109891e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderItem f109892f;

    public dd(String str, Object obj, FinderItem finderItem) {
        this.f109890d = str;
        this.f109891e = obj;
        this.f109892f = finderItem;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/SimpleLivingCardView$bindLive$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.finder.assist.z3 z3Var = com.tencent.mm.plugin.finder.assist.z3.f97244a;
        yc2.m1 m1Var = yc2.m1.f434097d;
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strC = fx1.b.c();
        yc2.q1 q1Var = yc2.q1.f434282e;
        z3Var.b("temp_30", strC, "square_card_friend_like_word", this.f109890d);
        dz0.pa paVar = (dz0.pa) bv4.n0.c(dz0.pa.class);
        ((dz0.d2) paVar).Qb(this.f109891e, this.f109892f);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/SimpleLivingCardView$bindLive$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
