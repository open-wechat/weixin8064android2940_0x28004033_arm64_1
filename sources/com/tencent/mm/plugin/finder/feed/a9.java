package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public class a9 extends r0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a9(MMActivity context, z8 presenter, int i16, int i17, boolean z16) {
        super(context, presenter, i16, i17, z16);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(presenter, "presenter");
    }

    @Override // com.tencent.mm.plugin.finder.feed.r0
    public View g() {
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.r0
    public void s() {
        l().setEnableLoadMore(false);
        androidx.recyclerview.widget.c2 adapter = getRecyclerView().getAdapter();
        if (adapter != null) {
            adapter.getItemCount();
        }
    }
}
