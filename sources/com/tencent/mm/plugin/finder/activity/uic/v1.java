package com.tencent.mm.plugin.finder.activity.uic;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class v1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ w1 f96471d;

    public v1(w1 w1Var) {
        this.f96471d = w1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/uic/FinderTopicContentUIC$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j(d05.o.TAG, "progressBar FinderActivityContentUIC visible", null);
        w1 w1Var = this.f96471d;
        FrameLayout frameLayout = w1Var.f96479t;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        ProgressBar progressBar = w1Var.f96480u;
        if (progressBar != null) {
            progressBar.setVisibility(0);
        }
        w1Var.P3().J();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/uic/FinderTopicContentUIC$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
