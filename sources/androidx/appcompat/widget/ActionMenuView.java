package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.LinearLayoutCompat;

/* loaded from: classes12.dex */
public class ActionMenuView extends LinearLayoutCompat implements l0.q, l0.i0 {
    public l0.f0 A;
    public l0.p B;
    public boolean C;
    public int D;
    public final int E;
    public final int F;
    public u G;

    /* renamed from: v */
    public l0.r f5189v;

    /* renamed from: w */
    public Context f5190w;

    /* renamed from: x */
    public int f5191x;

    /* renamed from: y */
    public boolean f5192y;

    /* renamed from: z */
    public q f5193z;

    public static class LayoutParams extends LinearLayoutCompat.LayoutParams {

        /* renamed from: c */
        public boolean f5194c;

        /* renamed from: d */
        public int f5195d;

        /* renamed from: e */
        public int f5196e;

        /* renamed from: f */
        public boolean f5197f;

        /* renamed from: g */
        public boolean f5198g;

        /* renamed from: h */
        public boolean f5199h;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(LayoutParams layoutParams) {
            super(layoutParams);
            this.f5194c = layoutParams.f5194c;
        }

        public LayoutParams(int i16, int i17) {
            super(i16, i17);
            this.f5194c = false;
        }
    }

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f16 = context.getResources().getDisplayMetrics().density;
        this.E = (int) (56.0f * f16);
        this.F = (int) (f16 * 4.0f);
        this.f5190w = context;
        this.f5191x = 0;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams != null && (layoutParams instanceof LayoutParams);
    }

    @Override // l0.q
    public boolean d(l0.u uVar) {
        return this.f5189v.q(uVar, null, 0);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* renamed from: g */
    public LinearLayoutCompat.LayoutParams generateDefaultLayoutParams() {
        LayoutParams layoutParams = new LayoutParams(-2, -2);
        layoutParams.f5269b = 16;
        return layoutParams;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        LayoutParams layoutParams = new LayoutParams(-2, -2);
        layoutParams.f5269b = 16;
        return layoutParams;
    }

    public Menu getMenu() {
        if (this.f5189v == null) {
            Context context = getContext();
            l0.r rVar = new l0.r(context);
            this.f5189v = rVar;
            rVar.f294949h = new t(this);
            q qVar = new q(context);
            this.f5193z = qVar;
            qVar.f5533s = true;
            qVar.f5534t = true;
            l0.f0 sVar = this.A;
            if (sVar == null) {
                sVar = new s();
            }
            qVar.f294860h = sVar;
            this.f5189v.b(qVar, this.f5190w);
            q qVar2 = this.f5193z;
            qVar2.f294863n = this;
            this.f5189v = qVar2.f294858f;
        }
        return this.f5189v;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        q qVar = this.f5193z;
        m mVar = qVar.f5530p;
        if (mVar != null) {
            return mVar.getDrawable();
        }
        if (qVar.f5532r) {
            return qVar.f5531q;
        }
        return null;
    }

    public int getPopupTheme() {
        return this.f5191x;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* renamed from: h */
    public LinearLayoutCompat.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* renamed from: k */
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams == null) {
            LayoutParams layoutParams2 = new LayoutParams(-2, -2);
            layoutParams2.f5269b = 16;
            return layoutParams2;
        }
        LayoutParams layoutParams3 = layoutParams instanceof LayoutParams ? new LayoutParams((LayoutParams) layoutParams) : new LayoutParams(layoutParams);
        if (layoutParams3.f5269b <= 0) {
            layoutParams3.f5269b = 16;
        }
        return layoutParams3;
    }

    public boolean l(int i16) {
        boolean zC = false;
        if (i16 == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i16 - 1);
        KeyEvent.Callback childAt2 = getChildAt(i16);
        if (i16 < getChildCount() && (childAt instanceof r)) {
            zC = false | ((r) childAt).c();
        }
        return (i16 <= 0 || !(childAt2 instanceof r)) ? zC : zC | ((r) childAt2).d();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        q qVar = this.f5193z;
        if (qVar != null) {
            qVar.e(false);
            if (this.f5193z.m()) {
                this.f5193z.l();
                this.f5193z.o();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q qVar = this.f5193z;
        if (qVar != null) {
            qVar.l();
            i iVar = qVar.B;
            if (iVar == null || !iVar.b()) {
                return;
            }
            iVar.f294877j.dismiss();
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        int width;
        int paddingLeft;
        if (!this.C) {
            super.onLayout(z16, i16, i17, i18, i19);
            return;
        }
        int childCount = getChildCount();
        int i26 = (i19 - i17) / 2;
        int dividerWidth = getDividerWidth();
        int i27 = i18 - i16;
        int paddingRight = (i27 - getPaddingRight()) - getPaddingLeft();
        boolean zA = h3.a(this);
        int i28 = 0;
        int i29 = 0;
        for (int i36 = 0; i36 < childCount; i36++) {
            View childAt = getChildAt(i36);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.f5194c) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (l(i36)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (zA) {
                        paddingLeft = getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i37 = i26 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i37, width, measuredHeight + i37);
                    paddingRight -= measuredWidth;
                    i28 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                    l(i36);
                    i29++;
                }
            }
        }
        if (childCount == 1 && i28 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i38 = (i27 / 2) - (measuredWidth2 / 2);
            int i39 = i26 - (measuredHeight2 / 2);
            childAt2.layout(i38, i39, measuredWidth2 + i38, measuredHeight2 + i39);
            return;
        }
        int i46 = i29 - (i28 ^ 1);
        int iMax = Math.max(0, i46 > 0 ? paddingRight / i46 : 0);
        if (zA) {
            int width2 = getWidth() - getPaddingRight();
            for (int i47 = 0; i47 < childCount; i47++) {
                View childAt3 = getChildAt(i47);
                LayoutParams layoutParams2 = (LayoutParams) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !layoutParams2.f5194c) {
                    int i48 = width2 - ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i49 = i26 - (measuredHeight3 / 2);
                    childAt3.layout(i48 - measuredWidth3, i49, i48, measuredHeight3 + i49);
                    width2 = i48 - ((measuredWidth3 + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i56 = 0; i56 < childCount; i56++) {
            View childAt4 = getChildAt(i56);
            LayoutParams layoutParams3 = (LayoutParams) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !layoutParams3.f5194c) {
                int i57 = paddingLeft2 + ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i58 = i26 - (measuredHeight4 / 2);
                childAt4.layout(i57, i58, i57 + measuredWidth4, measuredHeight4 + i58);
                paddingLeft2 = i57 + measuredWidth4 + ((ViewGroup.MarginLayoutParams) layoutParams3).rightMargin + iMax;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v29 */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public void onMeasure(int i16, int i17) {
        int i18;
        boolean z16;
        boolean z17;
        int i19;
        int i26;
        ?? r46;
        int i27;
        int i28;
        int i29;
        l0.r rVar;
        boolean z18 = this.C;
        boolean z19 = View.MeasureSpec.getMode(i16) == 1073741824;
        this.C = z19;
        if (z18 != z19) {
            this.D = 0;
        }
        int size = View.MeasureSpec.getSize(i16);
        if (this.C && (rVar = this.f5189v) != null && size != this.D) {
            this.D = size;
            rVar.p(true);
        }
        int childCount = getChildCount();
        if (!this.C || childCount <= 0) {
            for (int i36 = 0; i36 < childCount; i36++) {
                LayoutParams layoutParams = (LayoutParams) getChildAt(i36).getLayoutParams();
                ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = 0;
                ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = 0;
            }
            super.onMeasure(i16, i17);
            return;
        }
        int mode = View.MeasureSpec.getMode(i17);
        int size2 = View.MeasureSpec.getSize(i16);
        int size3 = View.MeasureSpec.getSize(i17);
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i17, paddingTop, -2);
        int i37 = size2 - paddingLeft;
        int i38 = this.E;
        int i39 = i37 / i38;
        int i46 = i37 % i38;
        if (i39 == 0) {
            setMeasuredDimension(i37, 0);
            return;
        }
        int i47 = i38 + (i46 / i39);
        int childCount2 = getChildCount();
        int iMax = 0;
        int i48 = 0;
        int iMax2 = 0;
        int i49 = 0;
        boolean z26 = false;
        int i56 = 0;
        long j16 = 0;
        while (true) {
            i18 = this.F;
            if (i49 >= childCount2) {
                break;
            }
            View childAt = getChildAt(i49);
            int i57 = size3;
            int i58 = i37;
            if (childAt.getVisibility() == 8) {
                i27 = mode;
                i28 = paddingTop;
            } else {
                boolean z27 = childAt instanceof ActionMenuItemView;
                int i59 = i48 + 1;
                if (z27) {
                    childAt.setPadding(i18, 0, i18, 0);
                }
                LayoutParams layoutParams2 = (LayoutParams) childAt.getLayoutParams();
                layoutParams2.f5199h = false;
                layoutParams2.f5196e = 0;
                layoutParams2.f5195d = 0;
                layoutParams2.f5197f = false;
                ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = 0;
                ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = 0;
                layoutParams2.f5198g = z27 && ((ActionMenuItemView) childAt).a();
                int i66 = layoutParams2.f5194c ? 1 : i39;
                LayoutParams layoutParams3 = (LayoutParams) childAt.getLayoutParams();
                i27 = mode;
                i28 = paddingTop;
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(childMeasureSpec) - paddingTop, View.MeasureSpec.getMode(childMeasureSpec));
                ActionMenuItemView actionMenuItemView = z27 ? (ActionMenuItemView) childAt : null;
                boolean z28 = actionMenuItemView != null && actionMenuItemView.a();
                if (i66 <= 0 || (z28 && i66 < 2)) {
                    i29 = 0;
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i66 * i47, Integer.MIN_VALUE), iMakeMeasureSpec);
                    int measuredWidth = childAt.getMeasuredWidth();
                    i29 = measuredWidth / i47;
                    if (measuredWidth % i47 != 0) {
                        i29++;
                    }
                    if (z28 && i29 < 2) {
                        i29 = 2;
                    }
                }
                layoutParams3.f5197f = !layoutParams3.f5194c && z28;
                layoutParams3.f5195d = i29;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i47 * i29, 1073741824), iMakeMeasureSpec);
                iMax2 = Math.max(iMax2, i29);
                if (layoutParams2.f5197f) {
                    i56++;
                }
                if (layoutParams2.f5194c) {
                    z26 = true;
                }
                i39 -= i29;
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                if (i29 == 1) {
                    j16 |= 1 << i49;
                }
                i48 = i59;
            }
            i49++;
            size3 = i57;
            i37 = i58;
            paddingTop = i28;
            mode = i27;
        }
        int i67 = mode;
        int i68 = i37;
        int i69 = size3;
        boolean z29 = z26 && i48 == 2;
        boolean z36 = false;
        while (i56 > 0 && i39 > 0) {
            int i76 = Integer.MAX_VALUE;
            int i77 = 0;
            int i78 = 0;
            long j17 = 0;
            while (i78 < childCount2) {
                LayoutParams layoutParams4 = (LayoutParams) getChildAt(i78).getLayoutParams();
                boolean z37 = z36;
                if (layoutParams4.f5197f) {
                    int i79 = layoutParams4.f5195d;
                    if (i79 < i76) {
                        j17 = 1 << i78;
                        i76 = i79;
                        i77 = 1;
                    } else if (i79 == i76) {
                        j17 |= 1 << i78;
                        i77++;
                    }
                }
                i78++;
                z36 = z37;
            }
            z16 = z36;
            j16 |= j17;
            if (i77 > i39) {
                break;
            }
            int i86 = i76 + 1;
            int i87 = 0;
            while (i87 < childCount2) {
                View childAt2 = getChildAt(i87);
                LayoutParams layoutParams5 = (LayoutParams) childAt2.getLayoutParams();
                int i88 = iMax;
                int i89 = iMax2;
                long j18 = 1 << i87;
                if ((j17 & j18) != 0) {
                    if (z29 && layoutParams5.f5198g) {
                        r46 = 1;
                        r46 = 1;
                        if (i39 == 1) {
                            childAt2.setPadding(i18 + i47, 0, i18, 0);
                        }
                    } else {
                        r46 = 1;
                    }
                    layoutParams5.f5195d += r46;
                    layoutParams5.f5199h = r46;
                    i39--;
                } else if (layoutParams5.f5195d == i86) {
                    j16 |= j18;
                }
                i87++;
                iMax = i88;
                iMax2 = i89;
            }
            z36 = true;
        }
        z16 = z36;
        int i96 = iMax;
        int i97 = iMax2;
        boolean z38 = !z26 && i48 == 1;
        if (i39 <= 0 || j16 == 0 || (i39 >= i48 - 1 && !z38 && i97 <= 1)) {
            z17 = z16;
        } else {
            float fBitCount = Long.bitCount(j16);
            if (!z38) {
                if ((j16 & 1) != 0 && !((LayoutParams) getChildAt(0).getLayoutParams()).f5198g) {
                    fBitCount -= 0.5f;
                }
                int i98 = childCount2 - 1;
                if ((j16 & (1 << i98)) != 0 && !((LayoutParams) getChildAt(i98).getLayoutParams()).f5198g) {
                    fBitCount -= 0.5f;
                }
            }
            int i99 = fBitCount > 0.0f ? (int) ((i39 * i47) / fBitCount) : 0;
            boolean z39 = z16;
            for (int i100 = 0; i100 < childCount2; i100++) {
                if ((j16 & (1 << i100)) != 0) {
                    View childAt3 = getChildAt(i100);
                    LayoutParams layoutParams6 = (LayoutParams) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        layoutParams6.f5196e = i99;
                        layoutParams6.f5199h = true;
                        if (i100 == 0 && !layoutParams6.f5198g) {
                            ((ViewGroup.MarginLayoutParams) layoutParams6).leftMargin = (-i99) / 2;
                        }
                        z39 = true;
                    } else {
                        if (layoutParams6.f5194c) {
                            layoutParams6.f5196e = i99;
                            layoutParams6.f5199h = true;
                            ((ViewGroup.MarginLayoutParams) layoutParams6).rightMargin = (-i99) / 2;
                            z39 = true;
                        } else {
                            if (i100 != 0) {
                                ((ViewGroup.MarginLayoutParams) layoutParams6).leftMargin = i99 / 2;
                            }
                            if (i100 != childCount2 - 1) {
                                ((ViewGroup.MarginLayoutParams) layoutParams6).rightMargin = i99 / 2;
                            }
                        }
                    }
                }
            }
            z17 = z39;
        }
        if (z17) {
            for (int i101 = 0; i101 < childCount2; i101++) {
                View childAt4 = getChildAt(i101);
                LayoutParams layoutParams7 = (LayoutParams) childAt4.getLayoutParams();
                if (layoutParams7.f5199h) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((layoutParams7.f5195d * i47) + layoutParams7.f5196e, 1073741824), childMeasureSpec);
                }
            }
        }
        if (i67 != 1073741824) {
            i26 = i68;
            i19 = i96;
        } else {
            i19 = i69;
            i26 = i68;
        }
        setMeasuredDimension(i26, i19);
    }

    @Override // l0.i0
    public void r(l0.r rVar) {
        this.f5189v = rVar;
    }

    public void setExpandedActionViewsExclusive(boolean z16) {
        this.f5193z.f5538x = z16;
    }

    public void setOnMenuItemClickListener(u uVar) {
        this.G = uVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        q qVar = this.f5193z;
        m mVar = qVar.f5530p;
        if (mVar != null) {
            mVar.setImageDrawable(drawable);
        } else {
            qVar.f5532r = true;
            qVar.f5531q = drawable;
        }
    }

    public void setOverflowReserved(boolean z16) {
        this.f5192y = z16;
    }

    public void setPopupTheme(int i16) {
        if (this.f5191x != i16) {
            this.f5191x = i16;
            if (i16 == 0) {
                this.f5190w = getContext();
            } else {
                this.f5190w = new ContextThemeWrapper(getContext(), i16);
            }
        }
    }

    public void setPresenter(q qVar) {
        this.f5193z = qVar;
        qVar.f294863n = this;
        this.f5189v = qVar.f294858f;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }
}
