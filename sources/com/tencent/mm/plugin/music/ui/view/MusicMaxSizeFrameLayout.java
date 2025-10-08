package com.tencent.mm.plugin.music.ui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import t93.i;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\b\f\u0010\rB!\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u00a2\u0006\u0004\b\f\u0010\u000fJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/mm/plugin/music/ui/view/MusicMaxSizeFrameLayout;", "Landroid/widget/FrameLayout;", "", "maxHeight", "Loh5/f0;", "setMaxHeight", "maxWidth", "setMaxWidth", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-music_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class MusicMaxSizeFrameLayout extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public int f142004d;

    /* renamed from: e, reason: collision with root package name */
    public int f142005e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicMaxSizeFrameLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        o.g(context, "context");
        o.g(attrs, "attrs");
        a(attrs, 0);
    }

    public final void a(AttributeSet attributeSet, int i16) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, i.f362754b, i16, 0);
            o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.f142004d = (int) typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
            this.f142005e = (int) typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
            m2.j("Music.MusicMaxSizeFrameLayout", "[initAttribute],maxHeight:" + this.f142004d + ", maxWidth:" + this.f142005e, null);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        if (this.f142004d >= 0 || this.f142005e >= 0) {
            int measuredHeight = getMeasuredHeight();
            int measuredWidth = getMeasuredWidth();
            int measuredHeight2 = getMeasuredHeight();
            int i18 = this.f142004d;
            if (measuredHeight2 > i18) {
                measuredHeight = i18;
            }
            int measuredWidth2 = getMeasuredWidth();
            int i19 = this.f142005e;
            if (measuredWidth2 > i19) {
                measuredWidth = i19;
            }
            setMeasuredDimension(measuredWidth, measuredHeight);
        }
    }

    public final void setMaxHeight(int i16) {
        this.f142004d = i16;
    }

    public final void setMaxWidth(int i16) {
        this.f142005e = i16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicMaxSizeFrameLayout(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        o.g(context, "context");
        o.g(attrs, "attrs");
        a(attrs, i16);
    }
}
