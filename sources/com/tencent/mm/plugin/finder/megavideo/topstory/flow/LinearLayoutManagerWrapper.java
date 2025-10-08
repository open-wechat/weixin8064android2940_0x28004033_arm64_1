package com.tencent.mm.plugin.finder.megavideo.topstory.flow;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.w2;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/finder/megavideo/topstory/flow/LinearLayoutManagerWrapper;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class LinearLayoutManagerWrapper extends LinearLayoutManager {

    /* renamed from: v, reason: collision with root package name */
    public final String f113958v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinearLayoutManagerWrapper(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f113958v = "Finder.LinearLayoutManagerWrapper";
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(w2 w2Var, e3 e3Var) {
        try {
            super.onLayoutChildren(w2Var, e3Var);
        } catch (IndexOutOfBoundsException e16) {
            ah0.z.a(np2.b.f313277b, "longVideoMergeAndNotify", false, null, null, false, false, null, 124, null);
            j42.c.a(e16, this.f113958v + "_longVideoMergeAndNotify");
        }
    }
}
