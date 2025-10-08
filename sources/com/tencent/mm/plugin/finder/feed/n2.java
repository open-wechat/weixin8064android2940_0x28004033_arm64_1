package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import java.util.ArrayList;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public final class n2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q2 f102690d;

    public n2(q2 q2Var) {
        this.f102690d = q2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/FinderCampaignFeedUIContract$TopicFeedViewCallback$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTopicFeedUIContract.TopicFeedViewCallback", "progressBar FinderActivityContentUIC visible", null);
        q2 q2Var = this.f102690d;
        FrameLayout frameLayout = q2Var.f102935w;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        ProgressBar progressBar = q2Var.f102936x;
        if (progressBar != null) {
            progressBar.setVisibility(0);
        }
        Pattern pattern = ah0.v.f3296a;
        ah0.v.I(e65.u.d(), new y1(q2Var));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/FinderCampaignFeedUIContract$TopicFeedViewCallback$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
