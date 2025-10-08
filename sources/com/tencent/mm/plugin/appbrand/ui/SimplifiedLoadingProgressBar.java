package com.tencent.mm.plugin.appbrand.ui;

import android.content.Context;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import kotlin.Metadata;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\b\r\u0010\u000eB#\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\b\r\u0010\u0011J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/ui/SimplifiedLoadingProgressBar;", "Landroid/view/View;", "", "inside", "Loh5/f0;", "setForegroundInsidePadding", "Landroid/graphics/drawable/Drawable;", "foreground", "setForeground", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "luggage-wxa-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class SimplifiedLoadingProgressBar extends View {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimplifiedLoadingProgressBar(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
    }

    private final void setForegroundInsidePadding(boolean z16) {
        try {
            hn5.b.h(hn5.b.h(this).f("mForegroundInfo")).k("mInsidePadding", Boolean.valueOf(z16));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("Luggage.SimplifiedLoadingProgressBar", "setForegroundInsidePadding(" + z16 + ") get exception:" + e16, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public void setForeground(Drawable drawable) {
        Object foreground = getForeground();
        super.setForeground(drawable);
        if (kotlin.jvm.internal.o.b(foreground, drawable)) {
            return;
        }
        Animatable2 animatable2 = foreground instanceof Animatable2 ? (Animatable2) foreground : null;
        if (animatable2 != null) {
            animatable2.clearAnimationCallbacks();
        }
        Animatable2 animatable22 = drawable instanceof Animatable2 ? (Animatable2) drawable : null;
        if (animatable22 != null) {
            animatable22.registerAnimationCallback(new kd(animatable22, this));
        }
        setForegroundInsidePadding(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimplifiedLoadingProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimplifiedLoadingProgressBar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
    }
}
