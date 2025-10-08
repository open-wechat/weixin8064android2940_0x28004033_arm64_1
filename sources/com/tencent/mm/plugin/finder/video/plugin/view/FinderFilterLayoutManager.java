package com.tencent.mm.plugin.finder.video.plugin.view;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import en2.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/plugin/finder/video/plugin/view/FinderFilterLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "en2/a", "plugin-vlog-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderFilterLayoutManager extends LinearLayoutManager {

    /* renamed from: v, reason: collision with root package name */
    public final a f123016v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderFilterLayoutManager(Context context) {
        super(context, 0, false);
        o.g(context, "context");
        this.f123016v = new a(this, context);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, e3 e3Var, int i16) {
        o.g(recyclerView, "recyclerView");
        a aVar = this.f123016v;
        aVar.f7684a = i16;
        startSmoothScroll(aVar);
    }
}
