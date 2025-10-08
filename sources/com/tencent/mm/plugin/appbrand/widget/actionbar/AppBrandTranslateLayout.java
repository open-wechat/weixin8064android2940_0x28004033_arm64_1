package com.tencent.mm.plugin.appbrand.widget.actionbar;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import cb1.f2;
import cb1.g2;
import cb1.j0;
import cb1.v;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.lk;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kc1.q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import rd1.a0;
import rd1.b0;
import rd1.c0;
import rd1.d0;
import rd1.e0;
import rd1.f0;
import rd1.g0;
import rd1.x;
import rd1.y;
import rd1.z;
import u3.e;
import u3.j;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002:\u0003\t\f\u0005B'\b\u0007\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\b\b\u0002\u0010 \u001a\u00020\u000f\u00a2\u0006\u0004\b!\u0010\"J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fJ\u0010\u0010\u0011\u001a\u00020\u00072\b\b\u0001\u0010\u0010\u001a\u00020\u000fJ\u0014\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0012H\u0016R$\u0010\u001b\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a\u00a8\u0006#"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/widget/actionbar/AppBrandTranslateLayout;", "Landroid/widget/LinearLayout;", "Lcb1/g2;", "Lcb1/j0;", "", "Lrd1/b0;", "onTranslateRectCallback", "Loh5/f0;", "setOnTranslateRectCallback", "Lrd1/z;", "onHideCallback", "setOnHideCallback", "Lrd1/a0;", "onTranslateClick", "setOnTranslateClick", "", "color", "setStyleColor", "Lcb1/f2;", "getCurrentState", "Landroid/view/View;", "h", "Landroid/view/View;", "getDivider", "()Landroid/view/View;", "setDivider", "(Landroid/view/View;)V", "divider", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "luggage-wxa-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class AppBrandTranslateLayout extends LinearLayout implements g2 {

    /* renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ int f85784s = 0;

    /* renamed from: d, reason: collision with root package name */
    public final TextView f85785d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f85786e;

    /* renamed from: f, reason: collision with root package name */
    public final ProgressBar f85787f;

    /* renamed from: g, reason: collision with root package name */
    public final LinearLayout f85788g;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public View divider;

    /* renamed from: i, reason: collision with root package name */
    public boolean f85790i;

    /* renamed from: m, reason: collision with root package name */
    public final f2 f85791m;

    /* renamed from: n, reason: collision with root package name */
    public int f85792n;

    /* renamed from: o, reason: collision with root package name */
    public b0 f85793o;

    /* renamed from: p, reason: collision with root package name */
    public z f85794p;

    /* renamed from: q, reason: collision with root package name */
    public a0 f85795q;

    /* renamed from: r, reason: collision with root package name */
    public AnimatorSet f85796r;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AppBrandTranslateLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    @Override // cb1.g2
    public Object a(f2 f2Var, Continuation continuation) {
        int i16 = f2Var.f21535a;
        TextView textView = this.f85785d;
        ImageView imageView = this.f85786e;
        LinearLayout linearLayout = this.f85788g;
        if (i16 == 0) {
            e(0);
            d(true);
            AnimatorSet animatorSet = new AnimatorSet();
            int iC = c();
            Animator animatorB = b(linearLayout, 0, iC);
            animatorB.addListener(new d0(this));
            AnimatorSet animatorSet2 = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(150L);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textView, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat2.setDuration(150L);
            View view = this.divider;
            o.d(view);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat3.setDuration(150L);
            animatorSet2.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
            Animator duration = ValueAnimator.ofInt(0, 1).setDuration(10000L);
            AnimatorSet animatorSet3 = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(imageView, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat4.setDuration(150L);
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(textView, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat5.setDuration(150L);
            View view2 = this.divider;
            o.d(view2);
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view2, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat6.setDuration(150L);
            animatorSet3.playTogether(objectAnimatorOfFloat4, objectAnimatorOfFloat5, objectAnimatorOfFloat6);
            Animator animatorB2 = b(linearLayout, iC, 0);
            animatorB2.addListener(new e0(this));
            animatorSet.playSequentially(animatorB, animatorSet2, duration, animatorSet3, animatorB2);
            this.f85796r = animatorSet;
            animatorSet.start();
        } else if (i16 == 1) {
            int i17 = this.f85792n;
            e(1);
            if (i17 == -1) {
                d(true);
                AnimatorSet animatorSet4 = new AnimatorSet();
                Animator animatorB3 = b(linearLayout, 0, c());
                animatorB3.addListener(new f0(this));
                AnimatorSet animatorSet5 = new AnimatorSet();
                ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(imageView, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat7.setDuration(150L);
                ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(textView, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat8.setDuration(150L);
                View view3 = this.divider;
                o.d(view3);
                ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(view3, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat9.setDuration(150L);
                animatorSet5.playTogether(objectAnimatorOfFloat7, objectAnimatorOfFloat8, objectAnimatorOfFloat9);
                animatorSet4.playSequentially(animatorB3, animatorSet5);
                animatorSet4.start();
                this.f85796r = animatorSet4;
            } else {
                d(false);
                this.f85790i = true;
            }
        } else if (i16 != 2) {
            int i18 = this.f85792n;
            if (i18 != -1 && i18 != 3) {
                e(-1);
            }
        } else {
            e(2);
            this.f85790i = true;
            d(false);
            AnimatorSet animatorSet6 = new AnimatorSet();
            Animator duration2 = ValueAnimator.ofInt(1).setDuration(2000L);
            int iC2 = c();
            AnimatorSet animatorSet7 = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat10 = ObjectAnimator.ofFloat(imageView, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat10.setDuration(150L);
            ObjectAnimator objectAnimatorOfFloat11 = ObjectAnimator.ofFloat(textView, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat11.setDuration(150L);
            View view4 = this.divider;
            o.d(view4);
            ObjectAnimator objectAnimatorOfFloat12 = ObjectAnimator.ofFloat(view4, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat12.setDuration(150L);
            animatorSet7.playTogether(objectAnimatorOfFloat10, objectAnimatorOfFloat11, objectAnimatorOfFloat12);
            Animator animatorB4 = b(linearLayout, iC2, 0);
            animatorB4.addListener(new c0(this));
            animatorSet6.playSequentially(duration2, animatorSet7, animatorB4);
            animatorSet6.start();
            this.f85796r = animatorSet6;
        }
        return oh5.f0.f319900a;
    }

    public final ValueAnimator b(View view, int i16, int i17) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i16, i17);
        valueAnimatorOfInt.addUpdateListener(new g0(view));
        return valueAnimatorOfInt;
    }

    public final int c() {
        int iA = this.f85786e.getVisibility() == 8 ? 0 : lk.a(getContext(), 34);
        TextView textView = this.f85785d;
        return (int) (iA + textView.getPaint().measureText(textView.getText().toString()) + (this.f85787f.getVisibility() != 8 ? lk.a(getContext(), 26) : 0) + lk.a(getContext(), 22));
    }

    public final void d(boolean z16) {
        AnimatorSet animatorSet = this.f85796r;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.f85796r = null;
        this.f85786e.setAlpha(1.0f);
        this.f85785d.setAlpha(1.0f);
        View view = this.divider;
        o.d(view);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/actionbar/AppBrandTranslateLayout", "resetAnimation", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        a.f(view, "com/tencent/mm/plugin/appbrand/widget/actionbar/AppBrandTranslateLayout", "resetAnimation", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        this.f85788g.getLayoutParams().width = z16 ? 0 : c();
    }

    public final void e(int i16) {
        this.f85792n = i16;
        this.f85791m.f21535a = i16;
        ProgressBar progressBar = this.f85787f;
        LinearLayout linearLayout = this.f85788g;
        TextView textView = this.f85785d;
        ImageView imageView = this.f85786e;
        if (i16 == 0) {
            linearLayout.setVisibility(0);
            textView.setText(getResources().getString(R.string.f46593ln5));
            imageView.setImageResource(R.raw.app_brand_translate);
            imageView.setAlpha(1.0f);
            textView.setAlpha(1.0f);
            progressBar.setVisibility(8);
            imageView.setVisibility(0);
            View view = this.divider;
            if (view == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/actionbar/AppBrandTranslateLayout", "transTo", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view, "com/tencent/mm/plugin/appbrand/widget/actionbar/AppBrandTranslateLayout", "transTo", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (i16 == 1) {
            linearLayout.setVisibility(0);
            textView.setText(getResources().getString(R.string.lmo));
            imageView.setAlpha(1.0f);
            textView.setAlpha(1.0f);
            progressBar.setVisibility(0);
            imageView.setVisibility(8);
            View view2 = this.divider;
            if (view2 == null) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/widget/actionbar/AppBrandTranslateLayout", "transTo", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            a.f(view2, "com/tencent/mm/plugin/appbrand/widget/actionbar/AppBrandTranslateLayout", "transTo", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (i16 == 2) {
            linearLayout.setVisibility(0);
            textView.setText(getResources().getString(R.string.lly));
            imageView.setImageResource(R.raw.app_brand_translate_success);
            imageView.setAlpha(1.0f);
            textView.setAlpha(1.0f);
            progressBar.setVisibility(8);
            imageView.setVisibility(0);
            View view3 = this.divider;
            if (view3 == null) {
                return;
            }
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/appbrand/widget/actionbar/AppBrandTranslateLayout", "transTo", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            a.f(view3, "com/tencent/mm/plugin/appbrand/widget/actionbar/AppBrandTranslateLayout", "transTo", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        imageView.setVisibility(8);
        progressBar.setVisibility(8);
        linearLayout.setVisibility(8);
        View view4 = this.divider;
        if (view4 != null) {
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/appbrand/widget/actionbar/AppBrandTranslateLayout", "transTo", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            a.f(view4, "com/tencent/mm/plugin/appbrand/widget/actionbar/AppBrandTranslateLayout", "transTo", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        z zVar = this.f85794p;
        if (zVar != null) {
            q qVar = (q) zVar;
            AppBrandRuntime runtime = qVar.f288353a.getRuntime();
            o.f(runtime, "getRuntime(...)");
            runtime.f70493y.f21687e.c(new j0(2, -1, 3, 0L, -1, 0L, null, 0, 0L, null, 1000, null));
            v vVar = qVar.f288354b;
            if (vVar != null) {
                vVar.k();
            }
            m2.j("Luggage.JsApiUpdateTranslateEntry", "showTranslate STATE_HIDE", null);
        }
    }

    @Override // cb1.g2
    /* renamed from: getCurrentState, reason: from getter */
    public f2 getF85791m() {
        return this.f85791m;
    }

    public final View getDivider() {
        return this.divider;
    }

    public final void setDivider(View view) {
        this.divider = view;
    }

    public final void setOnHideCallback(z onHideCallback) {
        o.g(onHideCallback, "onHideCallback");
        this.f85794p = onHideCallback;
    }

    public final void setOnTranslateClick(a0 onTranslateClick) {
        o.g(onTranslateClick, "onTranslateClick");
        this.f85795q = onTranslateClick;
    }

    public final void setOnTranslateRectCallback(b0 onTranslateRectCallback) {
        o.g(onTranslateRectCallback, "onTranslateRectCallback");
        this.f85793o = onTranslateRectCallback;
    }

    public final void setStyleColor(int i16) {
        Drawable drawable = null;
        ProgressBar progressBar = this.f85787f;
        ImageView imageView = this.f85786e;
        TextView textView = this.f85785d;
        if (i16 == -1) {
            View view = this.divider;
            if (view != null) {
                view.setBackgroundResource(R.color.f35472cs);
            }
            textView.setTextColor(a3.a(R.color.f35478ov));
            imageView.setColorFilter(-1, PorterDuff.Mode.SRC_ATOP);
            Context context = a3.f181960a;
            Object obj = j.f369215a;
            Drawable drawableB = e.b(context, R.drawable.avr);
            if (drawableB != null) {
                drawableB.setBounds(0, 0, lk.a(getContext(), 16), lk.a(getContext(), 16));
                drawable = drawableB;
            }
            progressBar.setIndeterminateDrawable(drawable);
            return;
        }
        View view2 = this.divider;
        if (view2 != null) {
            view2.setBackgroundResource(R.color.f35473ct);
        }
        textView.setTextColor(a3.a(R.color.afd));
        imageView.setColorFilter(-16777216, PorterDuff.Mode.SRC_ATOP);
        Context context2 = a3.f181960a;
        Object obj2 = j.f369215a;
        Drawable drawableB2 = e.b(context2, R.drawable.avm);
        if (drawableB2 != null) {
            drawableB2.setBounds(0, 0, lk.a(getContext(), 16), lk.a(getContext(), 16));
            drawable = drawableB2;
        }
        progressBar.setIndeterminateDrawable(drawable);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppBrandTranslateLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f85791m = new f2(-1, null, 2, null);
        LayoutInflater.from(context).inflate(R.layout.b8l, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.f39261f93);
        o.f(viewFindViewById, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById;
        this.f85788g = linearLayout;
        View viewFindViewById2 = findViewById(R.id.f39263f95);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f85785d = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.f39260f92);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f85786e = (ImageView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.f39262f94);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f85787f = (ProgressBar) viewFindViewById4;
        Object obj = j.f369215a;
        linearLayout.setBackground(e.b(context, R.drawable.f37579yj));
        e(-1);
        setOnClickListener(new x(this));
        getViewTreeObserver().addOnGlobalLayoutListener(new y(this));
        this.f85792n = -1;
    }
}
