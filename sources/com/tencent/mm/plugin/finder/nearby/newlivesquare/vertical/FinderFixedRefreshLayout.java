package com.tencent.mm.plugin.finder.nearby.newlivesquare.vertical;

import ah0.z;
import android.content.Context;
import android.util.AttributeSet;
import android.view.animation.AnimationUtils;
import ch2.a;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import np2.b;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B#\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/finder/nearby/newlivesquare/vertical/FinderFixedRefreshLayout;", "Lcom/tencent/mm/plugin/finder/view/FinderRefreshLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-nearby_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public class FinderFixedRefreshLayout extends FinderRefreshLayout {
    public static final /* synthetic */ int K = 0;

    /* renamed from: J, reason: collision with root package name */
    public final String f115146J;

    public FinderFixedRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f115146J = "FinderFixedRefreshLayout";
    }

    @Override // com.tencent.mm.view.refreshLayout.WxRefreshLayout, android.view.View
    public void computeScroll() {
        if (getScroller().isFinished() || getScroller().timePassed() >= 0) {
            super.computeScroll();
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        m2.e(this.f115146J, "computeScroll error,  timePassed: " + getScroller().timePassed() + " animTime: " + jCurrentAnimationTimeMillis + " duration: " + getScroller().getDuration(), null);
        z.a(b.f313277b, "computeScrollError", false, null, null, false, false, new a(this, jCurrentAnimationTimeMillis), 60, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderFixedRefreshLayout(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        o.g(attrs, "attrs");
        this.f115146J = "FinderFixedRefreshLayout";
    }
}
