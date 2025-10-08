package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class ActionBarContextView extends b {

    /* renamed from: o, reason: collision with root package name */
    public CharSequence f5157o;

    /* renamed from: p, reason: collision with root package name */
    public CharSequence f5158p;

    /* renamed from: q, reason: collision with root package name */
    public View f5159q;

    /* renamed from: r, reason: collision with root package name */
    public View f5160r;

    /* renamed from: s, reason: collision with root package name */
    public LinearLayout f5161s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f5162t;

    /* renamed from: u, reason: collision with root package name */
    public TextView f5163u;

    /* renamed from: v, reason: collision with root package name */
    public final int f5164v;

    /* renamed from: w, reason: collision with root package name */
    public final int f5165w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f5166x;

    /* renamed from: y, reason: collision with root package name */
    public final int f5167y;

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.f34927a8);
    }

    public void f(k0.b bVar) {
        View view = this.f5159q;
        if (view == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.f5167y, (ViewGroup) this, false);
            this.f5159q = viewInflate;
            addView(viewInflate);
        } else if (view.getParent() == null) {
            addView(this.f5159q);
        }
        this.f5159q.findViewById(R.id.f39221fo).setOnClickListener(new d(this, bVar));
        l0.r rVar = (l0.r) bVar.e();
        q qVar = this.f5373g;
        if (qVar != null) {
            qVar.l();
            i iVar = qVar.B;
            if (iVar != null && iVar.b()) {
                iVar.f294877j.dismiss();
            }
        }
        q qVar2 = new q(getContext());
        this.f5373g = qVar2;
        qVar2.f5533s = true;
        qVar2.f5534t = true;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        rVar.b(this.f5373g, this.f5371e);
        q qVar3 = this.f5373g;
        l0.i0 i0Var = qVar3.f294863n;
        if (i0Var == null) {
            l0.i0 i0Var2 = (l0.i0) qVar3.f294859g.inflate(qVar3.f294861i, (ViewGroup) this, false);
            qVar3.f294863n = i0Var2;
            i0Var2.r(qVar3.f294858f);
            qVar3.e(true);
        }
        l0.i0 i0Var3 = qVar3.f294863n;
        if (i0Var != i0Var3) {
            ((ActionMenuView) i0Var3).setPresenter(qVar3);
        }
        ActionMenuView actionMenuView = (ActionMenuView) i0Var3;
        this.f5372f = actionMenuView;
        WeakHashMap weakHashMap = g4.o1.f235921a;
        g4.x0.q(actionMenuView, null);
        addView(this.f5372f, layoutParams);
    }

    public final void g() {
        if (this.f5161s == null) {
            LayoutInflater.from(getContext()).inflate(R.layout.f43974af, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f5161s = linearLayout;
            this.f5162t = (TextView) linearLayout.findViewById(R.id.f39183ep);
            this.f5163u = (TextView) this.f5161s.findViewById(R.id.f39182eo);
            int i16 = this.f5164v;
            if (i16 != 0) {
                this.f5162t.setTextAppearance(getContext(), i16);
            }
            int i17 = this.f5165w;
            if (i17 != 0) {
                this.f5163u.setTextAppearance(getContext(), i17);
            }
        }
        this.f5162t.setText(this.f5157o);
        this.f5163u.setText(this.f5158p);
        boolean z16 = !TextUtils.isEmpty(this.f5157o);
        boolean z17 = !TextUtils.isEmpty(this.f5158p);
        int i18 = 0;
        this.f5163u.setVisibility(z17 ? 0 : 8);
        LinearLayout linearLayout2 = this.f5161s;
        if (!z16 && !z17) {
            i18 = 8;
        }
        linearLayout2.setVisibility(i18);
        if (this.f5161s.getParent() == null) {
            addView(this.f5161s);
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public int getAnimatedVisibility() {
        return this.f5375i != null ? this.f5370d.f5365b : getVisibility();
    }

    public int getContentHeight() {
        return this.f5374h;
    }

    public CharSequence getSubtitle() {
        return this.f5158p;
    }

    public CharSequence getTitle() {
        return this.f5157o;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q qVar = this.f5373g;
        if (qVar != null) {
            qVar.l();
            i iVar = this.f5373g.B;
            if (iVar == null || !iVar.b()) {
                return;
            }
            iVar.f294877j.dismiss();
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (accessibilityEvent.getEventType() != 32) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            return;
        }
        accessibilityEvent.setSource(this);
        accessibilityEvent.setClassName(getClass().getName());
        accessibilityEvent.setPackageName(getContext().getPackageName());
        accessibilityEvent.setContentDescription(this.f5157o);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        boolean zA = h3.a(this);
        int paddingRight = zA ? (i18 - i16) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i19 - i17) - getPaddingTop()) - getPaddingBottom();
        View view = this.f5159q;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f5159q.getLayoutParams();
            int i26 = zA ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i27 = zA ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int i28 = zA ? paddingRight - i26 : paddingRight + i26;
            int iD = i28 + d(this.f5159q, i28, paddingTop, paddingTop2, zA);
            paddingRight = zA ? iD - i27 : iD + i27;
        }
        int iD2 = paddingRight;
        LinearLayout linearLayout = this.f5161s;
        if (linearLayout != null && this.f5160r == null && linearLayout.getVisibility() != 8) {
            iD2 += d(this.f5161s, iD2, paddingTop, paddingTop2, zA);
        }
        int i29 = iD2;
        View view2 = this.f5160r;
        if (view2 != null) {
            d(view2, i29, paddingTop, paddingTop2, zA);
        }
        int paddingLeft = zA ? getPaddingLeft() : (i18 - i16) - getPaddingRight();
        ActionMenuView actionMenuView = this.f5372f;
        if (actionMenuView != null) {
            d(actionMenuView, paddingLeft, paddingTop, paddingTop2, !zA);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        if (View.MeasureSpec.getMode(i16) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_width=\"match_parent\" (or fill_parent)"));
        }
        if (View.MeasureSpec.getMode(i17) == 0) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_height=\"wrap_content\""));
        }
        int size = View.MeasureSpec.getSize(i16);
        int size2 = this.f5374h;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i17);
        }
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingTop;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.f5159q;
        if (view != null) {
            int iC = c(view, paddingLeft, iMakeMeasureSpec, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f5159q.getLayoutParams();
            paddingLeft = iC - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f5372f;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = c(this.f5372f, paddingLeft, iMakeMeasureSpec, 0);
        }
        LinearLayout linearLayout = this.f5161s;
        if (linearLayout != null && this.f5160r == null) {
            if (this.f5166x) {
                this.f5161s.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.f5161s.getMeasuredWidth();
                boolean z16 = measuredWidth <= paddingLeft;
                if (z16) {
                    paddingLeft -= measuredWidth;
                }
                this.f5161s.setVisibility(z16 ? 0 : 8);
            } else {
                paddingLeft = c(linearLayout, paddingLeft, iMakeMeasureSpec, 0);
            }
        }
        View view2 = this.f5160r;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i18 = layoutParams.width;
            int i19 = i18 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i18 >= 0) {
                paddingLeft = Math.min(i18, paddingLeft);
            }
            int i26 = layoutParams.height;
            int i27 = i26 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i26 >= 0) {
                iMin = Math.min(i26, iMin);
            }
            this.f5160r.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i19), View.MeasureSpec.makeMeasureSpec(iMin, i27));
        }
        if (this.f5374h > 0) {
            setMeasuredDimension(size, size2);
            return;
        }
        int childCount = getChildCount();
        int i28 = 0;
        for (int i29 = 0; i29 < childCount; i29++) {
            int measuredHeight = getChildAt(i29).getMeasuredHeight() + paddingTop;
            if (measuredHeight > i28) {
                i28 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i28);
    }

    @Override // androidx.appcompat.widget.b
    public void setContentHeight(int i16) {
        this.f5374h = i16;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f5160r;
        if (view2 != null) {
            removeView(view2);
        }
        this.f5160r = view;
        if (view != null && (linearLayout = this.f5161s) != null) {
            removeView(linearLayout);
            this.f5161s = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f5158p = charSequence;
        g();
    }

    public void setTitle(CharSequence charSequence) {
        this.f5157o = charSequence;
        g();
    }

    public void setTitleOptional(boolean z16) {
        if (z16 != this.f5166x) {
            requestLayout();
        }
        this.f5166x = z16;
    }

    @Override // androidx.appcompat.widget.b, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i16) {
        super.setVisibility(i16);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet, int i16) {
        int resourceId;
        super(context, attributeSet, i16);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g0.a.f234458d, i16, 0);
        Drawable drawable = (!typedArrayObtainStyledAttributes.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes.getDrawable(0) : h0.a.a(context, resourceId);
        WeakHashMap weakHashMap = g4.o1.f235921a;
        g4.x0.q(this, drawable);
        this.f5164v = typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.f5165w = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        this.f5374h = typedArrayObtainStyledAttributes.getLayoutDimension(3, 0);
        this.f5167y = typedArrayObtainStyledAttributes.getResourceId(2, R.layout.f43978aj);
        typedArrayObtainStyledAttributes.recycle();
    }
}
