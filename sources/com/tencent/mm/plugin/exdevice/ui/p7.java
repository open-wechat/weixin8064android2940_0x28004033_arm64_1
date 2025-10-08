package com.tencent.mm.plugin.exdevice.ui;

import android.graphics.Rect;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes7.dex */
public final class p7 extends androidx.recyclerview.widget.m2 {

    /* renamed from: d */
    public final /* synthetic */ SportHistoryUI f94077d;

    public p7(SportHistoryUI sportHistoryUI) {
        this.f94077d = sportHistoryUI;
    }

    @Override // androidx.recyclerview.widget.m2
    public void d(Rect outRect, int i16, RecyclerView parent) {
        androidx.recyclerview.widget.c2 adapter;
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(parent, "parent");
        SportHistoryUI sportHistoryUI = this.f94077d;
        WxRecyclerView wxRecyclerView = sportHistoryUI.f93843e;
        if (i16 == ((wxRecyclerView == null || (adapter = wxRecyclerView.getAdapter()) == null) ? 1 : adapter.getItemCount()) - 1) {
            outRect.bottom = is4.a.b(sportHistoryUI, 16);
        }
    }
}
