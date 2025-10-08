package com.google.android.material.bottomnavigation;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.a3;
import g4.f1;
import g4.o1;
import g4.q0;
import g4.x0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;
import l0.h0;
import l0.u;
import u3.j;

/* loaded from: classes12.dex */
public class BottomNavigationItemView extends FrameLayout implements h0 {

    /* renamed from: s, reason: collision with root package name */
    public static final int[] f26020s = {R.attr.state_checked};

    /* renamed from: d, reason: collision with root package name */
    public final int f26021d;

    /* renamed from: e, reason: collision with root package name */
    public float f26022e;

    /* renamed from: f, reason: collision with root package name */
    public float f26023f;

    /* renamed from: g, reason: collision with root package name */
    public float f26024g;

    /* renamed from: h, reason: collision with root package name */
    public int f26025h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f26026i;

    /* renamed from: m, reason: collision with root package name */
    public final ImageView f26027m;

    /* renamed from: n, reason: collision with root package name */
    public final TextView f26028n;

    /* renamed from: o, reason: collision with root package name */
    public final TextView f26029o;

    /* renamed from: p, reason: collision with root package name */
    public int f26030p;

    /* renamed from: q, reason: collision with root package name */
    public u f26031q;

    /* renamed from: r, reason: collision with root package name */
    public ColorStateList f26032r;

    public BottomNavigationItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void a(View view, int i16, int i17) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i16;
        layoutParams.gravity = i17;
        view.setLayoutParams(layoutParams);
    }

    @Override // l0.h0
    public void b(u uVar, int i16) {
        this.f26031q = uVar;
        setCheckable(uVar.isCheckable());
        setChecked(uVar.isChecked());
        setEnabled(uVar.isEnabled());
        setIcon(uVar.getIcon());
        setTitle(uVar.f294973h);
        setId(uVar.f294969d);
        if (!TextUtils.isEmpty(uVar.f294985w)) {
            setContentDescription(uVar.f294985w);
        }
        a3.a(this, uVar.f294986x);
        setVisibility(uVar.isVisible() ? 0 : 8);
    }

    public final void c(View view, float f16, float f17, int i16) {
        view.setScaleX(f16);
        view.setScaleY(f17);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/google/android/material/bottomnavigation/BottomNavigationItemView", "setViewValues", "(Landroid/view/View;FFI)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/google/android/material/bottomnavigation/BottomNavigationItemView", "setViewValues", "(Landroid/view/View;FFI)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // l0.h0
    public u getItemData() {
        return this.f26031q;
    }

    public int getItemPosition() {
        return this.f26030p;
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i16) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i16 + 1);
        u uVar = this.f26031q;
        if (uVar != null && uVar.isCheckable() && this.f26031q.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f26020s);
        }
        return iArrOnCreateDrawableState;
    }

    public void setCheckable(boolean z16) {
        refreshDrawableState();
    }

    public void setChecked(boolean z16) {
        TextView textView = this.f26029o;
        textView.setPivotX(textView.getWidth() / 2);
        textView.setPivotY(textView.getBaseline());
        TextView textView2 = this.f26028n;
        textView2.setPivotX(textView2.getWidth() / 2);
        textView2.setPivotY(textView2.getBaseline());
        int i16 = this.f26025h;
        int i17 = this.f26021d;
        View view = this.f26027m;
        if (i16 != -1) {
            if (i16 == 0) {
                if (z16) {
                    a(view, i17, 49);
                    c(textView, 1.0f, 1.0f, 0);
                } else {
                    a(view, i17, 17);
                    c(textView, 0.5f, 0.5f, 4);
                }
                textView2.setVisibility(4);
            } else if (i16 != 1) {
                if (i16 == 2) {
                    a(view, i17, 17);
                    textView.setVisibility(8);
                    textView2.setVisibility(8);
                }
            } else if (z16) {
                a(view, (int) (i17 + this.f26022e), 49);
                c(textView, 1.0f, 1.0f, 0);
                float f16 = this.f26023f;
                c(textView2, f16, f16, 4);
            } else {
                a(view, i17, 49);
                float f17 = this.f26024g;
                c(textView, f17, f17, 4);
                c(textView2, 1.0f, 1.0f, 0);
            }
        } else if (this.f26026i) {
            if (z16) {
                a(view, i17, 49);
                c(textView, 1.0f, 1.0f, 0);
            } else {
                a(view, i17, 17);
                c(textView, 0.5f, 0.5f, 4);
            }
            textView2.setVisibility(4);
        } else if (z16) {
            a(view, (int) (i17 + this.f26022e), 49);
            c(textView, 1.0f, 1.0f, 0);
            float f18 = this.f26023f;
            c(textView2, f18, f18, 4);
        } else {
            a(view, i17, 49);
            float f19 = this.f26024g;
            c(textView, f19, f19, 4);
            c(textView2, 1.0f, 1.0f, 0);
        }
        refreshDrawableState();
        setSelected(z16);
    }

    @Override // android.view.View
    public void setEnabled(boolean z16) {
        super.setEnabled(z16);
        this.f26028n.setEnabled(z16);
        this.f26029o.setEnabled(z16);
        this.f26027m.setEnabled(z16);
        if (!z16) {
            WeakHashMap weakHashMap = o1.f235921a;
            f1.d(this, null);
        } else {
            PointerIcon pointerIconB = q0.b(getContext(), 1002);
            WeakHashMap weakHashMap2 = o1.f235921a;
            f1.d(this, pointerIconB);
        }
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable = constantState.newDrawable();
            }
            drawable = drawable.mutate();
            y3.b.h(drawable, this.f26032r);
        }
        this.f26027m.setImageDrawable(drawable);
    }

    public void setIconSize(int i16) {
        ImageView imageView = this.f26027m;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
        layoutParams.width = i16;
        layoutParams.height = i16;
        imageView.setLayoutParams(layoutParams);
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.f26032r = colorStateList;
        u uVar = this.f26031q;
        if (uVar != null) {
            setIcon(uVar.getIcon());
        }
    }

    public void setItemBackground(int i16) {
        Drawable drawableB;
        if (i16 == 0) {
            drawableB = null;
        } else {
            Context context = getContext();
            Object obj = j.f369215a;
            drawableB = u3.e.b(context, i16);
        }
        setItemBackground(drawableB);
    }

    public void setItemPosition(int i16) {
        this.f26030p = i16;
    }

    public void setLabelVisibilityMode(int i16) {
        if (this.f26025h != i16) {
            this.f26025h = i16;
            u uVar = this.f26031q;
            if (uVar != null) {
                setChecked(uVar.isChecked());
            }
        }
    }

    public void setShifting(boolean z16) {
        if (this.f26026i != z16) {
            this.f26026i = z16;
            u uVar = this.f26031q;
            if (uVar != null) {
                setChecked(uVar.isChecked());
            }
        }
    }

    public void setTextAppearanceActive(int i16) {
        TextView textView = this.f26029o;
        textView.setTextAppearance(i16);
        float textSize = this.f26028n.getTextSize();
        float textSize2 = textView.getTextSize();
        this.f26022e = textSize - textSize2;
        this.f26023f = (textSize2 * 1.0f) / textSize;
        this.f26024g = (textSize * 1.0f) / textSize2;
    }

    public void setTextAppearanceInactive(int i16) {
        TextView textView = this.f26028n;
        textView.setTextAppearance(i16);
        float textSize = textView.getTextSize();
        float textSize2 = this.f26029o.getTextSize();
        this.f26022e = textSize - textSize2;
        this.f26023f = (textSize2 * 1.0f) / textSize;
        this.f26024g = (textSize * 1.0f) / textSize2;
    }

    public void setTextColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f26028n.setTextColor(colorStateList);
            this.f26029o.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        this.f26028n.setText(charSequence);
        this.f26029o.setText(charSequence);
        u uVar = this.f26031q;
        if (uVar == null || TextUtils.isEmpty(uVar.f294985w)) {
            setContentDescription(charSequence);
        }
    }

    public BottomNavigationItemView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f26030p = -1;
        Resources resources = getResources();
        LayoutInflater.from(context).inflate(com.tencent.mm.R.layout.a3r, (ViewGroup) this, true);
        setBackgroundResource(com.tencent.mm.R.drawable.f38153r2);
        this.f26021d = resources.getDimensionPixelSize(com.tencent.mm.R.dimen.f37092t8);
        this.f26027m = (ImageView) findViewById(com.tencent.mm.R.id.h5n);
        TextView textView = (TextView) findViewById(com.tencent.mm.R.id.n09);
        this.f26028n = textView;
        TextView textView2 = (TextView) findViewById(com.tencent.mm.R.id.hsy);
        this.f26029o = textView2;
        WeakHashMap weakHashMap = o1.f235921a;
        x0.s(textView, 2);
        x0.s(textView2, 2);
        setFocusable(true);
        float textSize = textView.getTextSize();
        float textSize2 = textView2.getTextSize();
        this.f26022e = textSize - textSize2;
        this.f26023f = (textSize2 * 1.0f) / textSize;
        this.f26024g = (textSize * 1.0f) / textSize2;
    }

    public void setItemBackground(Drawable drawable) {
        WeakHashMap weakHashMap = o1.f235921a;
        x0.q(this, drawable);
    }
}
