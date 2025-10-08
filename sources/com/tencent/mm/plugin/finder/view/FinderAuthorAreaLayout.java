package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u00a2\u0006\u0004\b\u001b\u0010\u001cB!\b\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001d\u001a\u00020\u0002\u00a2\u0006\u0004\b\u001b\u0010\u001eR\u001b\u0010\u0007\u001a\u00020\u00028FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\"\u0010\u000b\u001a\u00020\b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0016\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015\u00a8\u0006\u001f"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderAuthorAreaLayout;", "Landroid/widget/FrameLayout;", "", "d", "Loh5/g;", "getFollowBtnMargin", "()I", "followBtnMargin", "", "e", "Z", "isShrinkText", "()Z", "setShrinkText", "(Z)V", "Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;", "f", "Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;", "getFeed", "()Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;", "setFeed", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "feed", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleInt", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderAuthorAreaLayout extends FrameLayout {

    /* renamed from: d, reason: from kotlin metadata */
    public final oh5.g followBtnMargin;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean isShrinkText;

    /* renamed from: f, reason: from kotlin metadata */
    public BaseFinderFeed feed;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderAuthorAreaLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attrs, "attrs");
        this.followBtnMargin = oh5.h.a(a2.f123780d);
    }

    public final BaseFinderFeed getFeed() {
        return this.feed;
    }

    public final int getFollowBtnMargin() {
        return ((Number) this.followBtnMargin.getValue()).intValue();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) throws Resources.NotFoundException {
        super.onLayout(z16, i16, i17, i18, i19);
        View viewFindViewById = findViewById(R.id.gac);
        if (viewFindViewById.getVisibility() != 0) {
            EllipsizedTextView ellipsizedTextView = (EllipsizedTextView) findViewById(R.id.a8p);
            if (ellipsizedTextView.a()) {
                if (!this.isShrinkText) {
                    this.isShrinkText = true;
                    ellipsizedTextView.setTextSize(0, getContext().getResources().getDimension(R.dimen.f9));
                    measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                    layout(i16, i17, i18, i19);
                    return;
                }
                View viewFindViewById2 = findViewById(R.id.che);
                int dimensionPixelOffset = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.cn);
                FadeOutLinearLayout fadeOutLinearLayout = viewFindViewById2 instanceof FadeOutLinearLayout ? (FadeOutLinearLayout) viewFindViewById2 : null;
                if (fadeOutLinearLayout != null) {
                    int i26 = FadeOutLinearLayout.f123073n;
                    fadeOutLinearLayout.b(dimensionPixelOffset, 0L, 0);
                    return;
                }
                return;
            }
            return;
        }
        View viewFindViewById3 = findViewById(R.id.dzo);
        EllipsizedTextView ellipsizedTextView2 = (EllipsizedTextView) findViewById(R.id.a8p);
        View viewFindViewById4 = findViewById(R.id.che);
        int right = viewFindViewById3.getRight() + getFollowBtnMargin() + viewFindViewById.getMeasuredWidth();
        if (right > getMeasuredWidth()) {
            if (!this.isShrinkText) {
                this.isShrinkText = true;
                ellipsizedTextView2.setTextSize(0, getContext().getResources().getDimension(R.dimen.f9));
                measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                layout(i16, i17, i18, i19);
                return;
            }
            int measuredWidth = right - getMeasuredWidth();
            int width = viewFindViewById.getWidth();
            com.tencent.mm.plugin.finder.viewmodel.component.ug ugVar = com.tencent.mm.plugin.finder.viewmodel.component.yg.f128392d;
            int iIntValue = width + ((Number) ((oh5.n) com.tencent.mm.plugin.finder.viewmodel.component.yg.f128393e).getValue()).intValue() + measuredWidth;
            FadeOutLinearLayout fadeOutLinearLayout2 = viewFindViewById4 instanceof FadeOutLinearLayout ? (FadeOutLinearLayout) viewFindViewById4 : null;
            if (fadeOutLinearLayout2 != null) {
                fadeOutLinearLayout2.b(iIntValue, 0L, measuredWidth);
            }
            right = getMeasuredWidth();
        }
        viewFindViewById.layout(right - viewFindViewById.getMeasuredWidth(), viewFindViewById.getTop(), right, viewFindViewById.getBottom());
    }

    public final void setFeed(BaseFinderFeed baseFinderFeed) {
        this.feed = baseFinderFeed;
    }

    public final void setShrinkText(boolean z16) {
        this.isShrinkText = z16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderAuthorAreaLayout(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attrs, "attrs");
        this.followBtnMargin = oh5.h.a(a2.f123780d);
    }
}
