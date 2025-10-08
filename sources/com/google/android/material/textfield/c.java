package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.legacy.widget.Space;
import com.tencent.mm.R;
import g4.a1;
import g4.o1;
import g4.y0;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final Context f26235a;

    /* renamed from: b, reason: collision with root package name */
    public final TextInputLayout f26236b;

    /* renamed from: c, reason: collision with root package name */
    public LinearLayout f26237c;

    /* renamed from: d, reason: collision with root package name */
    public int f26238d;

    /* renamed from: e, reason: collision with root package name */
    public FrameLayout f26239e;

    /* renamed from: f, reason: collision with root package name */
    public int f26240f;

    /* renamed from: g, reason: collision with root package name */
    public Animator f26241g;

    /* renamed from: h, reason: collision with root package name */
    public final float f26242h;

    /* renamed from: i, reason: collision with root package name */
    public int f26243i;

    /* renamed from: j, reason: collision with root package name */
    public int f26244j;

    /* renamed from: k, reason: collision with root package name */
    public CharSequence f26245k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f26246l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f26247m;

    /* renamed from: n, reason: collision with root package name */
    public int f26248n;

    /* renamed from: o, reason: collision with root package name */
    public CharSequence f26249o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f26250p;

    /* renamed from: q, reason: collision with root package name */
    public TextView f26251q;

    /* renamed from: r, reason: collision with root package name */
    public int f26252r;

    /* renamed from: s, reason: collision with root package name */
    public Typeface f26253s;

    public c(TextInputLayout textInputLayout) {
        this.f26235a = textInputLayout.getContext();
        this.f26236b = textInputLayout;
        this.f26242h = r0.getResources().getDimensionPixelSize(R.dimen.f37116tw);
    }

    public void a(TextView textView, int i16) {
        if (this.f26237c == null && this.f26239e == null) {
            Context context = this.f26235a;
            LinearLayout linearLayout = new LinearLayout(context);
            this.f26237c = linearLayout;
            linearLayout.setOrientation(0);
            LinearLayout linearLayout2 = this.f26237c;
            TextInputLayout textInputLayout = this.f26236b;
            textInputLayout.addView(linearLayout2, -1, -2);
            FrameLayout frameLayout = new FrameLayout(context);
            this.f26239e = frameLayout;
            this.f26237c.addView(frameLayout, -1, new FrameLayout.LayoutParams(-2, -2));
            this.f26237c.addView(new Space(context, null), new LinearLayout.LayoutParams(0, 0, 1.0f));
            if (textInputLayout.getEditText() != null) {
                b();
            }
        }
        if (i16 == 0 || i16 == 1) {
            this.f26239e.setVisibility(0);
            this.f26239e.addView(textView);
            this.f26240f++;
        } else {
            this.f26237c.addView(textView, i16);
        }
        this.f26237c.setVisibility(0);
        this.f26238d++;
    }

    public void b() {
        LinearLayout linearLayout = this.f26237c;
        TextInputLayout textInputLayout = this.f26236b;
        if ((linearLayout == null || textInputLayout.getEditText() == null) ? false : true) {
            LinearLayout linearLayout2 = this.f26237c;
            EditText editText = textInputLayout.getEditText();
            WeakHashMap weakHashMap = o1.f235921a;
            y0.k(linearLayout2, y0.f(editText), 0, y0.e(textInputLayout.getEditText()), 0);
        }
    }

    public void c() {
        Animator animator = this.f26241g;
        if (animator != null) {
            animator.cancel();
        }
    }

    public final void d(List list, boolean z16, TextView textView, int i16, int i17, int i18) {
        if (textView == null || !z16) {
            return;
        }
        if (i16 == i18 || i16 == i17) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.ALPHA, i18 == i16 ? 1.0f : 0.0f);
            objectAnimatorOfFloat.setDuration(167L);
            objectAnimatorOfFloat.setInterpolator(m9.a.f303588a);
            list.add(objectAnimatorOfFloat);
            if (i18 == i16) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.TRANSLATION_Y, -this.f26242h, 0.0f);
                objectAnimatorOfFloat2.setDuration(217L);
                objectAnimatorOfFloat2.setInterpolator(m9.a.f303591d);
                list.add(objectAnimatorOfFloat2);
            }
        }
    }

    public boolean e() {
        return (this.f26244j != 1 || this.f26247m == null || TextUtils.isEmpty(this.f26245k)) ? false : true;
    }

    public final TextView f(int i16) {
        if (i16 == 1) {
            return this.f26247m;
        }
        if (i16 != 2) {
            return null;
        }
        return this.f26251q;
    }

    public void g() {
        this.f26245k = null;
        c();
        if (this.f26243i == 1) {
            if (!this.f26250p || TextUtils.isEmpty(this.f26249o)) {
                this.f26244j = 0;
            } else {
                this.f26244j = 2;
            }
        }
        j(this.f26243i, this.f26244j, i(this.f26247m, null));
    }

    public void h(TextView textView, int i16) {
        FrameLayout frameLayout;
        LinearLayout linearLayout = this.f26237c;
        if (linearLayout == null) {
            return;
        }
        boolean z16 = true;
        if (i16 != 0 && i16 != 1) {
            z16 = false;
        }
        if (!z16 || (frameLayout = this.f26239e) == null) {
            linearLayout.removeView(textView);
        } else {
            int i17 = this.f26240f - 1;
            this.f26240f = i17;
            if (i17 == 0) {
                frameLayout.setVisibility(8);
            }
            this.f26239e.removeView(textView);
        }
        int i18 = this.f26238d - 1;
        this.f26238d = i18;
        LinearLayout linearLayout2 = this.f26237c;
        if (i18 == 0) {
            linearLayout2.setVisibility(8);
        }
    }

    public final boolean i(TextView textView, CharSequence charSequence) {
        WeakHashMap weakHashMap = o1.f235921a;
        TextInputLayout textInputLayout = this.f26236b;
        return a1.c(textInputLayout) && textInputLayout.isEnabled() && !(this.f26244j == this.f26243i && textView != null && TextUtils.equals(textView.getText(), charSequence));
    }

    public final void j(int i16, int i17, boolean z16) {
        TextView textViewF;
        TextView textViewF2;
        if (z16) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f26241g = animatorSet;
            ArrayList arrayList = new ArrayList();
            d(arrayList, this.f26250p, this.f26251q, 2, i16, i17);
            d(arrayList, this.f26246l, this.f26247m, 1, i16, i17);
            m9.b.a(animatorSet, arrayList);
            animatorSet.addListener(new b(this, i17, f(i16), i16, f(i17)));
            animatorSet.start();
        } else if (i16 != i17) {
            if (i17 != 0 && (textViewF2 = f(i17)) != null) {
                textViewF2.setVisibility(0);
                textViewF2.setAlpha(1.0f);
            }
            if (i16 != 0 && (textViewF = f(i16)) != null) {
                textViewF.setVisibility(4);
                if (i16 == 1) {
                    textViewF.setText((CharSequence) null);
                }
            }
            this.f26243i = i17;
        }
        TextInputLayout textInputLayout = this.f26236b;
        textInputLayout.l();
        textInputLayout.n(z16, false);
        textInputLayout.q();
    }
}
