package com.tencent.mm.plugin.finder.profile.uic;

import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class l5 implements com.google.android.material.appbar.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g4 f117044a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FinderProfileFeedUIC f117045b;

    public l5(g4 g4Var, FinderProfileFeedUIC finderProfileFeedUIC) {
        this.f117044a = g4Var;
        this.f117045b = finderProfileFeedUIC;
    }

    @Override // com.google.android.material.appbar.e
    public final void a(AppBarLayout appBarLayout, int i16) throws JSONException {
        if (Math.min(1.0f, (Math.abs(i16) * 1.0f) / appBarLayout.getTotalScrollRange()) < 1.0d) {
            WxRecyclerView recyclerView = this.f117045b.getRecyclerView();
            kotlin.jvm.internal.o.f(recyclerView, "access$getRecyclerView(...)");
            this.f117044a.G3(recyclerView, false, 11);
        }
    }
}
