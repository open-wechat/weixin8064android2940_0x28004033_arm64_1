package cb1;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.page.capsulebar.AppBrandCapsuleBarPlaceHolderView;

/* loaded from: classes8.dex */
public abstract class d3 {
    public static final void a(View view, Context context, boolean z16) {
        kotlin.jvm.internal.o.g(view, "<this>");
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.WAGameCapsuleBarStyleApplier", "setupCapsuleContainerMarginForGame, this:" + view.getClass().getSimpleName() + ", context:" + context.getClass().getSimpleName() + ", density:" + context.getResources().getDisplayMetrics().density, null);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = context.getResources().getDimensionPixelSize(R.dimen.f36863ml);
            marginLayoutParams.height = context.getResources().getDimensionPixelSize(z16 ? R.dimen.amp : R.dimen.f36436aw);
            view.requestLayout();
        }
    }

    public static final void b(View view, boolean z16) {
        kotlin.jvm.internal.o.g(view, "<this>");
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        a(view, context, z16);
    }

    public static final void c(View view, Context context, boolean z16) {
        kotlin.jvm.internal.o.g(view, "<this>");
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.WAGameCapsuleBarStyleApplier", "setupCapsuleMarginsForGame, this:" + view.getClass().getSimpleName() + ", context:" + context.getClass().getSimpleName() + ", density:" + context.getResources().getDisplayMetrics().density, null);
        if (view instanceof i) {
            view = ((i) view).getCapsuleContentAreaView();
        } else if (!(view instanceof AppBrandCapsuleBarPlaceHolderView)) {
            throw new IllegalStateException("Unrecognized View class".toString());
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            if (z16) {
                marginLayoutParams.rightMargin = context.getResources().getDimensionPixelSize(R.dimen.f36834lu);
            } else {
                marginLayoutParams.rightMargin = context.getResources().getDimensionPixelSize(R.dimen.f36832ls) + context.getResources().getDimensionPixelSize(R.dimen.f36862mk);
            }
            view.requestLayout();
        }
    }
}
