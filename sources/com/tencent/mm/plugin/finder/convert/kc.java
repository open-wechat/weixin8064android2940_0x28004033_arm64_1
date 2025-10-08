package com.tencent.mm.plugin.finder.convert;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.yx;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.view.FinderLikeDrawer;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class kc implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98182d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ od f98183e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f98184f;

    public kc(c75.s0 s0Var, od odVar, BaseFinderFeed baseFinderFeed) {
        this.f98182d = s0Var;
        this.f98183e = odVar;
        this.f98184f = baseFinderFeed;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$refreshRealNameRecommendLayout$2$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c75.s0 s0Var = this.f98182d;
        Context context = s0Var.f20431e;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        FinderLikeDrawer finderLikeDrawer = activity != null ? (FinderLikeDrawer) activity.findViewById(R.id.edz) : null;
        Context context2 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        com.tencent.mm.plugin.finder.viewmodel.component.f4 f4Var = (com.tencent.mm.plugin.finder.viewmodel.component.f4) zVar.a((AppCompatActivity) context2).a(com.tencent.mm.plugin.finder.viewmodel.component.f4.class);
        od odVar = this.f98183e;
        com.tencent.mm.plugin.finder.feed.j8 j8Var = odVar.f98484f;
        yx yxVar = j8Var instanceof yx ? (yx) j8Var : null;
        FinderHomeTabFragment finderHomeTabFragment = yxVar != null ? yxVar.f105315h : null;
        BaseFinderFeed baseFinderFeed = this.f98184f;
        f4Var.E3(finderHomeTabFragment, baseFinderFeed, s0Var, finderLikeDrawer);
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        com.tencent.mm.plugin.finder.viewmodel.component.f4 f4Var2 = (com.tencent.mm.plugin.finder.viewmodel.component.f4) zVar.a((AppCompatActivity) context2).a(com.tencent.mm.plugin.finder.viewmodel.component.f4.class);
        c75.s0 s0Var2 = this.f98182d;
        f4Var2.f126305y = new jc(odVar, s0Var2);
        if (finderLikeDrawer != null) {
            FinderLikeDrawer.w(finderLikeDrawer, s0Var2, baseFinderFeed.getFeedObject(), baseFinderFeed.getLikeBuffer(), odVar.L(s0Var), null, null, 48, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$refreshRealNameRecommendLayout$2$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
