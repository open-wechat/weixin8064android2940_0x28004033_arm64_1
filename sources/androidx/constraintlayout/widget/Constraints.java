package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.HashMap;

/* loaded from: classes15.dex */
public class Constraints extends ViewGroup {

    /* renamed from: d, reason: collision with root package name */
    public c f6591d;

    public Constraints(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public c getConstraintSet() {
        if (this.f6591d == null) {
            this.f6591d = new c();
        }
        c cVar = this.f6591d;
        cVar.getClass();
        int childCount = getChildCount();
        HashMap map = cVar.f6659a;
        map.clear();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            int id6 = childAt.getId();
            if (id6 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!map.containsKey(Integer.valueOf(id6))) {
                map.put(Integer.valueOf(id6), new b());
            }
            b bVar = (b) map.get(Integer.valueOf(id6));
            if (childAt instanceof ConstraintHelper) {
                ConstraintHelper constraintHelper = (ConstraintHelper) childAt;
                bVar.c(id6, layoutParams);
                if (constraintHelper instanceof Barrier) {
                    bVar.f6648t0 = 1;
                    Barrier barrier = (Barrier) constraintHelper;
                    bVar.f6646s0 = barrier.getType();
                    bVar.f6650u0 = barrier.getReferencedIds();
                }
            }
            bVar.c(id6, layoutParams);
        }
        return this.f6591d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ConstraintLayout.LayoutParams(layoutParams);
    }

    public Constraints(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        super.setVisibility(8);
    }

    public static class LayoutParams extends ConstraintLayout.LayoutParams {

        /* renamed from: l0, reason: collision with root package name */
        public final float f6592l0;

        /* renamed from: m0, reason: collision with root package name */
        public final boolean f6593m0;

        /* renamed from: n0, reason: collision with root package name */
        public final float f6594n0;

        /* renamed from: o0, reason: collision with root package name */
        public final float f6595o0;

        /* renamed from: p0, reason: collision with root package name */
        public final float f6596p0;

        /* renamed from: q0, reason: collision with root package name */
        public final float f6597q0;

        /* renamed from: r0, reason: collision with root package name */
        public final float f6598r0;

        /* renamed from: s0, reason: collision with root package name */
        public final float f6599s0;

        /* renamed from: t0, reason: collision with root package name */
        public final float f6600t0;

        /* renamed from: u0, reason: collision with root package name */
        public final float f6601u0;

        /* renamed from: v0, reason: collision with root package name */
        public final float f6602v0;

        /* renamed from: w0, reason: collision with root package name */
        public final float f6603w0;

        public LayoutParams(int i16, int i17) {
            super(i16, i17);
            this.f6592l0 = 1.0f;
            this.f6593m0 = false;
            this.f6594n0 = 0.0f;
            this.f6595o0 = 0.0f;
            this.f6596p0 = 0.0f;
            this.f6597q0 = 0.0f;
            this.f6598r0 = 1.0f;
            this.f6599s0 = 1.0f;
            this.f6600t0 = 0.0f;
            this.f6601u0 = 0.0f;
            this.f6602v0 = 0.0f;
            this.f6603w0 = 0.0f;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f6592l0 = 1.0f;
            this.f6593m0 = false;
            this.f6594n0 = 0.0f;
            this.f6595o0 = 0.0f;
            this.f6596p0 = 0.0f;
            this.f6597q0 = 0.0f;
            this.f6598r0 = 1.0f;
            this.f6599s0 = 1.0f;
            this.f6600t0 = 0.0f;
            this.f6601u0 = 0.0f;
            this.f6602v0 = 0.0f;
            this.f6603w0 = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ConstraintSet);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i16 = 0; i16 < indexCount; i16++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i16);
                if (index == R$styleable.ConstraintSet_android_alpha) {
                    this.f6592l0 = typedArrayObtainStyledAttributes.getFloat(index, this.f6592l0);
                } else if (index == R$styleable.ConstraintSet_android_elevation) {
                    this.f6594n0 = typedArrayObtainStyledAttributes.getFloat(index, this.f6594n0);
                    this.f6593m0 = true;
                } else if (index == R$styleable.ConstraintSet_android_rotationX) {
                    this.f6596p0 = typedArrayObtainStyledAttributes.getFloat(index, this.f6596p0);
                } else if (index == R$styleable.ConstraintSet_android_rotationY) {
                    this.f6597q0 = typedArrayObtainStyledAttributes.getFloat(index, this.f6597q0);
                } else if (index == R$styleable.ConstraintSet_android_rotation) {
                    this.f6595o0 = typedArrayObtainStyledAttributes.getFloat(index, this.f6595o0);
                } else if (index == R$styleable.ConstraintSet_android_scaleX) {
                    this.f6598r0 = typedArrayObtainStyledAttributes.getFloat(index, this.f6598r0);
                } else if (index == R$styleable.ConstraintSet_android_scaleY) {
                    this.f6599s0 = typedArrayObtainStyledAttributes.getFloat(index, this.f6599s0);
                } else if (index == R$styleable.ConstraintSet_android_transformPivotX) {
                    this.f6600t0 = typedArrayObtainStyledAttributes.getFloat(index, this.f6600t0);
                } else if (index == R$styleable.ConstraintSet_android_transformPivotY) {
                    this.f6601u0 = typedArrayObtainStyledAttributes.getFloat(index, this.f6601u0);
                } else if (index == R$styleable.ConstraintSet_android_translationX) {
                    this.f6602v0 = typedArrayObtainStyledAttributes.getFloat(index, this.f6602v0);
                } else if (index == R$styleable.ConstraintSet_android_translationY) {
                    this.f6603w0 = typedArrayObtainStyledAttributes.getFloat(index, this.f6603w0);
                } else if (index == R$styleable.ConstraintSet_android_translationZ) {
                    this.f6602v0 = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
                }
            }
        }
    }
}
