package com.tencent.mm.plugin.finder.view.indictor;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.image.FinderImageBanner;
import com.tencent.mm.plugin.finder.view.u;
import com.tencent.mm.view.MediaBannerIndicator;
import fo2.e;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import s65.n1;
import s65.x;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0007\u0010\bB!\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\b\u0007\u0010\u000b\u00a8\u0006\f"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/indictor/FinderMediaGestureIndicator2;", "Lcom/tencent/mm/view/MediaBannerIndicator;", "Lcom/tencent/mm/plugin/finder/view/u;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderMediaGestureIndicator2 extends MediaBannerIndicator implements u {

    /* renamed from: o */
    public float f124397o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderMediaGestureIndicator2(Context context, AttributeSet attrs) {
        super(context, attrs);
        o.g(context, "context");
        o.g(attrs, "attrs");
        setIndicatorWidth((int) getResources().getDimension(R.dimen.dv));
        setIndicatorMargin(x.a(getContext(), 3.0f));
        setUnSelectDrawable(getContext().getDrawable(R.drawable.zd));
        setSelectDrawable(getContext().getDrawable(R.drawable.ze));
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i16) {
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        o.g(event, "event");
        super.onTouchEvent(event);
        if (event.getAction() == 0) {
            this.f124397o = event.getX();
        } else if (event.getAction() == 1 || event.getAction() == 3) {
            float x16 = event.getX() - this.f124397o;
            if (Math.abs(x16) >= 15.0f) {
                if (x16 < 0.0f) {
                    n1 f200051n = getF200051n();
                    if (f200051n != null) {
                        ((e) f200051n).a(Math.min(getF200050m() + 1, getF200049i() - 1));
                    }
                } else {
                    n1 f200051n2 = getF200051n();
                    if (f200051n2 != null) {
                        ((e) f200051n2).a(Math.max(getF200050m() - 1, 0));
                    }
                }
            } else if (this.f124397o < getWidth() / 2.0f) {
                n1 f200051n3 = getF200051n();
                if (f200051n3 != null) {
                    ((e) f200051n3).a(Math.max(getF200050m() - 1, 0));
                }
            } else {
                n1 f200051n4 = getF200051n();
                if (f200051n4 != null) {
                    ((e) f200051n4).a(Math.min(getF200050m() + 1, getF200049i() - 1));
                }
            }
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.view.u
    public boolean canScrollHorizontally(int i16, ViewGroup parent, float f16, float f17) {
        o.g(parent, "parent");
        Context context = getContext();
        o.e(context, "null cannot be cast to non-null type android.app.Activity");
        ViewGroup viewGroup = (ViewGroup) ((Activity) context).findViewById(R.id.fs3);
        FinderImageBanner finderImageBanner = viewGroup instanceof FinderImageBanner ? (FinderImageBanner) viewGroup : null;
        if (finderImageBanner != null) {
            return finderImageBanner.canScrollHorizontally(i16, parent, f16, f17);
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderMediaGestureIndicator2(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        o.g(context, "context");
        o.g(attrs, "attrs");
        setIndicatorWidth((int) getResources().getDimension(R.dimen.dv));
        setIndicatorMargin(x.a(getContext(), 3.0f));
        setUnSelectDrawable(getContext().getDrawable(R.drawable.zd));
        setSelectDrawable(getContext().getDrawable(R.drawable.ze));
    }
}
