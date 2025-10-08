package com.tencent.mm.plugin.finder.live.util;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.RelativeLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ld2.a0;
import ld2.b0;
import ld2.z;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0011B\u0019\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\b\f\u0010\rB!\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\u0004\b\f\u0010\u0010R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00028BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00028BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/util/FinderLivePushReplaceLayout;", "Landroid/widget/RelativeLayout;", "Landroid/view/View;", "getFirstChild", "()Landroid/view/View;", "firstChild", "getSecondChild", "secondChild", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "ld2/z", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FinderLivePushReplaceLayout extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f109377d = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLivePushReplaceLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        o.g(context, "context");
        o.g(attrs, "attrs");
    }

    private final View getFirstChild() {
        if (getChildCount() != 0) {
            return getChildAt(0);
        }
        return null;
    }

    private final View getSecondChild() {
        if (getChildCount() > 1) {
            return getChildAt(1);
        }
        return null;
    }

    public final boolean a(View view, z pushDirection, long j16) {
        o.g(pushDirection, "pushDirection");
        if (getSecondChild() != null || view == null) {
            return false;
        }
        addView(view);
        int iOrdinal = pushDirection.ordinal();
        if (iOrdinal == 1) {
            view.setTranslationY(getHeight());
        } else if (iOrdinal == 2) {
            view.setTranslationY(-getHeight());
        } else if (iOrdinal == 3) {
            view.setTranslationX(getWidth());
        } else if (iOrdinal == 4) {
            view.setTranslationX(-getWidth());
        }
        if (pushDirection == z.f297854d) {
            post(new a0(this));
        } else {
            View firstChild = getFirstChild();
            if (firstChild != null) {
                ViewPropertyAnimator viewPropertyAnimatorAnimate = firstChild.animate();
                int iOrdinal2 = pushDirection.ordinal();
                if (iOrdinal2 == 1) {
                    viewPropertyAnimatorAnimate.translationY(-getHeight());
                } else if (iOrdinal2 == 2) {
                    viewPropertyAnimatorAnimate.translationY(getHeight());
                } else if (iOrdinal2 == 3) {
                    viewPropertyAnimatorAnimate.translationX(-getWidth());
                } else if (iOrdinal2 == 4) {
                    viewPropertyAnimatorAnimate.translationX(getWidth());
                }
                viewPropertyAnimatorAnimate.setListener(null);
                viewPropertyAnimatorAnimate.setDuration(j16);
                viewPropertyAnimatorAnimate.start();
            }
            View secondChild = getSecondChild();
            if (secondChild != null) {
                ViewPropertyAnimator viewPropertyAnimatorAnimate2 = secondChild.animate();
                viewPropertyAnimatorAnimate2.translationX(0.0f);
                viewPropertyAnimatorAnimate2.translationY(0.0f);
                viewPropertyAnimatorAnimate2.setListener(new b0(this));
                viewPropertyAnimatorAnimate2.setDuration(j16);
                viewPropertyAnimatorAnimate2.start();
            }
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLivePushReplaceLayout(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        o.g(context, "context");
        o.g(attrs, "attrs");
    }
}
