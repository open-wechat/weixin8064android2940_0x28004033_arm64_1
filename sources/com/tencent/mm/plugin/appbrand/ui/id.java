package com.tencent.mm.plugin.appbrand.ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public final class id extends RelativeLayout implements rd1.k0 {

    /* renamed from: d, reason: collision with root package name */
    public View.OnClickListener f84561d;

    /* renamed from: e, reason: collision with root package name */
    public int f84562e;

    /* renamed from: f, reason: collision with root package name */
    public final int f84563f;

    /* renamed from: g, reason: collision with root package name */
    public final ImageView f84564g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f84565h;

    /* renamed from: i, reason: collision with root package name */
    public View f84566i;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.plugin.appbrand.widget.y f84567m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public id(Context context) throws Resources.NotFoundException {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f84562e = -16777216;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.f36438ay);
        this.f84563f = dimensionPixelSize;
        setLayoutParams(new ViewGroup.LayoutParams(-1, dimensionPixelSize));
        ImageView imageView = new ImageView(context);
        imageView.setPadding(context.getResources().getDimensionPixelSize(R.dimen.f36735j3), 0, context.getResources().getDimensionPixelSize(R.dimen.f36735j3), 0);
        imageView.setBackgroundResource(R.drawable.f37538b9);
        imageView.setImageResource(R.drawable.bu7);
        imageView.setId(R.id.f39273gy);
        imageView.setLayoutParams(new ViewGroup.LayoutParams(-2, -1));
        imageView.setOnClickListener(new hd(this));
        FrameLayout frameLayout = new FrameLayout(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams.addRule(20);
        layoutParams.addRule(9);
        layoutParams.addRule(15);
        frameLayout.setLayoutParams(layoutParams);
        frameLayout.setMinimumWidth(context.getResources().getDimensionPixelSize(R.dimen.f36840m0));
        frameLayout.addView(imageView);
        addView(frameLayout);
        this.f84564g = imageView;
        TextView textView = new TextView(context);
        textView.setTextSize(0, context.getResources().getDimensionPixelSize(R.dimen.f36376b));
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMaxLines(1);
        textView.setGravity(16);
        textView.setId(R.id.f39286hc);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(13);
        textView.setLayoutParams(layoutParams2);
        addView(textView);
        this.f84565h = textView;
    }

    @Override // rd1.k0
    public View getActionView() {
        return this;
    }

    public double getBackgroundAlpha() {
        return 1.0d;
    }

    @Override // rd1.k0
    /* renamed from: getBackgroundColor */
    public int getF344425d() {
        Drawable background = getBackground();
        ColorDrawable colorDrawable = background instanceof ColorDrawable ? (ColorDrawable) background : null;
        if (colorDrawable != null) {
            return colorDrawable.getColor();
        }
        return 0;
    }

    public View getCapsuleView() {
        return null;
    }

    public int getForegroundColor() {
        return this.f84562e;
    }

    public CharSequence getMainTitle() {
        return this.f84565h.getText();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        View view = this.f84566i;
        if (view != null) {
            if (view == null) {
                kotlin.jvm.internal.o.o("mProgressBar");
                throw null;
            }
            if (view.getVisibility() == 0) {
                com.tencent.mm.plugin.appbrand.widget.y yVar = this.f84567m;
                if (yVar != null) {
                    yVar.start();
                } else {
                    kotlin.jvm.internal.o.o("mProgressLoadingDrawable");
                    throw null;
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.tencent.mm.plugin.appbrand.widget.y yVar = this.f84567m;
        if (yVar != null) {
            if (yVar != null) {
                yVar.stop();
            } else {
                kotlin.jvm.internal.o.o("mProgressLoadingDrawable");
                throw null;
            }
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, View.MeasureSpec.makeMeasureSpec(this.f84563f, 1073741824));
    }

    @Override // rd1.k0
    public void setBackButtonClickListener(View.OnClickListener onClickListener) {
        this.f84561d = onClickListener;
    }

    public void setBackgroundAlpha(double d16) {
    }

    @Override // android.view.View, rd1.k0
    public void setBackgroundColor(int i16) {
        super.setBackgroundColor(i16);
        if (i16 != 0) {
            setWillNotDraw(false);
        } else {
            setWillNotDraw(true);
        }
    }

    @Override // rd1.k0
    public void setCloseButtonClickListener(View.OnClickListener onClickListener) {
        this.f84561d = onClickListener;
    }

    @Override // rd1.k0
    public void setForegroundColor(int i16) {
        this.f84562e = i16;
        this.f84564g.setColorFilter(i16, PorterDuff.Mode.SRC_ATOP);
        this.f84565h.setTextColor(this.f84562e);
        com.tencent.mm.plugin.appbrand.widget.y yVar = this.f84567m;
        if (yVar != null) {
            yVar.f86854h = this.f84562e;
            yVar.invalidateSelf();
            com.tencent.mm.plugin.appbrand.widget.y yVar2 = this.f84567m;
            if (yVar2 == null) {
                kotlin.jvm.internal.o.o("mProgressLoadingDrawable");
                throw null;
            }
            View view = this.f84566i;
            if (view == null) {
                kotlin.jvm.internal.o.o("mProgressBar");
                throw null;
            }
            if (view instanceof ProgressBar) {
                ((ProgressBar) view).setIndeterminateDrawable(yVar2);
            } else if (view instanceof SimplifiedLoadingProgressBar) {
                ((SimplifiedLoadingProgressBar) view).setForeground(yVar2);
            } else {
                view.setBackground(yVar2);
            }
        }
    }

    @Override // rd1.k0
    public void setForegroundStyle(String style) {
        kotlin.jvm.internal.o.g(style, "style");
        setForegroundColor(rd1.j0.a(style).f344416d);
    }

    @Override // rd1.k0
    public void setLoadingIconVisibility(boolean z16) {
        if (!z16) {
            View view = this.f84566i;
            if (view == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ui/SimplifiedActionBarForPluginSplash", "setLoadingIconVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/appbrand/ui/SimplifiedActionBarForPluginSplash", "setLoadingIconVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            com.tencent.mm.plugin.appbrand.widget.y yVar = this.f84567m;
            if (yVar != null) {
                yVar.stop();
                return;
            } else {
                kotlin.jvm.internal.o.o("mProgressLoadingDrawable");
                throw null;
            }
        }
        if (this.f84566i == null) {
            this.f84567m = new com.tencent.mm.plugin.appbrand.widget.t(getContext());
            Context context = getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            View simplifiedLoadingProgressBar = new SimplifiedLoadingProgressBar(context);
            this.f84566i = simplifiedLoadingProgressBar;
            int iB = is4.a.b(simplifiedLoadingProgressBar.getContext(), 3);
            simplifiedLoadingProgressBar.setPadding(iB, iB, iB, iB);
            simplifiedLoadingProgressBar.setId(R.id.f39269gu);
            int iB2 = is4.a.b(simplifiedLoadingProgressBar.getContext(), 24);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iB2, iB2);
            layoutParams.addRule(15);
            TextView textView = this.f84565h;
            layoutParams.addRule(0, textView.getId());
            layoutParams.addRule(16, textView.getId());
            simplifiedLoadingProgressBar.setLayoutParams(layoutParams);
            com.tencent.mm.plugin.appbrand.widget.y yVar2 = this.f84567m;
            if (yVar2 == null) {
                kotlin.jvm.internal.o.o("mProgressLoadingDrawable");
                throw null;
            }
            yVar2.f86854h = this.f84562e;
            yVar2.invalidateSelf();
            Drawable drawable = this.f84567m;
            if (drawable == null) {
                kotlin.jvm.internal.o.o("mProgressLoadingDrawable");
                throw null;
            }
            if (simplifiedLoadingProgressBar instanceof ProgressBar) {
                ((ProgressBar) simplifiedLoadingProgressBar).setIndeterminateDrawable(drawable);
            } else {
                simplifiedLoadingProgressBar.setForeground(drawable);
            }
            addView(simplifiedLoadingProgressBar);
        }
        View view2 = this.f84566i;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("mProgressBar");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/ui/SimplifiedActionBarForPluginSplash", "setLoadingIconVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/appbrand/ui/SimplifiedActionBarForPluginSplash", "setLoadingIconVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        com.tencent.mm.plugin.appbrand.widget.y yVar3 = this.f84567m;
        if (yVar3 == null) {
            kotlin.jvm.internal.o.o("mProgressLoadingDrawable");
            throw null;
        }
        yVar3.b();
        if (isAttachedToWindow()) {
            com.tencent.mm.plugin.appbrand.widget.y yVar4 = this.f84567m;
            if (yVar4 != null) {
                yVar4.start();
            } else {
                kotlin.jvm.internal.o.o("mProgressLoadingDrawable");
                throw null;
            }
        }
    }

    @Override // rd1.k0
    public void setMainTitle(CharSequence charSequence) {
        this.f84565h.setText(charSequence);
    }

    @Override // rd1.k0
    public void setNavHidden(boolean z16) {
        this.f84564g.setVisibility(!z16 ? 0 : 8);
    }

    public void setOptionButtonClickListener(View.OnClickListener listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
    }
}
