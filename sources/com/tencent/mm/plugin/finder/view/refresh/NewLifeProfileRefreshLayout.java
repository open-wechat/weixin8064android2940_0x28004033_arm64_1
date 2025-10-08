package com.tencent.mm.plugin.finder.view.refresh;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import i75.b;
import i75.g;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import m75.c;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B#\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/refresh/NewLifeProfileRefreshLayout;", "Lcom/tencent/mm/plugin/finder/view/FinderRefreshLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes14.dex */
public final class NewLifeProfileRefreshLayout extends FinderRefreshLayout {

    /* renamed from: J, reason: collision with root package name */
    public final ViewGroup.MarginLayoutParams f124919J;

    public NewLifeProfileRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f124919J = new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // com.tencent.mm.view.refreshLayout.WxRefreshLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        View view;
        super.onLayout(z16, i16, i17, i18, i19);
        g footerPlugin = getFooterPlugin();
        if (footerPlugin != null) {
            View view2 = footerPlugin.getView();
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : this.f124919J;
            c spinnerStyle = footerPlugin.getSpinnerStyle();
            int i26 = marginLayoutParams.leftMargin;
            int i27 = marginLayoutParams.topMargin;
            b contentPlugin = getContentPlugin();
            int measuredHeight = i27 + ((contentPlugin == null || (view = ((o75.b) contentPlugin).f317254m) == null) ? getMeasuredHeight() : view.getMeasuredHeight());
            b contentPlugin2 = getContentPlugin();
            if (contentPlugin2 != null && getCValues().f236637v && getCValues().f236638w && getCommonConfig().f236606h && footerPlugin.getSpinnerStyle() == c.f303054b && n(getCommonConfig().f236602d)) {
                View view3 = ((o75.b) contentPlugin2).f317254m;
                ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
                measuredHeight = getPaddingTop() + getPaddingTop() + (layoutParams2 instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin : 0) + view3.getMeasuredHeight();
            }
            if (spinnerStyle == c.f303057e) {
                measuredHeight = marginLayoutParams.topMargin;
            } else if (spinnerStyle == c.f303056d || spinnerStyle == c.f303055c) {
                measuredHeight -= getFooterConfig().f236639a;
            } else {
                spinnerStyle.getClass();
            }
            view2.layout(i26, measuredHeight, view2.getMeasuredWidth() + i26, view2.getMeasuredHeight() + measuredHeight);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewLifeProfileRefreshLayout(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        o.g(attrs, "attrs");
        this.f124919J = new ViewGroup.MarginLayoutParams(-1, -2);
    }
}
