package com.tencent.mm.plugin.finder.search;

import android.view.View;
import com.tencent.mm.plugin.finder.ui.w5;
import java.util.ArrayList;
import wq4.gx0;

/* loaded from: classes.dex */
public final class h0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFansSearchUI f118269d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gx0 f118270e;

    public h0(FinderFansSearchUI finderFansSearchUI, gx0 gx0Var) {
        this.f118269d = finderFansSearchUI;
        this.f118270e = gx0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/search/FinderFansSearchUI$FansSearchAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - q52.i.f333220a >= 500) {
            z16 = false;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderFastClickHandler", "[isFastClick] true, currentClickTime:" + jCurrentTimeMillis + ", lastClickTime:" + q52.i.f333220a, null);
            z16 = true;
        }
        q52.i.f333220a = jCurrentTimeMillis;
        if (!z16) {
            FinderFansSearchUI finderFansSearchUI = this.f118269d;
            finderFansSearchUI.D = w5.a(this.f118270e, finderFansSearchUI, new g0(finderFansSearchUI));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/search/FinderFansSearchUI$FansSearchAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
