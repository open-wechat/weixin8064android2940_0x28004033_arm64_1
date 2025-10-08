package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class ViewStubCompat extends View {

    /* renamed from: d, reason: collision with root package name */
    public int f5360d;

    /* renamed from: e, reason: collision with root package name */
    public int f5361e;

    /* renamed from: f, reason: collision with root package name */
    public WeakReference f5362f;

    /* renamed from: g, reason: collision with root package name */
    public LayoutInflater f5363g;

    public ViewStubCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public View a() {
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ViewGroup)) {
            throw new IllegalStateException("ViewStub must have a non-null ViewGroup viewParent");
        }
        if (this.f5360d == 0) {
            throw new IllegalArgumentException("ViewStub must have a valid layoutResource");
        }
        ViewGroup viewGroup = (ViewGroup) parent;
        LayoutInflater layoutInflaterFrom = this.f5363g;
        if (layoutInflaterFrom == null) {
            layoutInflaterFrom = LayoutInflater.from(getContext());
        }
        View viewInflate = layoutInflaterFrom.inflate(this.f5360d, viewGroup, false);
        int i16 = this.f5361e;
        if (i16 != -1) {
            viewInflate.setId(i16);
        }
        int iIndexOfChild = viewGroup.indexOfChild(this);
        viewGroup.removeViewInLayout(this);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(viewInflate, iIndexOfChild, layoutParams);
        } else {
            viewGroup.addView(viewInflate, iIndexOfChild);
        }
        this.f5362f = new WeakReference(viewInflate);
        return viewInflate;
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
    }

    public int getInflatedId() {
        return this.f5361e;
    }

    public LayoutInflater getLayoutInflater() {
        return this.f5363g;
    }

    public int getLayoutResource() {
        return this.f5360d;
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        setMeasuredDimension(0, 0);
    }

    public void setInflatedId(int i16) {
        this.f5361e = i16;
    }

    public void setLayoutInflater(LayoutInflater layoutInflater) {
        this.f5363g = layoutInflater;
    }

    public void setLayoutResource(int i16) {
        this.f5360d = i16;
    }

    public void setOnInflateListener(g3 g3Var) {
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        WeakReference weakReference = this.f5362f;
        if (weakReference == null) {
            super.setVisibility(i16);
            if (i16 == 0 || i16 == 4) {
                a();
                return;
            }
            return;
        }
        View view = (View) weakReference.get();
        if (view == null) {
            throw new IllegalStateException("setVisibility called on un-referenced view");
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "androidx/appcompat/widget/ViewStubCompat", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "androidx/appcompat/widget/ViewStubCompat", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public ViewStubCompat(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f5360d = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g0.a.C, i16, 0);
        this.f5361e = typedArrayObtainStyledAttributes.getResourceId(2, -1);
        this.f5360d = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        setId(typedArrayObtainStyledAttributes.getResourceId(0, -1));
        typedArrayObtainStyledAttributes.recycle();
        setVisibility(8);
        setWillNotDraw(true);
    }
}
