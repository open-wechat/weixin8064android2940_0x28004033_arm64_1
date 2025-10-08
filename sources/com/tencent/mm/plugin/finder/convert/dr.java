package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.AbstractList;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class dr implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ er f97653d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97654e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f97655f;

    public dr(er erVar, c75.s0 s0Var, BaseFinderFeed baseFinderFeed) {
        this.f97653d = erVar;
        this.f97654e = s0Var;
        this.f97655f = baseFinderFeed;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        AbstractList dataListJustForAdapter;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderProfileAtGridConvert$onBindViewHolder$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Context context = this.f97654e.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        er erVar = this.f97653d;
        BaseFinderFeedLoader baseFinderFeedLoader = erVar.f97721q;
        BaseFinderFeed baseFinderFeed = this.f97655f;
        int iIndexOf = (baseFinderFeedLoader == null || (dataListJustForAdapter = baseFinderFeedLoader.getDataListJustForAdapter()) == null) ? 0 : dataListJustForAdapter.indexOf(baseFinderFeed);
        erVar.getClass();
        Intent intent = new Intent();
        BaseFinderFeedLoader baseFinderFeedLoader2 = erVar.f97721q;
        if (baseFinderFeedLoader2 != null) {
            BaseFeedLoader.saveCache$default(baseFinderFeedLoader2, intent, iIndexOf, null, 4, null);
        }
        intent.putExtra("KEY_FROM_SCENE", 1);
        intent.putExtra("KEY_USERNAME", erVar.f97722r);
        intent.putExtra("KEY_FINDER_SELF_FLAG", erVar.f97723s);
        intent.putExtra("KEY_TITLE", context.getResources().getString(R.string.cm_));
        intent.putExtra("force_show_ad_tip", true);
        com.tencent.mm.plugin.finder.feed.model.internal.l0 l0Var = com.tencent.mm.plugin.finder.feed.model.internal.m0.f102154e;
        intent.putExtra("key_from_page", 200);
        jz.f126821y1.c(context, intent);
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).sa(context, intent);
        ((fk2.f3) bv4.n0.c(fk2.f3.class)).Ia(baseFinderFeed.getItemId(), 1);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderProfileAtGridConvert$onBindViewHolder$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
