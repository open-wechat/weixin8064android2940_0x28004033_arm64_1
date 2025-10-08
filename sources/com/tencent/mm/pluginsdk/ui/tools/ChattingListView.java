package com.tencent.mm.pluginsdk.ui.tools;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Adapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u001b\rB\u001d\b\u0007\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u00a2\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016J\b\u0010\f\u001a\u00020\tH\u0016R$\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013\u00a8\u0006\u001c"}, d2 = {"Lcom/tencent/mm/pluginsdk/ui/tools/ChattingListView;", "Landroid/widget/ListView;", "Lcom/tencent/mm/pluginsdk/ui/tools/m3;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "layout", "Loh5/f0;", "setLayoutManager", "Landroidx/recyclerview/widget/v2;", "getRecycledViewPool", "", "visibility", "setVisibility", "getFirstCompletelyVisiblePosition", "Lcom/tencent/mm/pluginsdk/ui/tools/t0;", "d", "Lcom/tencent/mm/pluginsdk/ui/tools/t0;", "getMCompatAdapter", "()Lcom/tencent/mm/pluginsdk/ui/tools/t0;", "setMCompatAdapter", "(Lcom/tencent/mm/pluginsdk/ui/tools/t0;)V", "mCompatAdapter", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "com/tencent/mm/pluginsdk/ui/tools/s0", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public class ChattingListView extends ListView implements m3 {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public t0 mCompatAdapter;

    static {
        new s0(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChattingListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.m3
    public View D(int i16, int i17) {
        return getChildAt(i16 - i17);
    }

    @Override // android.widget.ListView, com.tencent.mm.pluginsdk.ui.tools.m3
    public void addFooterView(View view) {
        super.addFooterView(view);
    }

    @Override // android.widget.ListView, com.tencent.mm.pluginsdk.ui.tools.m3
    public void addHeaderView(View view) {
        super.addHeaderView(view);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.m3
    public ViewGroup d() {
        return this;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.m3
    public void f(androidx.recyclerview.widget.t2 listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.m3
    public int getFirstCompletelyVisiblePosition() {
        return getFirstVisiblePosition();
    }

    public final t0 getMCompatAdapter() {
        return this.mCompatAdapter;
    }

    public androidx.recyclerview.widget.v2 getRecycledViewPool() {
        return null;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.m3
    public void h(l3 l3Var) {
        super.setAdapter(l3Var instanceof ListAdapter ? (ListAdapter) l3Var : null);
    }

    @Override // android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        System.currentTimeMillis();
        super.onLayout(z16, i16, i17, i18, i19);
        System.currentTimeMillis();
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.m3
    public View p(int i16) {
        return findViewById(i16);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.m3
    public l3 q() {
        ListAdapter adapter = getAdapter();
        boolean z16 = adapter instanceof l3;
        if (z16 || !(adapter instanceof Adapter)) {
            if (z16) {
                return (l3) adapter;
            }
            return null;
        }
        t0 t0Var = this.mCompatAdapter;
        if (kotlin.jvm.internal.o.b(t0Var != null ? t0Var.f181429d : null, adapter)) {
            return this.mCompatAdapter;
        }
        t0 t0Var2 = new t0(adapter);
        this.mCompatAdapter = t0Var2;
        return t0Var2;
    }

    @Override // android.widget.ListView, com.tencent.mm.pluginsdk.ui.tools.m3
    public boolean removeFooterView(View view) {
        return super.removeFooterView(view);
    }

    @Override // android.widget.ListView, com.tencent.mm.pluginsdk.ui.tools.m3
    public boolean removeHeaderView(View view) {
        return super.removeHeaderView(view);
    }

    public void setLayoutManager(RecyclerView.LayoutManager layoutManager) {
    }

    public final void setMCompatAdapter(t0 t0Var) {
        this.mCompatAdapter = t0Var;
    }

    @Override // android.view.View, com.tencent.mm.pluginsdk.ui.tools.m3
    public void setVisibility(int i16) {
        super.setVisibility(i16);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.m3
    public int w(int i16, int i17) {
        return Math.max(i16, i17 - getFirstVisiblePosition());
    }

    @Override // android.widget.ListView
    public void addFooterView(View view, Object obj, boolean z16) {
        super.addFooterView(view, obj, z16);
    }

    @Override // android.widget.ListView
    public void addHeaderView(View view, Object obj, boolean z16) {
        super.addHeaderView(view, obj, z16);
    }
}
