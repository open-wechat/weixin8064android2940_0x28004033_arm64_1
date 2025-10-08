package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001:\u0002\u0004\u0015B\u001d\b\u0016\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\u0004\b\u0010\u0010\u0011B#\b\u0016\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u00a2\u0006\u0004\b\u0010\u0010\u0014J\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002R$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n\u00a8\u0006\u0016"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderRefreshLayout;", "Lcom/tencent/mm/view/refreshLayout/WxRefreshLayout;", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "Lcom/tencent/mm/plugin/finder/view/oh;", "I", "Lcom/tencent/mm/plugin/finder/view/oh;", "getReportAction", "()Lcom/tencent/mm/plugin/finder/view/oh;", "setReportAction", "(Lcom/tencent/mm/plugin/finder/view/oh;)V", "reportAction", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "com/tencent/mm/plugin/finder/view/ph", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public class FinderRefreshLayout extends WxRefreshLayout {

    /* renamed from: I, reason: from kotlin metadata */
    public oh reportAction;

    public FinderRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public final RecyclerView getRecyclerView() {
        i75.b contentView = getContentView();
        return (RecyclerView) (contentView != null ? ((o75.b) contentView).f317254m : null);
    }

    public final oh getReportAction() {
        return this.reportAction;
    }

    public final void setReportAction(oh ohVar) {
        this.reportAction = ohVar;
    }

    @Override // com.tencent.mm.view.refreshLayout.WxRefreshLayout
    public void w() {
        oh ohVar = this.reportAction;
        if (ohVar != null) {
            fk2.e0 e0Var = (fk2.e0) ohVar;
            if (e0Var.f230292a) {
                fk2.g0.f230330a.e(e0Var.f230293b.hashCode());
                e0Var.f230292a = false;
            }
        }
    }

    @Override // com.tencent.mm.view.refreshLayout.WxRefreshLayout
    public void x(boolean z16) {
        oh ohVar = this.reportAction;
        if (ohVar != null) {
            fk2.e0 e0Var = (fk2.e0) ohVar;
            e0Var.f230292a = true;
            if (z16) {
                fk2.g0.f230330a.f(e0Var.f230293b.hashCode());
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderRefreshLayout(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        kotlin.jvm.internal.o.g(attrs, "attrs");
    }
}
