package com.tencent.mm.mj_publisher.finder.widgets;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import j61.q0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import or0.b;
import or0.c;
import ps0.l;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u0002J\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0002J\u0006\u0010\n\u001a\u00020\u0002\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/widgets/RoundFrameLayout;", "Landroid/widget/FrameLayout;", "", "backgroundColor", "Loh5/f0;", q0.NAME, "borderColor", "setBorderColor", "strokeWidth", "setBorderStrokeWidth", "getCornerRadius", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-mj-template_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class RoundFrameLayout extends FrameLayout {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f65586i = 0;

    /* renamed from: d, reason: collision with root package name */
    public ColorStateList f65587d;

    /* renamed from: e, reason: collision with root package name */
    public ColorStateList f65588e;

    /* renamed from: f, reason: collision with root package name */
    public final int f65589f;

    /* renamed from: g, reason: collision with root package name */
    public int f65590g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f65591h;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoundFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public final void a() {
        int height;
        ColorStateList colorStateListValueOf = this.f65587d;
        if (colorStateListValueOf == null) {
            colorStateListValueOf = ColorStateList.valueOf(-65536);
            o.f(colorStateListValueOf, "valueOf(...)");
        }
        this.f65587d = colorStateListValueOf;
        ColorStateList colorStateListValueOf2 = this.f65588e;
        if (colorStateListValueOf2 == null) {
            colorStateListValueOf2 = ColorStateList.valueOf(0);
            o.f(colorStateListValueOf2, "valueOf(...)");
        }
        this.f65588e = colorStateListValueOf2;
        int[][] iArr = {new int[]{R.attr.state_pressed}, new int[]{R.attr.state_selected}, new int[]{-16842910}, new int[0]};
        StateListDrawable stateListDrawable = new StateListDrawable();
        int i16 = 0;
        while (true) {
            height = this.f65589f;
            if (i16 >= 4) {
                break;
            }
            int[] iArr2 = iArr[i16];
            int colorForState = colorStateListValueOf.getColorForState(iArr2, 0);
            int colorForState2 = colorStateListValueOf2.getColorForState(iArr2, 0);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            if (height == 0) {
                height = getHeight() >> 1;
            }
            gradientDrawable.setCornerRadius(height);
            gradientDrawable.setColor(colorForState);
            gradientDrawable.setStroke(this.f65590g, colorForState2);
            stateListDrawable.addState(iArr2, gradientDrawable);
            i16++;
        }
        setBackground(stateListDrawable);
        if (height <= 0 || !this.f65591h) {
            setClipToOutline(false);
        } else {
            setOutlineProvider(new c(this));
            setClipToOutline(true);
        }
    }

    /* renamed from: getCornerRadius, reason: from getter */
    public final int getF65589f() {
        return this.f65589f;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i16) {
        this.f65587d = ColorStateList.valueOf(i16);
        a();
        requestLayout();
    }

    public final void setBorderColor(int i16) {
        this.f65588e = ColorStateList.valueOf(i16);
        a();
        requestLayout();
    }

    public final void setBorderStrokeWidth(int i16) {
        this.f65590g = i16;
        a();
        requestLayout();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundFrameLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.f330465i, i16, 0);
        o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(3);
        this.f65587d = colorStateList == null ? ColorStateList.valueOf(0) : colorStateList;
        ColorStateList colorStateList2 = typedArrayObtainStyledAttributes.getColorStateList(4);
        this.f65588e = colorStateList2 == null ? ColorStateList.valueOf(0) : colorStateList2;
        this.f65589f = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.f65590g = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f65591h = typedArrayObtainStyledAttributes.getBoolean(2, false);
        typedArrayObtainStyledAttributes.recycle();
        post(new b(this));
    }
}
