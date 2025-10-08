package ea;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.Layout;
import android.text.TextUtils;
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
import androidx.core.widget.t;
import com.google.android.material.tabs.TabLayout;
import g4.f1;
import g4.o1;
import g4.q0;
import g4.x0;
import g4.y;
import g4.y0;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class k extends LinearLayout {

    /* renamed from: p */
    public static final /* synthetic */ int f219946p = 0;

    /* renamed from: d */
    public i f219947d;

    /* renamed from: e */
    public TextView f219948e;

    /* renamed from: f */
    public ImageView f219949f;

    /* renamed from: g */
    public View f219950g;

    /* renamed from: h */
    public TextView f219951h;

    /* renamed from: i */
    public ImageView f219952i;

    /* renamed from: m */
    public Drawable f219953m;

    /* renamed from: n */
    public int f219954n;

    /* renamed from: o */
    public final /* synthetic */ TabLayout f219955o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(TabLayout tabLayout, Context context) {
        super(context);
        this.f219955o = tabLayout;
        this.f219954n = 2;
        b(context);
        int i16 = tabLayout.f26176h;
        WeakHashMap weakHashMap = o1.f235921a;
        y0.k(this, i16, tabLayout.f26177i, tabLayout.f26178m, tabLayout.f26179n);
        setGravity(17);
        setOrientation(!tabLayout.G ? 1 : 0);
        setClickable(true);
        f1.d(this, q0.b(getContext(), 1002));
    }

    public final void a() {
        Drawable drawable;
        i iVar = this.f219947d;
        Drawable drawableMutate = null;
        View view = iVar != null ? iVar.f219940f : null;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent != this) {
                if (parent != null) {
                    ((ViewGroup) parent).removeView(view);
                }
                addView(view);
            }
            this.f219950g = view;
            TextView textView = this.f219948e;
            if (textView != null) {
                textView.setVisibility(8);
            }
            ImageView imageView = this.f219949f;
            if (imageView != null) {
                imageView.setVisibility(8);
                this.f219949f.setImageDrawable(null);
            }
            TextView textView2 = (TextView) view.findViewById(R.id.text1);
            this.f219951h = textView2;
            if (textView2 != null) {
                this.f219954n = t.b(textView2);
            }
            this.f219952i = (ImageView) view.findViewById(R.id.icon);
        } else {
            View view2 = this.f219950g;
            if (view2 != null) {
                removeView(view2);
                this.f219950g = null;
            }
            this.f219951h = null;
            this.f219952i = null;
        }
        boolean z16 = false;
        if (this.f219950g == null) {
            if (this.f219949f == null) {
                ImageView imageView2 = (ImageView) LayoutInflater.from(getContext()).inflate(com.tencent.mm.R.layout.a3t, (ViewGroup) this, false);
                addView(imageView2, 0);
                this.f219949f = imageView2;
            }
            if (iVar != null && (drawable = iVar.f219936b) != null) {
                drawableMutate = drawable.mutate();
            }
            TabLayout tabLayout = this.f219955o;
            if (drawableMutate != null) {
                y3.b.h(drawableMutate, tabLayout.f26182q);
                PorterDuff.Mode mode = tabLayout.f26185t;
                if (mode != null) {
                    y3.b.i(drawableMutate, mode);
                }
            }
            if (this.f219948e == null) {
                TextView textView3 = (TextView) LayoutInflater.from(getContext()).inflate(com.tencent.mm.R.layout.a3u, (ViewGroup) this, false);
                addView(textView3);
                this.f219948e = textView3;
                this.f219954n = t.b(textView3);
            }
            this.f219948e.setTextAppearance(tabLayout.f26180o);
            ColorStateList colorStateList = tabLayout.f26181p;
            if (colorStateList != null) {
                this.f219948e.setTextColor(colorStateList);
            }
            c(this.f219948e, this.f219949f);
        } else {
            TextView textView4 = this.f219951h;
            if (textView4 != null || this.f219952i != null) {
                c(textView4, this.f219952i);
            }
        }
        if (iVar != null && !TextUtils.isEmpty(iVar.f219938d)) {
            setContentDescription(iVar.f219938d);
        }
        if (iVar != null && iVar.a()) {
            z16 = true;
        }
        setSelected(z16);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [android.graphics.drawable.RippleDrawable] */
    public final void b(Context context) {
        TabLayout tabLayout = this.f219955o;
        int i16 = tabLayout.f26188w;
        if (i16 != 0) {
            Drawable drawableA = h0.a.a(context, i16);
            this.f219953m = drawableA;
            if (drawableA != null && drawableA.isStateful()) {
                this.f219953m.setState(getDrawableState());
            }
        } else {
            this.f219953m = null;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(0);
        if (tabLayout.f26183r != null) {
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setCornerRadius(1.0E-5f);
            gradientDrawable2.setColor(-1);
            ColorStateList colorStateListA = z9.a.a(tabLayout.f26183r);
            boolean z16 = tabLayout.I;
            if (z16) {
                gradientDrawable = null;
            }
            gradientDrawable = new RippleDrawable(colorStateListA, gradientDrawable, z16 ? null : gradientDrawable2);
        }
        WeakHashMap weakHashMap = o1.f235921a;
        x0.q(this, gradientDrawable);
        tabLayout.invalidate();
    }

    public final void c(TextView textView, ImageView imageView) {
        Drawable drawable;
        i iVar = this.f219947d;
        Drawable drawableMutate = (iVar == null || (drawable = iVar.f219936b) == null) ? null : drawable.mutate();
        i iVar2 = this.f219947d;
        CharSequence charSequence = iVar2 != null ? iVar2.f219937c : null;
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
            TabLayout tabLayout = this.f219955o;
            int i16 = (z16 && imageView.getVisibility() == 0) ? tabLayout.i(8) : 0;
            if (tabLayout.G) {
                if (i16 != y.b(marginLayoutParams)) {
                    y.g(marginLayoutParams, i16);
                    marginLayoutParams.bottomMargin = 0;
                    imageView.setLayoutParams(marginLayoutParams);
                    imageView.requestLayout();
                }
            } else if (i16 != marginLayoutParams.bottomMargin) {
                marginLayoutParams.bottomMargin = i16;
                y.g(marginLayoutParams, 0);
                imageView.setLayoutParams(marginLayoutParams);
                imageView.requestLayout();
            }
        }
        i iVar3 = this.f219947d;
        a3.a(this, z16 ? null : iVar3 != null ? iVar3.f219938d : null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f219953m;
        boolean state = false;
        if (drawable != null && drawable.isStateful()) {
            state = false | this.f219953m.setState(drawableState);
        }
        if (state) {
            invalidate();
            this.f219955o.invalidate();
        }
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
        TabLayout tabLayout = this.f219955o;
        int tabMaxWidth = tabLayout.getTabMaxWidth();
        if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
            i16 = View.MeasureSpec.makeMeasureSpec(tabLayout.f26189x, Integer.MIN_VALUE);
        }
        super.onMeasure(i16, i17);
        if (this.f219948e != null) {
            float f16 = tabLayout.f26186u;
            int i18 = this.f219954n;
            ImageView imageView = this.f219949f;
            boolean z16 = true;
            if (imageView == null || imageView.getVisibility() != 0) {
                TextView textView = this.f219948e;
                if (textView != null && textView.getLineCount() > 1) {
                    f16 = tabLayout.f26187v;
                }
            } else {
                i18 = 1;
            }
            float textSize = this.f219948e.getTextSize();
            int lineCount = this.f219948e.getLineCount();
            int iB = t.b(this.f219948e);
            if (f16 != textSize || (iB >= 0 && i18 != iB)) {
                if (tabLayout.F == 1 && f16 > textSize && lineCount == 1 && ((layout = this.f219948e.getLayout()) == null || layout.getLineWidth(0) * (f16 / layout.getPaint().getTextSize()) > (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight())) {
                    z16 = false;
                }
                if (z16) {
                    this.f219948e.setTextSize(0, f16);
                    this.f219948e.setMaxLines(i18);
                    super.onMeasure(i16, i17);
                }
            }
        }
    }

    @Override // android.view.View
    public boolean performClick() {
        boolean zPerformClick = super.performClick();
        if (this.f219947d == null) {
            return zPerformClick;
        }
        if (!zPerformClick) {
            playSoundEffect(0);
        }
        this.f219947d.b();
        return true;
    }

    @Override // android.view.View
    public void setSelected(boolean z16) {
        if (isSelected() != z16) {
        }
        super.setSelected(z16);
        TextView textView = this.f219948e;
        if (textView != null) {
            textView.setSelected(z16);
        }
        ImageView imageView = this.f219949f;
        if (imageView != null) {
            imageView.setSelected(z16);
        }
        View view = this.f219950g;
        if (view != null) {
            view.setSelected(z16);
        }
    }
}
