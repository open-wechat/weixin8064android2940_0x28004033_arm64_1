package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.R;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\b\f\u0010\rB#\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u00a2\u0006\u0004\b\f\u0010\u000fJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderBubbleLayout;", "Landroid/widget/FrameLayout;", "", "resId", "Loh5/f0;", "setContent", "color", "setBubbleColor", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderBubbleLayout extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f123097d;

    /* renamed from: e, reason: collision with root package name */
    public final FrameLayout f123098e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderBubbleLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.aer, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R.id.b1p);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById;
        this.f123097d = imageView;
        imageView.setEnabled(false);
        View viewFindViewById2 = viewInflate.findViewById(R.id.b1o);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f123098e = (FrameLayout) viewFindViewById2;
    }

    public final void setBubbleColor(int i16) throws Resources.NotFoundException {
        this.f123097d.setImageDrawable(com.tencent.mm.ui.gk.e(getContext(), R.raw.finder_bubble_arrow, i16));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i16);
        gradientDrawable.setCornerRadius(getContext().getResources().getDimension(R.dimen.f36462bl));
        this.f123098e.setBackground(gradientDrawable);
    }

    public final void setContent(int i16) {
        LayoutInflater.from(getContext()).inflate(i16, (ViewGroup) this.f123098e, true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderBubbleLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.aer, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R.id.b1p);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById;
        this.f123097d = imageView;
        imageView.setEnabled(false);
        View viewFindViewById2 = viewInflate.findViewById(R.id.b1o);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f123098e = (FrameLayout) viewFindViewById2;
    }
}
