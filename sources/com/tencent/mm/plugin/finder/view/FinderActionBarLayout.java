package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderActionBarLayout;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttrs", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderActionBarLayout extends LinearLayout {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderActionBarLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attrs, "attrs");
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        View viewFindViewById;
        View viewFindViewById2;
        View viewFindViewById3;
        super.onLayout(z16, i16, i17, i18, i19);
        View viewFindViewById4 = findViewById(R.id.nuq);
        if (viewFindViewById4 == null || (viewFindViewById = findViewById(R.id.hza)) == null || (viewFindViewById2 = findViewById(R.id.r0j)) == null || (viewFindViewById3 = findViewById(R.id.nfb)) == null) {
            return;
        }
        boolean z17 = (viewFindViewById.getVisibility() == 8 && viewFindViewById2.getVisibility() == 8 && viewFindViewById3.getVisibility() == 8) ? false : true;
        int left = viewFindViewById.getLeft();
        int left2 = viewFindViewById2.getLeft();
        if (left <= 0 || left2 <= 0 ? left2 > 0 : left > left2) {
            left = left2;
        }
        int left3 = viewFindViewById3.getLeft();
        if (left <= 0 || left3 <= 0 ? left3 > 0 : left > left3) {
            left = left3;
        }
        int measuredWidth = (getMeasuredWidth() - viewFindViewById4.getMeasuredWidth()) / 2;
        int measuredWidth2 = viewFindViewById4.getMeasuredWidth() + measuredWidth;
        if (z17 && measuredWidth2 > left) {
            int i26 = measuredWidth2 - left;
            measuredWidth -= i26;
            measuredWidth2 -= i26;
        }
        viewFindViewById4.layout(measuredWidth, viewFindViewById4.getTop(), measuredWidth2, viewFindViewById4.getBottom());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderActionBarLayout(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attrs, "attrs");
    }
}
