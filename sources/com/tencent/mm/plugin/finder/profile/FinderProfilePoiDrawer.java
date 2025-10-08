package com.tencent.mm.plugin.finder.profile;

import android.content.Context;
import android.text.Editable;
import android.util.AttributeSet;
import android.widget.EditText;
import com.tencent.mm.R;
import com.tencent.mm.ui.qg;
import com.tencent.mm.ui.search.FTSEditTextView;
import com.tencent.mm.ui.search.FTSSearchView;
import com.tencent.mm.view.drawer.RecyclerViewDrawer;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\u0004\b\u0013\u0010\u0014B#\b\u0016\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0013\u0010\u0016J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003R$\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r\u00a8\u0006\u0017"}, d2 = {"Lcom/tencent/mm/plugin/finder/profile/FinderProfilePoiDrawer;", "Lcom/tencent/mm/view/drawer/RecyclerViewDrawer;", "Lw65/d;", "", "size", "Loh5/f0;", "setTopPadding", "Lcom/tencent/mm/plugin/finder/profile/b0;", "y", "Lcom/tencent/mm/plugin/finder/profile/b0;", "getPoiListView", "()Lcom/tencent/mm/plugin/finder/profile/b0;", "setPoiListView", "(Lcom/tencent/mm/plugin/finder/profile/b0;)V", "poiListView", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderProfilePoiDrawer extends RecyclerViewDrawer {

    /* renamed from: z */
    public static final /* synthetic */ int f116368z = 0;

    /* renamed from: y, reason: from kotlin metadata */
    public b0 poiListView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderProfilePoiDrawer(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // com.tencent.mm.view.drawer.RecyclerViewDrawer, w65.d
    public void c(boolean z16, boolean z17, int i16) {
        b0 b0Var;
        FTSSearchView fTSSearchView;
        FTSEditTextView ftsEditText;
        EditText editText;
        Editable text;
        super.c(z16, z17, i16);
        if (z16 || (b0Var = this.poiListView) == null || (fTSSearchView = b0Var.f116400p) == null || (ftsEditText = fTSSearchView.getFtsEditText()) == null || (editText = ftsEditText.getEditText()) == null || (text = editText.getText()) == null) {
            return;
        }
        text.clear();
    }

    public final b0 getPoiListView() {
        return this.poiListView;
    }

    public final void setPoiListView(b0 b0Var) {
        this.poiListView = b0Var;
    }

    public final void setTopPadding(int i16) {
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        int dimensionPixelSize = (i16 >= 20 ? context.getResources().getDimensionPixelSize(R.dimen.by) : context.getResources().getDimensionPixelSize(R.dimen.dn)) + (context.getResources().getDimensionPixelSize(R.dimen.bo) * i16);
        int i17 = qg.a(context).f196355b;
        int i18 = (int) (i17 * 0.75f);
        if (dimensionPixelSize >= i18) {
            dimensionPixelSize = i18;
        }
        setTopOffset(i17 - dimensionPixelSize);
        setPadding(0, getTopOffset(), 0, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderProfilePoiDrawer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderProfilePoiDrawer(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
    }
}
