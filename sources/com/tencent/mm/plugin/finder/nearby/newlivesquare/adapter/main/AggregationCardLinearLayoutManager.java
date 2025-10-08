package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import tg2.b;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/AggregationCardLinearLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "plugin-finder-nearby_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class AggregationCardLinearLayoutManager extends LinearLayoutManager {

    /* renamed from: v, reason: collision with root package name */
    public final String f114642v;

    /* renamed from: w, reason: collision with root package name */
    public final Context f114643w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AggregationCardLinearLayoutManager(Context context, int i16, boolean z16) {
        super(context, i16, z16);
        o.g(context, "context");
        this.f114642v = "FinderLiveMsgLinearLayoutManager";
        this.f114643w = context;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(e3 e3Var) {
        super.onLayoutCompleted(e3Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, e3 e3Var, int i16) {
        Context context = this.f114643w;
        if (context == null) {
            o.o("context");
            throw null;
        }
        b bVar = new b(this, context);
        bVar.f7684a = i16;
        startSmoothScroll(bVar);
    }
}
