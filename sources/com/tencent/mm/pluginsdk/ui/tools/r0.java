package com.tencent.mm.pluginsdk.ui.tools;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes7.dex */
public final class r0 extends i3 implements l3 {

    /* renamed from: g */
    public final l3 f181404g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(SparseArray headerViews, SparseArray footerViews, androidx.recyclerview.widget.c2 innerAdapter, l3 chatInnerAdapter) {
        super(headerViews, footerViews, innerAdapter);
        kotlin.jvm.internal.o.g(headerViews, "headerViews");
        kotlin.jvm.internal.o.g(footerViews, "footerViews");
        kotlin.jvm.internal.o.g(innerAdapter, "innerAdapter");
        kotlin.jvm.internal.o.g(chatInnerAdapter, "chatInnerAdapter");
        this.f181404g = chatInnerAdapter;
        innerAdapter.registerAdapterDataObserver(new q0(this));
        setHasStableIds(innerAdapter.hasStableIds());
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.l3
    public Object getItem(int i16) {
        if ((i16 < w()) || x(i16)) {
            return null;
        }
        return this.f181404g.getItem(i16 - w());
    }

    @Override // androidx.recyclerview.widget.c2
    public long getItemId(int i16) {
        if ((i16 < w()) || x(i16)) {
            return -1L;
        }
        return this.f181250f.getItemId(i16 - w());
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.l3
    public View getView(int i16, View view, ViewGroup viewGroup) {
        if (i16 < w()) {
            return (View) this.f181248d.get(getItemViewType(i16));
        }
        if (x(i16)) {
            return (View) this.f181249e.get(getItemViewType(i16));
        }
        return this.f181404g.getView(i16 - w(), view, viewGroup);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.l3
    public void h(Object obj) {
        this.f181404g.h(obj);
    }
}
