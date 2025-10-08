package com.tencent.mm.plugin.gallery.view;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.s2;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import tt2.c;
import tt2.d;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0004\b\u0012\u0010\u0013B#\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u00a2\u0006\u0004\b\u0012\u0010\u0016J\u0006\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R\u001b\u0010\r\u001a\u00020\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2 = {"Lcom/tencent/mm/plugin/gallery/view/AlbumScrollBarContainer;", "Landroid/widget/FrameLayout;", "Ltt2/d;", "getUICore", "", "translationY", "Loh5/f0;", "setTranslationY", "Lcom/tencent/mm/plugin/gallery/view/TouchableGalleryScrollBar;", "e", "Loh5/g;", "getSliderView", "()Lcom/tencent/mm/plugin/gallery/view/TouchableGalleryScrollBar;", "sliderView", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-gallery_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class AlbumScrollBarContainer extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final String f130242d;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final g sliderView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlbumScrollBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f130242d = "MicroMsg.AlbumScrollBarContainer-[" + hashCode() + ']';
        this.sliderView = h.a(new c(this));
    }

    private final TouchableGalleryScrollBar getSliderView() {
        return (TouchableGalleryScrollBar) this.sliderView.getValue();
    }

    public final d getUICore() {
        return getSliderView();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Size sizeD = getSliderView().d(s2.NORMAL);
        boolean z16 = getSliderView().getParent() != null;
        m2.j(this.f130242d, "onAttachedToWindow: " + z16, null);
        if (z16) {
            ViewParent parent = getSliderView().getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(getSliderView());
            }
        }
        addView(getSliderView(), sizeD.getWidth(), sizeD.getHeight());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m2.j(this.f130242d, "onDetachedFromWindow: ", null);
        removeView(getSliderView());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        measureChildren(i16, i17);
        int childCount = getChildCount();
        int i18 = 0;
        int i19 = 0;
        for (int i26 = 0; i26 < childCount; i26++) {
            View childAt = getChildAt(i26);
            int measuredWidth = childAt.getMeasuredWidth() + childAt.getPaddingLeft() + childAt.getPaddingRight();
            int measuredHeight = childAt.getMeasuredHeight() + childAt.getPaddingTop() + childAt.getPaddingBottom();
            if (measuredWidth > i18) {
                i18 = measuredWidth;
            }
            if (measuredHeight > i19) {
                i19 = measuredHeight;
            }
        }
        setMeasuredDimension(View.resolveSize(i18 + getPaddingLeft() + getPaddingRight(), i16), View.resolveSize(i19 + getPaddingTop() + getPaddingBottom(), i17));
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
    }

    @Override // android.view.View
    public void setTranslationY(float f16) {
        getTranslationY();
        super.setTranslationY(f16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlbumScrollBarContainer(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f130242d = "MicroMsg.AlbumScrollBarContainer-[" + hashCode() + ']';
        this.sliderView = h.a(new c(this));
    }
}
