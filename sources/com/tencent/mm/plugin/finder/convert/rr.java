package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class rr implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c75.s0 f98782d;

    /* renamed from: e */
    public final /* synthetic */ sr f98783e;

    /* renamed from: f */
    public final /* synthetic */ RecyclerView f98784f;

    public rr(c75.s0 s0Var, sr srVar, RecyclerView recyclerView) {
        this.f98782d = s0Var;
        this.f98783e = srVar;
        this.f98784f = recyclerView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        List dataListJustForAdapter;
        AbstractList dataListJustForAdapter2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderProfileGridConvert$onCreateViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BaseFinderFeed baseFinderFeed = (BaseFinderFeed) this.f98782d.f20435i;
        Context context = this.f98784f.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        sr srVar = this.f98783e;
        BaseFinderFeedLoader baseFinderFeedLoader = srVar.f98851q;
        int iIndexOf = (baseFinderFeedLoader == null || (dataListJustForAdapter2 = baseFinderFeedLoader.getDataListJustForAdapter()) == null) ? 0 : dataListJustForAdapter2.indexOf(baseFinderFeed);
        kotlin.jvm.internal.o.d(baseFinderFeed);
        srVar.getClass();
        Intent intent = new Intent();
        BaseFinderFeedLoader baseFinderFeedLoader2 = srVar.f98851q;
        if (baseFinderFeedLoader2 != null) {
            BaseFeedLoader.saveCache$default(baseFinderFeedLoader2, intent, iIndexOf, null, 4, null);
        }
        if (baseFinderFeedLoader2 != null && (dataListJustForAdapter = baseFinderFeedLoader2.getDataListJustForAdapter()) != null) {
            j42.z.b(intent, iIndexOf, dataListJustForAdapter, baseFinderFeedLoader2.getLastBuffer(), null);
        }
        intent.putExtra("KEY_FROM_SCENE", 1);
        intent.putExtra("KEY_USERNAME", srVar.f98852r);
        boolean z16 = srVar.f98853s;
        intent.putExtra("KEY_FINDER_SELF_FLAG", z16);
        if (z16) {
            intent.putExtra("force_show_ad_tip", true);
            com.tencent.mm.plugin.finder.feed.model.internal.l0 l0Var = com.tencent.mm.plugin.finder.feed.model.internal.m0.f102154e;
            intent.putExtra("key_from_page", 108);
        } else {
            com.tencent.mm.plugin.finder.feed.model.internal.l0 l0Var2 = com.tencent.mm.plugin.finder.feed.model.internal.m0.f102154e;
            intent.putExtra("key_from_page", 100);
        }
        intent.putExtra("KEY_TITLE", context.getResources().getString(R.string.cm_));
        jz.f126821y1.c(context, intent);
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).sa(context, intent);
        ((fk2.f3) bv4.n0.c(fk2.f3.class)).Ia(baseFinderFeed.getItemId(), 1);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderProfileGridConvert$onCreateViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
