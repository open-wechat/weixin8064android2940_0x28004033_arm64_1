package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ListView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.VerticalScrollBar;
import com.tencent.mm.ui.base.sortview.BaseSortView;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0010B\u0019\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u00a2\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\t\u001a\u00020\bH\u0016\u00a8\u0006\u0011"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderContactSortView;", "Lcom/tencent/mm/ui/base/sortview/BaseSortView;", "Lcom/tencent/mm/ui/base/VerticalScrollBar;", "getScrollBar", "Landroid/widget/ListView;", "getListView", "Landroid/view/View;", "getNoResultView", "Lvw4/l;", "getItemViewCreator", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "com/tencent/mm/plugin/finder/view/k7", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class FinderContactSortView extends BaseSortView {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderContactSortView(Context context, AttributeSet attrs) {
        super(context, attrs);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attrs, "attrs");
        setOnItemClickListener(new m7(this));
    }

    @Override // com.tencent.mm.ui.base.sortview.BaseSortView
    public View b() {
        View viewInflate = View.inflate(getContext(), R.layout.afo, this);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return viewInflate;
    }

    @Override // com.tencent.mm.ui.base.sortview.BaseSortView
    public boolean c(String str, vw4.n nVar) {
        if (str == null) {
            return false;
        }
        String str2 = nVar != null ? nVar.f387047a : null;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        return wk5.i0.w(str, str2, false);
    }

    @Override // com.tencent.mm.ui.base.sortview.BaseSortView
    public vw4.l getItemViewCreator() {
        return new l7(this);
    }

    @Override // com.tencent.mm.ui.base.sortview.BaseSortView
    public ListView getListView() {
        View viewFindViewById = findViewById(R.id.i3p);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return (ListView) viewFindViewById;
    }

    @Override // com.tencent.mm.ui.base.sortview.BaseSortView
    public View getNoResultView() {
        View viewFindViewById = findViewById(R.id.kch);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return viewFindViewById;
    }

    @Override // com.tencent.mm.ui.base.sortview.BaseSortView
    public VerticalScrollBar getScrollBar() {
        View viewFindViewById = findViewById(R.id.nds);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return (VerticalScrollBar) viewFindViewById;
    }
}
