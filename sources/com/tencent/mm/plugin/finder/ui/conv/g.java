package com.tencent.mm.plugin.finder.ui.conv;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import c75.s0;
import c75.x;
import com.tencent.mm.plugin.finder.feed.ui.OccupyFinderUI25;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import d05.z;
import fk2.f3;
import j61.b1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import ph5.d0;
import ph5.n0;
import wq4.al2;

/* loaded from: classes2.dex */
public final class g implements x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f121340d;

    public g(k kVar) {
        this.f121340d = kVar;
    }

    @Override // c75.x
    public void y1(c2 adapter, View view, int i16, h3 h3Var) {
        s0 holder = (s0) h3Var;
        o.g(adapter, "adapter");
        o.g(view, "view");
        o.g(holder, "holder");
        Object obj = holder.f20435i;
        BaseFinderFeed baseFinderFeed = obj instanceof BaseFinderFeed ? (BaseFinderFeed) obj : null;
        if (baseFinderFeed == null) {
            return;
        }
        k kVar = this.f121340d;
        Intent intent = new Intent(kVar.f121345a, (Class<?>) OccupyFinderUI25.class);
        ArrayList arrayList = kVar.f121347c.f121335d;
        ArrayList arrayList2 = new ArrayList(d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Long.valueOf(((c75.c) it.next()).getItemId()));
        }
        long[] jArrR0 = n0.R0(arrayList2);
        FinderConvSearchFeedFragment fragment = kVar.f121346b;
        o.g(fragment, "fragment");
        jz jzVar = (jz) z.f207384a.b(fragment).a(jz.class);
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        if (al2VarJ3 != null) {
            bv4.m mVarC = bv4.n0.c(f3.class);
            o.f(mVarC, "getService(...)");
            f3.vb((f3) mVarC, al2VarJ3, baseFinderFeed.getItemId(), kVar.b(), 0, null, 0L, null, 120, null);
        }
        intent.putExtra("KEY_FEED_ID_LIST", jArrR0);
        intent.putExtra("KEY_CENTER_FEED_ID", baseFinderFeed.getItemId());
        intent.putExtra("KEY_CENTER_FEED_POS", i16);
        intent.putExtra("KEY_COMMENT_SCENE", b1.CTRL_INDEX);
        intent.putExtra("KEY_HAS_MORE", false);
        z22.x.e(intent, view, 0L, false, false, null, 30, null);
        Activity activity = kVar.f121345a;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(intent);
        Collections.reverse(arrayList3);
        ie0.a.d(activity, arrayList3.toArray(), "com/tencent/mm/plugin/finder/ui/conv/FinderConvSearchFeedViewCallback$initCenter$3", "onItemClick", "(Landroidx/recyclerview/widget/RecyclerView$Adapter;Landroid/view/View;ILcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity.startActivity((Intent) arrayList3.get(0));
        ie0.a.f(activity, "com/tencent/mm/plugin/finder/ui/conv/FinderConvSearchFeedViewCallback$initCenter$3", "onItemClick", "(Landroidx/recyclerview/widget/RecyclerView$Adapter;Landroid/view/View;ILcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
