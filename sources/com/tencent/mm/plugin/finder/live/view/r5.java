package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveRealNameVerifyJumpUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class r5 implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a */
    public final /* synthetic */ FinderLiveCommentPostRealNamePanel f110256a;

    /* renamed from: b */
    public final /* synthetic */ Context f110257b;

    public r5(FinderLiveCommentPostRealNamePanel finderLiveCommentPostRealNamePanel, Context context) {
        this.f110256a = finderLiveCommentPostRealNamePanel;
        this.f110257b = context;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() {
        FinderLiveCommentPostRealNamePanel finderLiveCommentPostRealNamePanel = this.f110256a;
        if (finderLiveCommentPostRealNamePanel.f109486g) {
            di5.q qVar = finderLiveCommentPostRealNamePanel.f109483d;
            Context context = this.f110257b;
            if (qVar != null) {
                qVar.invoke(context, null, 0);
            }
            finderLiveCommentPostRealNamePanel.f109487h.alive();
            Intent intent = new Intent();
            intent.setClass(context, FinderLiveRealNameVerifyJumpUI.class);
            intent.putExtra("enterRealnameVerifyUI", true);
            Context context2 = this.f110257b;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveCommentPostRealNamePanel$init$2", "onClick", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context2, "com/tencent/mm/plugin/finder/live/view/FinderLiveCommentPostRealNamePanel$init$2", "onClick", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            ((yc2.p0) bv4.n0.c(yc2.p0.class)).Re(yc2.s3.f434502f);
        }
    }
}
