package com.tencent.mm.mj_publisher.finder.movie_composing.widgets;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.tencent.mm.plugin.gif.MMAnimateView;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ps0.l;
import uq0.b;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000eB#\b\u0007\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u0002\u00a2\u0006\u0004\b\u000b\u0010\fB\u001b\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0004\b\u000b\u0010\rJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002\u00a8\u0006\u000f"}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/movie_composing/widgets/MCRoundCornerAnimateView;", "Lcom/tencent/mm/plugin/gif/MMAnimateView;", "", "radius", "Loh5/f0;", "setRadius", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "style", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "uq0/b", "plugin-mj-template_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class MCRoundCornerAnimateView extends MMAnimateView {

    /* renamed from: n, reason: collision with root package name */
    public int f65290n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MCRoundCornerAnimateView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.f330459c);
            o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.f65290n = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
        setClipToOutline(true);
        setOutlineProvider(new b(this.f65290n));
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        x();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        y();
        super.onDetachedFromWindow();
    }

    public final void setRadius(int i16) {
        this.f65290n = i16;
        setClipToOutline(true);
        setOutlineProvider(new b(i16));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MCRoundCornerAnimateView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }
}
