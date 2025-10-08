package com.tencent.mm.plugin.card.ui.v3;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.view.HeadFooterLayout;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B#\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/card/ui/v3/CardRefreshLoadMoreLayout;", "Lcom/tencent/mm/view/RefreshLoadMoreLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-card_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class CardRefreshLoadMoreLayout extends RefreshLoadMoreLayout {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardRefreshLoadMoreLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        kotlin.jvm.internal.o.g(attrs, "attrs");
    }

    @Override // com.tencent.mm.view.RefreshLoadMoreLayout, com.tencent.mm.view.HeadFooterLayout
    public void i(RecyclerView recyclerView, HeadFooterLayout parent, int i16, int i17, boolean z16, boolean z17, int[] consumed, int i18, boolean z18) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(consumed, "consumed");
        if (i18 == 1 && f(recyclerView) && this.isRefreshing) {
            recyclerView.e1();
        }
        super.i(recyclerView, parent, i16, i17, z16, z17, consumed, i18, z18);
    }

    @Override // com.tencent.mm.view.RefreshLoadMoreLayout, com.tencent.mm.view.HeadFooterLayout
    public void k(RecyclerView recyclerView, HeadFooterLayout parent, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(parent, "parent");
        super.k(recyclerView, parent, i16);
        if (i16 == 0) {
            if (RefreshLoadMoreLayout.F(this, false, null, 3, null) && this.isRefreshing && this.isHasTopMore) {
                recyclerView.e1();
                RefreshLoadMoreLayout.w(this, 0, false, null, 7, null);
                return;
            }
            return;
        }
        if (i16 == 1 && f(recyclerView) && this.isRefreshing && this.isHasTopMore) {
            recyclerView.e1();
            RefreshLoadMoreLayout.w(this, 0, false, null, 7, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardRefreshLoadMoreLayout(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        kotlin.jvm.internal.o.g(attrs, "attrs");
    }
}
