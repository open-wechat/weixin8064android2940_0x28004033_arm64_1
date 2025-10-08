package com.tencent.mm.plugin.finder.search;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import wq4.ox0;
import wq4.wl2;

/* loaded from: classes2.dex */
public final class l3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s3 f118324d;

    public l3(s3 s3Var) {
        this.f118324d = s3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/search/FinderMixSearchViewCallback$MixSearchProfileAdapter$bindData$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderMixSearchPresenter finderMixSearchPresenter = (FinderMixSearchPresenter) this.f118324d.f118407e;
        finderMixSearchPresenter.getClass();
        Intent intent = new Intent();
        ox0 ox0Var = new ox0();
        ox0Var.set(6, finderMixSearchPresenter.f118127e);
        ox0Var.set(0, finderMixSearchPresenter.f118129g);
        ox0Var.set(1, Integer.valueOf(finderMixSearchPresenter.f118130h));
        ox0Var.set(2, 1);
        ox0Var.set(4, finderMixSearchPresenter.f118131i);
        ArrayList arrayList2 = finderMixSearchPresenter.f118132m;
        ArrayList arrayList3 = new ArrayList(ph5.d0.q(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(Boolean.valueOf(ox0Var.getList(7).add((wl2) it.next())));
        }
        int i16 = finderMixSearchPresenter.f118137r;
        try {
            if (i16 == 13) {
                intent.putExtra("request_type", 17);
            } else {
                intent.putExtra("request_type", 1);
            }
            intent.putExtra("is_force_night_mode", i16 == 13);
        } catch (Exception unused) {
        }
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).hb(finderMixSearchPresenter.f118128f, ox0Var, intent);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/search/FinderMixSearchViewCallback$MixSearchProfileAdapter$bindData$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
