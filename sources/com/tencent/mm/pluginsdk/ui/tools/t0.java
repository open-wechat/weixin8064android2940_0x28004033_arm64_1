package com.tencent.mm.pluginsdk.ui.tools;

import android.view.View;
import android.view.ViewGroup;
import android.widget.Adapter;
import android.widget.BaseAdapter;

/* loaded from: classes7.dex */
public final class t0 implements l3 {

    /* renamed from: d, reason: collision with root package name */
    public final Adapter f181429d;

    public t0(Adapter mAdapter) {
        kotlin.jvm.internal.o.g(mAdapter, "mAdapter");
        this.f181429d = mAdapter;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.l3
    public int getCount() {
        return this.f181429d.getCount();
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.l3
    public Object getItem(int i16) {
        return this.f181429d.getItem(i16);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.l3
    public View getView(int i16, View view, ViewGroup viewGroup) {
        return this.f181429d.getView(i16, view, viewGroup);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.l3
    public void h(Object obj) {
        Adapter adapter = this.f181429d;
        if (adapter instanceof BaseAdapter) {
            ((BaseAdapter) adapter).notifyDataSetChanged();
        }
    }
}
