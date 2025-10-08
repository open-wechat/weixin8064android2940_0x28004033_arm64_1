package com.tencent.mm.plugin.finder.feed;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.finder.feed.ui.FinderFeedRelTimelineUI;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class lu implements c75.x {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f101462d;

    /* renamed from: e */
    public final /* synthetic */ ou f101463e;

    public lu(ArrayList arrayList, ou ouVar) {
        this.f101462d = arrayList;
        this.f101463e = ouVar;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) throws JSONException {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        int iX = ((WxRecyclerAdapter) adapter).X();
        if (i16 < iX) {
            return;
        }
        Object obj = this.f101462d.get(i16 - iX);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        sf2.j5 j5Var = (sf2.j5) obj;
        if (j5Var instanceof BaseFinderFeed) {
            Intent intent = new Intent();
            intent.putExtra("FEED_ID", ((BaseFinderFeed) j5Var).getFeedObject().getId());
            com.tencent.mm.plugin.finder.viewmodel.component.fz fzVar = com.tencent.mm.plugin.finder.viewmodel.component.jz.f126821y1;
            ou ouVar = this.f101463e;
            com.tencent.mm.plugin.finder.viewmodel.component.fz.e(fzVar, ouVar.f102811d, intent, 0L, null, 0, 0, false, 0, 252, null);
            ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).getClass();
            MMActivity context = ouVar.f102811d;
            kotlin.jvm.internal.o.g(context, "context");
            intent.setClass(context, FinderFeedRelTimelineUI.class);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderFeedRelUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderFeedRelUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }
}
