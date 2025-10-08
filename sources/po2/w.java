package po2;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.Layout;
import android.text.TextUtils;
import android.util.StateSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.a3;
import com.tencent.mm.plugin.finder.view.tabcomp.FinderTabLayout;
import g4.f1;
import g4.o1;
import g4.q0;
import g4.x0;
import g4.y0;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class w extends LinearLayout {

    /* renamed from: p */
    public static final /* synthetic */ int f329255p = 0;

    /* renamed from: d */
    public u f329256d;

    /* renamed from: e */
    public TextView f329257e;

    /* renamed from: f */
    public ImageView f329258f;

    /* renamed from: g */
    public View f329259g;

    /* renamed from: h */
    public TextView f329260h;

    /* renamed from: i */
    public ImageView f329261i;

    /* renamed from: m */
    public Drawable f329262m;

    /* renamed from: n */
    public int f329263n;

    /* renamed from: o */
    public final /* synthetic */ FinderTabLayout f329264o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(FinderTabLayout finderTabLayout, Context context) {
        super(context);
        this.f329264o = finderTabLayout;
        this.f329263n = 2;
        c(context);
        int i16 = finderTabLayout.f125060h;
        int i17 = finderTabLayout.f125061i;
        int i18 = finderTabLayout.f125062m;
        int i19 = finderTabLayout.f125063n;
        WeakHashMap weakHashMap = o1.f235921a;
        y0.k(this, i16, i17, i18, i19);
        setGravity(17);
        setOrientation(!finderTabLayout.G ? 1 : 0);
        setClickable(true);
        f1.d(this, q0.b(getContext(), 1002));
    }

    public int getContentWidth() {
        View[] viewArr = {this.f329257e, this.f329258f, this.f329259g};
        int iMax = 0;
        int iMin = 0;
        boolean z16 = false;
        for (int i16 = 0; i16 < 3; i16++) {
            View view = viewArr[i16];
            if (view != null && view.getVisibility() == 0) {
                iMin = z16 ? Math.min(iMin, view.getLeft()) : view.getLeft();
                iMax = z16 ? Math.max(iMax, view.getRight()) : view.getRight();
                z16 = true;
            }
        }
        return iMax - iMin;
    }

    public final void b() {
        Drawable drawable;
        u uVar = this.f329256d;
        Drawable drawableMutate = null;
        View view = uVar != null ? uVar.f329249f : null;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent != this) {
                if (parent != null) {
                    ((ViewGroup) parent).removeView(view);
                }
                addView(view);
            }
            this.f329259g = view;
            TextView textView = this.f329257e;
            if (textView != null) {
                textView.setVisibility(8);
            }
            ImageView imageView = this.f329258f;
            if (imageView != null) {
                imageView.setVisibility(8);
                this.f329258f.setImageDrawable(null);
            }
            TextView textView2 = (TextView) view.findViewById(R.id.text1);
            this.f329260h = textView2;
            if (textView2 != null) {
                this.f329263n = androidx.core.widget.t.b(textView2);
            }
            this.f329261i = (ImageView) view.findViewById(R.id.icon);
        } else {
            View view2 = this.f329259g;
            if (view2 != null) {
                removeView(view2);
                this.f329259g = null;
            }
            this.f329260h = null;
            this.f329261i = null;
        }
        boolean z16 = false;
        if (this.f329259g == null) {
            if (this.f329258f == null) {
                ImageView imageView2 = (ImageView) LayoutInflater.from(getContext()).inflate(com.tencent.mm.R.layout.a3t, (ViewGroup) this, false);
                addView(imageView2, 0);
                this.f329258f = imageView2;
            }
            if (uVar != null && (drawable = uVar.f329245b) != null) {
                drawableMutate = drawable.mutate();
            }
            FinderTabLayout finderTabLayout = this.f329264o;
            if (drawableMutate != null) {
                y3.b.h(drawableMutate, finderTabLayout.f125066q);
                PorterDuff.Mode mode = finderTabLayout.f125069t;
                if (mode != null) {
                    y3.b.i(drawableMutate, mode);
                }
            }
            if (this.f329257e == null) {
                TextView textView3 = (TextView) LayoutInflater.from(getContext()).inflate(com.tencent.mm.R.layout.a3u, (ViewGroup) this, false);
                addView(textView3);
                this.f329257e = textView3;
                this.f329263n = androidx.core.widget.t.b(textView3);
            }
            this.f329257e.setTextAppearance(finderTabLayout.f125064o);
            ColorStateList colorStateList = finderTabLayout.f125065p;
            if (colorStateList != null) {
                this.f329257e.setTextColor(colorStateList);
            }
            d(this.f329257e, this.f329258f);
        } else {
            TextView textView4 = this.f329260h;
            if (textView4 != null || this.f329261i != null) {
                d(textView4, this.f329261i);
            }
        }
        if (uVar != null && !TextUtils.isEmpty(uVar.f329247d)) {
            setContentDescription(uVar.f329247d);
        }
        if (uVar != null) {
            FinderTabLayout finderTabLayout2 = uVar.f329250g;
            if (finderTabLayout2 == null) {
                throw new IllegalArgumentException("Tab not attached to a CustomTabLayout");
            }
            if (finderTabLayout2.getSelectedTabPosition() == uVar.f329248e) {
                z16 = true;
            }
        }
        setSelected(z16);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [android.graphics.drawable.RippleDrawable] */
    public final void c(Context context) {
        FinderTabLayout finderTabLayout = this.f329264o;
        int i16 = finderTabLayout.f125072w;
        if (i16 != 0) {
            Drawable drawableA = h0.a.a(context, i16);
            this.f329262m = drawableA;
            if (drawableA != null && drawableA.isStateful()) {
                this.f329262m.setState(getDrawableState());
            }
        } else {
            this.f329262m = null;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(0);
        if (finderTabLayout.f125067r != null) {
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setCornerRadius(1.0E-5f);
            gradientDrawable2.setColor(-1);
            ColorStateList colorStateList = finderTabLayout.f125067r;
            ColorStateList colorStateList2 = new ColorStateList(new int[][]{c0.f329196c, StateSet.NOTHING}, new int[]{c0.a(colorStateList, c0.f329195b), c0.a(colorStateList, c0.f329194a)});
            boolean z16 = finderTabLayout.I;
            if (z16) {
                gradientDrawable = null;
            }
            gradientDrawable = new RippleDrawable(colorStateList2, gradientDrawable, z16 ? null : gradientDrawable2);
        }
        WeakHashMap weakHashMap = o1.f235921a;
        x0.q(this, gradientDrawable);
        finderTabLayout.invalidate();
    }

    public final void d(TextView textView, ImageView imageView) {
        Drawable drawable;
        u uVar = this.f329256d;
        Drawable drawableMutate = (uVar == null || (drawable = uVar.f329245b) == null) ? null : drawable.mutate();
        u uVar2 = this.f329256d;
        CharSequence charSequence = uVar2 != null ? uVar2.f329246c : null;
        if (imageView != null) {
            if (drawableMutate != null) {
                imageView.setImageDrawable(drawableMutate);
                imageView.setVisibility(0);
                setVisibility(0);
            } else {
                imageView.setVisibility(8);
                imageView.setImageDrawable(null);
            }
        }
        boolean z16 = !TextUtils.isEmpty(charSequence);
        if (textView != null) {
            if (z16) {
                textView.setText(charSequence);
                textView.setVisibility(0);
                setVisibility(0);
            } else {
                textView.setVisibility(8);
                textView.setText((CharSequence) null);
            }
        }
        if (imageView != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
            FinderTabLayout finderTabLayout = this.f329264o;
            int iF = (z16 && imageView.getVisibility() == 0) ? finderTabLayout.f(8) : 0;
            if (finderTabLayout.G) {
                if (iF != g4.y.b(marginLayoutParams)) {
                    g4.y.g(marginLayoutParams, iF);
                    marginLayoutParams.bottomMargin = 0;
                    imageView.setLayoutParams(marginLayoutParams);
                    imageView.requestLayout();
                }
            } else if (iF != marginLayoutParams.bottomMargin) {
                marginLayoutParams.bottomMargin = iF;
                g4.y.g(marginLayoutParams, 0);
                imageView.setLayoutParams(marginLayoutParams);
                imageView.requestLayout();
            }
        }
        u uVar3 = this.f329256d;
        a3.a(this, z16 ? null : uVar3 != null ? uVar3.f329247d : null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f329262m;
        boolean state = false;
        if (drawable != null && drawable.isStateful()) {
            state = false | this.f329262m.setState(drawableState);
        }
        if (state) {
            invalidate();
            this.f329264o.invalidate();
        }
    }

    public u getTab() {
        return this.f329256d;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(androidx.appcompat.app.a.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(androidx.appcompat.app.a.class.getName());
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        Layout layout;
        int size = View.MeasureSpec.getSize(i16);
        int mode = View.MeasureSpec.getMode(i16);
        FinderTabLayout finderTabLayout = this.f329264o;
        int tabMaxWidth = finderTabLayout.getTabMaxWidth();
        if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
            i16 = View.MeasureSpec.makeMeasureSpec(finderTabLayout.f125073x, Integer.MIN_VALUE);
        }
        super.onMeasure(i16, i17);
        if (this.f329257e != null) {
            float f16 = finderTabLayout.f125070u;
            int i18 = this.f329263n;
            ImageView imageView = this.f329258f;
            boolean z16 = true;
            if (imageView == null || imageView.getVisibility() != 0) {
                TextView textView = this.f329257e;
                if (textView != null && textView.getLineCount() > 1) {
                    f16 = finderTabLayout.f125071v;
                }
            } else {
                i18 = 1;
            }
            float textSize = this.f329257e.getTextSize();
            int lineCount = this.f329257e.getLineCount();
            int iB = androidx.core.widget.t.b(this.f329257e);
            if (f16 != textSize || (iB >= 0 && i18 != iB)) {
                if (finderTabLayout.F == 1 && f16 > textSize && lineCount == 1 && ((layout = this.f329257e.getLayout()) == null || layout.getLineWidth(0) * (f16 / layout.getPaint().getTextSize()) > (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight())) {
                    z16 = false;
                }
                if (z16) {
                    this.f329257e.setTextSize(0, f16);
                    this.f329257e.setMaxLines(i18);
                    super.onMeasure(i16, i17);
                }
            }
        }
    }

    @Override // android.view.View
    public boolean performClick() {
        boolean zPerformClick = super.performClick();
        if (this.f329256d == null) {
            return zPerformClick;
        }
        if (!zPerformClick) {
            playSoundEffect(0);
        }
        this.f329256d.a();
        return true;
    }

    @Override // android.view.View
    public void setSelected(boolean z16) {
        if (isSelected() != z16) {
        }
        super.setSelected(z16);
        TextView textView = this.f329257e;
        if (textView != null) {
            textView.setSelected(z16);
        }
        ImageView imageView = this.f329258f;
        if (imageView != null) {
            imageView.setSelected(z16);
        }
        View view = this.f329259g;
        if (view != null) {
            view.setSelected(z16);
        }
    }

    public void setTab(u uVar) {
        if (uVar != this.f329256d) {
            this.f329256d = uVar;
            b();
        }
    }
}
