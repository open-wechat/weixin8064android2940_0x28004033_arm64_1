package wd1;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public final class i2 {

    /* renamed from: a, reason: collision with root package name */
    public static final i2 f390674a = new i2();

    public final void a(Context context, View rootView, View view, int i16, nb1.g window, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(rootView, "rootView");
        kotlin.jvm.internal.o.g(window, "window");
        ViewGroup.LayoutParams layoutParams = view != null ? view.getLayoutParams() : null;
        int i17 = R.dimen.f36929oi;
        if (i16 == 1 || i16 == 3) {
            if ((view != null ? view.getParent() : null) instanceof RelativeLayout) {
                kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                Resources resources = context.getResources();
                if (!z16) {
                    i17 = R.dimen.f36927og;
                }
                layoutParams2.bottomMargin = resources.getDimensionPixelSize(i17);
            }
            if (rootView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.LayoutParams layoutParams3 = rootView.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = context.getResources().getDimensionPixelSize(R.dimen.f36932ol);
            }
            if (window.shouldInLargeScreenCompatMode()) {
                return;
            }
            ViewGroup.LayoutParams layoutParams4 = rootView.getLayoutParams();
            layoutParams4.width = context.getResources().getDimensionPixelSize(R.dimen.f36931ok);
            rootView.setLayoutParams(layoutParams4);
            return;
        }
        if ((view != null ? view.getParent() : null) instanceof RelativeLayout) {
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams5 = (RelativeLayout.LayoutParams) layoutParams;
            Resources resources2 = context.getResources();
            if (!z16) {
                i17 = R.dimen.f36928oh;
            }
            layoutParams5.bottomMargin = resources2.getDimensionPixelSize(i17);
        }
        if (!window.shouldInLargeScreenCompatMode()) {
            if ((context.getResources().getConfiguration().screenLayout & 15) >= 3) {
                if ((view != null ? view.getParent() : null) instanceof RelativeLayout) {
                    kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                    ((RelativeLayout.LayoutParams) layoutParams).bottomMargin = context.getResources().getDimensionPixelSize(R.dimen.f36927og);
                    return;
                }
                return;
            }
        }
        ViewGroup.LayoutParams layoutParams6 = rootView.getLayoutParams();
        layoutParams6.width = -1;
        rootView.setLayoutParams(layoutParams6);
    }
}
