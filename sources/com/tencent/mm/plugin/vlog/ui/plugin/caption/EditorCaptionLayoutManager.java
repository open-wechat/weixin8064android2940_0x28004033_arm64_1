package com.tencent.mm.plugin.vlog.ui.plugin.caption;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ub4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/plugin/vlog/ui/plugin/caption/EditorCaptionLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "ub4/c", "plugin-vlog_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class EditorCaptionLayoutManager extends LinearLayoutManager {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditorCaptionLayoutManager(Context context, int i16) {
        super(context, i16, false);
        o.g(context, "context");
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, e3 e3Var, int i16) {
        o.g(recyclerView, "recyclerView");
        Context context = recyclerView.getContext();
        o.f(context, "getContext(...)");
        c cVar = new c(this, context);
        cVar.f7684a = i16;
        startSmoothScroll(cVar);
    }
}
