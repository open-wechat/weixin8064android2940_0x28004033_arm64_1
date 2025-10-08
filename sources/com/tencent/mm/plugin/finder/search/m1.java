package com.tencent.mm.plugin.finder.search;

import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class m1 implements tw4.r4 {

    /* renamed from: a */
    public final /* synthetic */ FinderFeedSearchUI f118336a;

    /* renamed from: b */
    public final /* synthetic */ BaseFinderFeed f118337b;

    public m1(FinderFeedSearchUI finderFeedSearchUI, BaseFinderFeed baseFinderFeed) {
        this.f118336a = finderFeedSearchUI;
        this.f118337b = baseFinderFeed;
    }

    @Override // tw4.r4
    public final void a(View view, int i16, MenuItem menuItem) {
        com.tencent.mm.plugin.finder.assist.v4 v4Var = com.tencent.mm.plugin.finder.assist.v4.f97129a;
        AppCompatActivity context = this.f118336a.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        kotlin.jvm.internal.o.d(view);
        kotlin.jvm.internal.o.d(menuItem);
        v4Var.U(context, view, i16, menuItem, this.f118337b);
    }
}
