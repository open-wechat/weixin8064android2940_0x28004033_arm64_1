package com.tencent.mm.plugin.finder.live.widget.manager;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import je2.b;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/widget/manager/FinderLiveMsgLinearLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class FinderLiveMsgLinearLayoutManager extends LinearLayoutManager {

    /* renamed from: v, reason: collision with root package name */
    public final String f112495v;

    /* renamed from: w, reason: collision with root package name */
    public final Context f112496w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveMsgLinearLayoutManager(Context context) {
        super(context);
        o.g(context, "context");
        this.f112495v = "FinderLiveMsgLinearLayoutManager";
        this.f112496w = context;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(e3 e3Var) {
        super.onLayoutCompleted(e3Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, e3 e3Var, int i16) {
        Context context = this.f112496w;
        if (context == null) {
            o.o("context");
            throw null;
        }
        b bVar = new b(this, context);
        bVar.f7684a = i16;
        startSmoothScroll(bVar);
    }
}
