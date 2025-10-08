package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class k8 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveBizPrepareUI f104474d;

    public k8(FinderLiveBizPrepareUI finderLiveBizPrepareUI) {
        this.f104474d = finderLiveBizPrepareUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderLiveBizPrepareUI$initBtn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        yb0.x2 x2Var = (yb0.x2) bv4.n0.c(yb0.x2.class);
        if (x2Var != null) {
            ((xb0.h3) x2Var).aa();
        }
        Intent intent = new Intent();
        FinderLiveBizPrepareUI finderLiveBizPrepareUI = this.f104474d;
        intent.putExtra("finder_biz_live_article_url", finderLiveBizPrepareUI.f103546s);
        finderLiveBizPrepareUI.setResult(-1, intent);
        finderLiveBizPrepareUI.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveBizPrepareUI$initBtn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
