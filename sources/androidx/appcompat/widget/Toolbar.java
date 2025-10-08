package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar$LayoutParams;
import androidx.customview.view.AbsSavedState;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class Toolbar extends ViewGroup {
    public int A;
    public int B;
    public final int C;
    public CharSequence D;
    public CharSequence E;
    public int F;
    public int G;
    public boolean H;
    public boolean I;

    /* renamed from: J */
    public final ArrayList f5336J;
    public final ArrayList K;
    public final int[] L;
    public v2 M;
    public final u N;
    public z2 P;
    public q Q;
    public u2 R;
    public l0.f0 S;
    public l0.p T;
    public boolean U;
    public final Runnable V;

    /* renamed from: d */
    public ActionMenuView f5337d;

    /* renamed from: e */
    public TextView f5338e;

    /* renamed from: f */
    public TextView f5339f;

    /* renamed from: g */
    public ImageButton f5340g;

    /* renamed from: h */
    public ImageView f5341h;

    /* renamed from: i */
    public final Drawable f5342i;

    /* renamed from: m */
    public final CharSequence f5343m;

    /* renamed from: n */
    public ImageButton f5344n;

    /* renamed from: o */
    public View f5345o;

    /* renamed from: p */
    public Context f5346p;

    /* renamed from: q */
    public int f5347q;

    /* renamed from: r */
    public int f5348r;

    /* renamed from: s */
    public int f5349s;

    /* renamed from: t */
    public final int f5350t;

    /* renamed from: u */
    public final int f5351u;

    /* renamed from: v */
    public int f5352v;

    /* renamed from: w */
    public int f5353w;

    /* renamed from: x */
    public int f5354x;

    /* renamed from: y */
    public int f5355y;

    /* renamed from: z */
    public q1 f5356z;

    /* loaded from: classes11.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new w2();

        /* renamed from: f */
        public int f5358f;

        /* renamed from: g */
        public boolean f5359g;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f5358f = parcel.readInt();
            this.f5359g = parcel.readInt() != 0;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeParcelable(this.f6787d, i16);
            parcel.writeInt(this.f5358f);
            parcel.writeInt(this.f5359g ? 1 : 0);
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.kn);
    }

    private MenuInflater getMenuInflater() {
        return new k0.j(getContext());
    }

    public final void a(List list, int i16) {
        WeakHashMap weakHashMap = g4.o1.f235921a;
        boolean z16 = g4.y0.d(this) == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i16, g4.y0.d(this));
        list.clear();
        if (!z16) {
            for (int i17 = 0; i17 < childCount; i17++) {
                View childAt = getChildAt(i17);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.f5357b == 0 && p(childAt)) {
                    int i18 = layoutParams.f4922a;
                    WeakHashMap weakHashMap2 = g4.o1.f235921a;
                    int iD = g4.y0.d(this);
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(i18, iD) & 7;
                    if (absoluteGravity2 != 1 && absoluteGravity2 != 3 && absoluteGravity2 != 5) {
                        absoluteGravity2 = iD == 1 ? 5 : 3;
                    }
                    if (absoluteGravity2 == absoluteGravity) {
                        list.add(childAt);
                    }
                }
            }
            return;
        }
        for (int i19 = childCount - 1; i19 >= 0; i19--) {
            View childAt2 = getChildAt(i19);
            LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
            if (layoutParams2.f5357b == 0 && p(childAt2)) {
                int i26 = layoutParams2.f4922a;
                WeakHashMap weakHashMap3 = g4.o1.f235921a;
                int iD2 = g4.y0.d(this);
                int absoluteGravity3 = Gravity.getAbsoluteGravity(i26, iD2) & 7;
                if (absoluteGravity3 != 1 && absoluteGravity3 != 3 && absoluteGravity3 != 5) {
                    absoluteGravity3 = iD2 == 1 ? 5 : 3;
                }
                if (absoluteGravity3 == absoluteGravity) {
                    list.add(childAt2);
                }
            }
        }
    }

    public final void b(View view, boolean z16) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        LayoutParams layoutParamsGenerateDefaultLayoutParams = layoutParams == null ? generateDefaultLayoutParams() : !checkLayoutParams(layoutParams) ? generateLayoutParams(layoutParams) : (LayoutParams) layoutParams;
        layoutParamsGenerateDefaultLayoutParams.f5357b = 1;
        if (!z16 || this.f5345o == null) {
            addView(view, layoutParamsGenerateDefaultLayoutParams);
        } else {
            view.setLayoutParams(layoutParamsGenerateDefaultLayoutParams);
            this.K.add(view);
        }
    }

    public final void c() {
        d();
        ActionMenuView actionMenuView = this.f5337d;
        if (actionMenuView.f5189v == null) {
            l0.r rVar = (l0.r) actionMenuView.getMenu();
            if (this.R == null) {
                this.R = new u2(this);
            }
            this.f5337d.setExpandedActionViewsExclusive(true);
            rVar.b(this.R, this.f5346p);
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof LayoutParams);
    }

    public final void d() {
        if (this.f5337d == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext(), null);
            this.f5337d = actionMenuView;
            actionMenuView.setPopupTheme(this.f5347q);
            this.f5337d.setOnMenuItemClickListener(this.N);
            ActionMenuView actionMenuView2 = this.f5337d;
            l0.f0 f0Var = this.S;
            l0.p pVar = this.T;
            actionMenuView2.A = f0Var;
            actionMenuView2.B = pVar;
            LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            layoutParamsGenerateDefaultLayoutParams.f4922a = (this.f5350t & 112) | 8388613;
            this.f5337d.setLayoutParams(layoutParamsGenerateDefaultLayoutParams);
            b(this.f5337d, false);
        }
    }

    public final void e() {
        if (this.f5340g == null) {
            this.f5340g = new AppCompatImageButton(getContext(), null, R.attr.km);
            LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            layoutParamsGenerateDefaultLayoutParams.f4922a = (this.f5350t & 112) | 8388611;
            this.f5340g.setLayoutParams(layoutParamsGenerateDefaultLayoutParams);
        }
    }

    @Override // android.view.ViewGroup
    /* renamed from: f */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* renamed from: g */
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams ? new LayoutParams((LayoutParams) layoutParams) : layoutParams instanceof ActionBar$LayoutParams ? new LayoutParams((ActionBar$LayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    public int getContentInsetEnd() {
        q1 q1Var = this.f5356z;
        if (q1Var != null) {
            return q1Var.f5549g ? q1Var.f5543a : q1Var.f5544b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i16 = this.B;
        return i16 != Integer.MIN_VALUE ? i16 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        q1 q1Var = this.f5356z;
        if (q1Var != null) {
            return q1Var.f5543a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        q1 q1Var = this.f5356z;
        if (q1Var != null) {
            return q1Var.f5544b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        q1 q1Var = this.f5356z;
        if (q1Var != null) {
            return q1Var.f5549g ? q1Var.f5544b : q1Var.f5543a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i16 = this.A;
        return i16 != Integer.MIN_VALUE ? i16 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        l0.r rVar;
        ActionMenuView actionMenuView = this.f5337d;
        return actionMenuView != null && (rVar = actionMenuView.f5189v) != null && rVar.hasVisibleItems() ? Math.max(getContentInsetEnd(), Math.max(this.B, 0)) : getContentInsetEnd();
    }

    public int getCurrentContentInsetLeft() {
        WeakHashMap weakHashMap = g4.o1.f235921a;
        return g4.y0.d(this) == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        WeakHashMap weakHashMap = g4.o1.f235921a;
        return g4.y0.d(this) == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.A, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        ImageView imageView = this.f5341h;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        ImageView imageView = this.f5341h;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        c();
        return this.f5337d.getMenu();
    }

    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.f5340g;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.f5340g;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public q getOuterActionMenuPresenter() {
        return this.Q;
    }

    public Drawable getOverflowIcon() {
        c();
        return this.f5337d.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.f5346p;
    }

    public int getPopupTheme() {
        return this.f5347q;
    }

    public CharSequence getSubtitle() {
        return this.E;
    }

    public CharSequence getTitle() {
        return this.D;
    }

    public int getTitleMarginBottom() {
        return this.f5355y;
    }

    public int getTitleMarginEnd() {
        return this.f5353w;
    }

    public int getTitleMarginStart() {
        return this.f5352v;
    }

    public int getTitleMarginTop() {
        return this.f5354x;
    }

    public x0 getWrapper() {
        if (this.P == null) {
            this.P = new z2(this, true);
        }
        return this.P;
    }

    public final int h(View view, int i16) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i17 = i16 > 0 ? (measuredHeight - i16) / 2 : 0;
        int i18 = layoutParams.f4922a & 112;
        if (i18 != 16 && i18 != 48 && i18 != 80) {
            i18 = this.C & 112;
        }
        if (i18 == 48) {
            return getPaddingTop() - i17;
        }
        if (i18 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) - i17;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i19 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
        if (iMax < i19) {
            iMax = i19;
        } else {
            int i26 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i27 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            if (i26 < i27) {
                iMax = Math.max(0, iMax - (i27 - i26));
            }
        }
        return paddingTop + iMax;
    }

    public final int i(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return g4.y.c(marginLayoutParams) + g4.y.b(marginLayoutParams);
    }

    public final int j(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public final boolean k(View view) {
        return view.getParent() == this || this.K.contains(view);
    }

    public final int l(View view, int i16, int[] iArr, int i17) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i18 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin - iArr[0];
        int iMax = i16 + Math.max(0, i18);
        iArr[0] = Math.max(0, -i18);
        int iH = h(view, i17);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iH, iMax + measuredWidth, view.getMeasuredHeight() + iH);
        return iMax + measuredWidth + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
    }

    public final int m(View view, int i16, int[] iArr, int i17) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i18 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin - iArr[1];
        int iMax = i16 - Math.max(0, i18);
        iArr[1] = Math.max(0, -i18);
        int iH = h(view, i17);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iH, iMax, view.getMeasuredHeight() + iH);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin);
    }

    public final int n(View view, int i16, int i17, int i18, int i19, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i26 = marginLayoutParams.leftMargin - iArr[0];
        int i27 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i26) + Math.max(0, i27);
        iArr[0] = Math.max(0, -i26);
        iArr[1] = Math.max(0, -i27);
        view.measure(ViewGroup.getChildMeasureSpec(i16, getPaddingLeft() + getPaddingRight() + iMax + i17, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i18, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i19, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    public final void o(View view, int i16, int i17, int i18, int i19, int i26) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i16, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i17, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i18, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i19, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i26 >= 0) {
            if (mode != 0) {
                i26 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i26);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i26, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.V);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.I = false;
        }
        if (!this.I) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.I = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.I = false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:146:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x029f A[LOOP:0: B:231:0x029d->B:232:0x029f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x02bb A[LOOP:1: B:234:0x02b9->B:235:0x02bb, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:238:0x02d9 A[LOOP:2: B:237:0x02d7->B:238:0x02d9, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:242:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0327 A[LOOP:3: B:246:0x0325->B:247:0x0327, LOOP_END] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onLayout(boolean r20, int r21, int r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 824
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.Toolbar.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        int measuredWidth;
        int iMax;
        int iCombineMeasuredStates;
        int measuredWidth2;
        int measuredHeight;
        int iCombineMeasuredStates2;
        int iMax2;
        boolean zA = h3.a(this);
        boolean z16 = true;
        int i18 = !zA ? 1 : 0;
        if (p(this.f5340g)) {
            o(this.f5340g, i16, 0, i17, 0, this.f5351u);
            measuredWidth = this.f5340g.getMeasuredWidth() + i(this.f5340g);
            iMax = Math.max(0, this.f5340g.getMeasuredHeight() + j(this.f5340g));
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.f5340g.getMeasuredState());
        } else {
            measuredWidth = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (p(this.f5344n)) {
            o(this.f5344n, i16, 0, i17, 0, this.f5351u);
            measuredWidth = this.f5344n.getMeasuredWidth() + i(this.f5344n);
            iMax = Math.max(iMax, this.f5344n.getMeasuredHeight() + j(this.f5344n));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f5344n.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = 0 + Math.max(currentContentInsetStart, measuredWidth);
        int iMax4 = Math.max(0, currentContentInsetStart - measuredWidth);
        int[] iArr = this.L;
        iArr[zA ? 1 : 0] = iMax4;
        if (p(this.f5337d)) {
            o(this.f5337d, i16, iMax3, i17, 0, this.f5351u);
            measuredWidth2 = this.f5337d.getMeasuredWidth() + i(this.f5337d);
            iMax = Math.max(iMax, this.f5337d.getMeasuredHeight() + j(this.f5337d));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f5337d.getMeasuredState());
        } else {
            measuredWidth2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax5 = iMax3 + Math.max(currentContentInsetEnd, measuredWidth2);
        iArr[i18] = Math.max(0, currentContentInsetEnd - measuredWidth2);
        if (p(this.f5345o)) {
            iMax5 += n(this.f5345o, i16, iMax5, i17, 0, iArr);
            iMax = Math.max(iMax, this.f5345o.getMeasuredHeight() + j(this.f5345o));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f5345o.getMeasuredState());
        }
        if (p(this.f5341h)) {
            iMax5 += n(this.f5341h, i16, iMax5, i17, 0, iArr);
            iMax = Math.max(iMax, this.f5341h.getMeasuredHeight() + j(this.f5341h));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f5341h.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i19 = 0; i19 < childCount; i19++) {
            View childAt = getChildAt(i19);
            if (((LayoutParams) childAt.getLayoutParams()).f5357b == 0 && p(childAt)) {
                iMax5 += n(childAt, i16, iMax5, i17, 0, iArr);
                iMax = Math.max(iMax, childAt.getMeasuredHeight() + j(childAt));
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
            }
        }
        int i26 = this.f5354x + this.f5355y;
        int i27 = this.f5352v + this.f5353w;
        if (p(this.f5338e)) {
            n(this.f5338e, i16, iMax5 + i27, i17, i26, iArr);
            int measuredWidth3 = this.f5338e.getMeasuredWidth() + i(this.f5338e);
            measuredHeight = this.f5338e.getMeasuredHeight() + j(this.f5338e);
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f5338e.getMeasuredState());
            iMax2 = measuredWidth3;
        } else {
            measuredHeight = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
        }
        if (p(this.f5339f)) {
            iMax2 = Math.max(iMax2, n(this.f5339f, i16, iMax5 + i27, i17, measuredHeight + i26, iArr));
            measuredHeight += this.f5339f.getMeasuredHeight() + j(this.f5339f);
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.f5339f.getMeasuredState());
        }
        int iMax6 = Math.max(iMax, measuredHeight);
        int paddingLeft = iMax5 + iMax2 + getPaddingLeft() + getPaddingRight();
        int paddingTop = iMax6 + getPaddingTop() + getPaddingBottom();
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i16, (-16777216) & iCombineMeasuredStates2);
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i17, iCombineMeasuredStates2 << 16);
        if (!this.U) {
            z16 = false;
            break;
        }
        int childCount2 = getChildCount();
        for (int i28 = 0; i28 < childCount2; i28++) {
            View childAt2 = getChildAt(i28);
            if (p(childAt2) && childAt2.getMeasuredWidth() > 0 && childAt2.getMeasuredHeight() > 0) {
                z16 = false;
                break;
            }
        }
        setMeasuredDimension(iResolveSizeAndState, z16 ? 0 : iResolveSizeAndState2);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.f6787d);
        ActionMenuView actionMenuView = this.f5337d;
        l0.r rVar = actionMenuView != null ? actionMenuView.f5189v : null;
        int i16 = savedState.f5358f;
        if (i16 != 0 && this.R != null && rVar != null && (menuItemFindItem = rVar.findItem(i16)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (savedState.f5359g) {
            Runnable runnable = this.V;
            removeCallbacks(runnable);
            post(runnable);
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i16) {
        super.onRtlPropertiesChanged(i16);
        if (this.f5356z == null) {
            this.f5356z = new q1();
        }
        q1 q1Var = this.f5356z;
        boolean z16 = i16 == 1;
        if (z16 == q1Var.f5549g) {
            return;
        }
        q1Var.f5549g = z16;
        if (!q1Var.f5550h) {
            q1Var.f5543a = q1Var.f5547e;
            q1Var.f5544b = q1Var.f5548f;
            return;
        }
        if (z16) {
            int i17 = q1Var.f5546d;
            if (i17 == Integer.MIN_VALUE) {
                i17 = q1Var.f5547e;
            }
            q1Var.f5543a = i17;
            int i18 = q1Var.f5545c;
            if (i18 == Integer.MIN_VALUE) {
                i18 = q1Var.f5548f;
            }
            q1Var.f5544b = i18;
            return;
        }
        int i19 = q1Var.f5545c;
        if (i19 == Integer.MIN_VALUE) {
            i19 = q1Var.f5547e;
        }
        q1Var.f5543a = i19;
        int i26 = q1Var.f5546d;
        if (i26 == Integer.MIN_VALUE) {
            i26 = q1Var.f5548f;
        }
        q1Var.f5544b = i26;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        l0.u uVar;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        u2 u2Var = this.R;
        if (u2Var != null && (uVar = u2Var.f5588e) != null) {
            savedState.f5358f = uVar.f294969d;
        }
        ActionMenuView actionMenuView = this.f5337d;
        boolean z16 = false;
        if (actionMenuView != null) {
            q qVar = actionMenuView.f5193z;
            if (qVar != null && qVar.m()) {
                z16 = true;
            }
        }
        savedState.f5359g = z16;
        return savedState;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.H = false;
        }
        if (!this.H) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.H = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.H = false;
        }
        return true;
    }

    public final boolean p(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    public void setCollapsible(boolean z16) {
        this.U = z16;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i16) {
        if (i16 < 0) {
            i16 = Integer.MIN_VALUE;
        }
        if (i16 != this.B) {
            this.B = i16;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i16) {
        if (i16 < 0) {
            i16 = Integer.MIN_VALUE;
        }
        if (i16 != this.A) {
            this.A = i16;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i16) {
        setLogo(h0.a.a(getContext(), i16));
    }

    public void setLogoDescription(int i16) {
        setLogoDescription(getContext().getText(i16));
    }

    public void setNavigationContentDescription(int i16) {
        setNavigationContentDescription(i16 != 0 ? getContext().getText(i16) : null);
    }

    public void setNavigationIcon(int i16) {
        setNavigationIcon(h0.a.a(getContext(), i16));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        e();
        this.f5340g.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(v2 v2Var) {
        this.M = v2Var;
    }

    public void setOverflowIcon(Drawable drawable) {
        c();
        this.f5337d.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i16) {
        if (this.f5347q != i16) {
            this.f5347q = i16;
            if (i16 == 0) {
                this.f5346p = getContext();
            } else {
                this.f5346p = new ContextThemeWrapper(getContext(), i16);
            }
        }
    }

    public void setSubtitle(int i16) {
        setSubtitle(getContext().getText(i16));
    }

    public void setSubtitleTextColor(int i16) {
        this.G = i16;
        TextView textView = this.f5339f;
        if (textView != null) {
            textView.setTextColor(i16);
        }
    }

    public void setTitle(int i16) {
        setTitle(getContext().getText(i16));
    }

    public void setTitleMarginBottom(int i16) {
        this.f5355y = i16;
        requestLayout();
    }

    public void setTitleMarginEnd(int i16) {
        this.f5353w = i16;
        requestLayout();
    }

    public void setTitleMarginStart(int i16) {
        this.f5352v = i16;
        requestLayout();
    }

    public void setTitleMarginTop(int i16) {
        this.f5354x = i16;
        requestLayout();
    }

    public void setTitleTextColor(int i16) {
        this.F = i16;
        TextView textView = this.f5338e;
        if (textView != null) {
            textView.setTextColor(i16);
        }
    }

    public static class LayoutParams extends ActionBar$LayoutParams {

        /* renamed from: b */
        public int f5357b;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f5357b = 0;
        }

        public LayoutParams(int i16, int i17) {
            super(i16, i17);
            this.f5357b = 0;
            this.f4922a = 8388627;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ActionBar$LayoutParams) layoutParams);
            this.f5357b = 0;
            this.f5357b = layoutParams.f5357b;
        }

        public LayoutParams(ActionBar$LayoutParams actionBar$LayoutParams) {
            super(actionBar$LayoutParams);
            this.f5357b = 0;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f5357b = 0;
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f5357b = 0;
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.C = 8388627;
        this.f5336J = new ArrayList();
        this.K = new ArrayList();
        this.L = new int[2];
        this.N = new r2(this);
        this.V = new s2(this);
        q2 q2VarL = q2.l(getContext(), attributeSet, g0.a.f234480z, i16, 0);
        this.f5348r = q2VarL.i(27, 0);
        this.f5349s = q2VarL.i(18, 0);
        TypedArray typedArray = q2VarL.f5552b;
        this.C = typedArray.getInteger(0, 8388627);
        this.f5350t = typedArray.getInteger(2, 48);
        int iC = q2VarL.c(21, 0);
        iC = q2VarL.k(26) ? q2VarL.c(26, iC) : iC;
        this.f5355y = iC;
        this.f5354x = iC;
        this.f5353w = iC;
        this.f5352v = iC;
        int iC2 = q2VarL.c(24, -1);
        if (iC2 >= 0) {
            this.f5352v = iC2;
        }
        int iC3 = q2VarL.c(23, -1);
        if (iC3 >= 0) {
            this.f5353w = iC3;
        }
        int iC4 = q2VarL.c(25, -1);
        if (iC4 >= 0) {
            this.f5354x = iC4;
        }
        int iC5 = q2VarL.c(22, -1);
        if (iC5 >= 0) {
            this.f5355y = iC5;
        }
        this.f5351u = q2VarL.d(13, -1);
        int iC6 = q2VarL.c(9, Integer.MIN_VALUE);
        int iC7 = q2VarL.c(5, Integer.MIN_VALUE);
        int iD = q2VarL.d(7, 0);
        int iD2 = q2VarL.d(8, 0);
        if (this.f5356z == null) {
            this.f5356z = new q1();
        }
        q1 q1Var = this.f5356z;
        q1Var.f5550h = false;
        if (iD != Integer.MIN_VALUE) {
            q1Var.f5547e = iD;
            q1Var.f5543a = iD;
        }
        if (iD2 != Integer.MIN_VALUE) {
            q1Var.f5548f = iD2;
            q1Var.f5544b = iD2;
        }
        if (iC6 != Integer.MIN_VALUE || iC7 != Integer.MIN_VALUE) {
            q1Var.a(iC6, iC7);
        }
        this.A = q2VarL.c(10, Integer.MIN_VALUE);
        this.B = q2VarL.c(6, Integer.MIN_VALUE);
        this.f5342i = q2VarL.e(4);
        this.f5343m = q2VarL.j(3);
        CharSequence charSequenceJ = q2VarL.j(20);
        if (!TextUtils.isEmpty(charSequenceJ)) {
            setTitle(charSequenceJ);
        }
        CharSequence charSequenceJ2 = q2VarL.j(17);
        if (!TextUtils.isEmpty(charSequenceJ2)) {
            setSubtitle(charSequenceJ2);
        }
        this.f5346p = getContext();
        setPopupTheme(q2VarL.i(16, 0));
        Drawable drawableE = q2VarL.e(15);
        if (drawableE != null) {
            setNavigationIcon(drawableE);
        }
        CharSequence charSequenceJ3 = q2VarL.j(14);
        if (!TextUtils.isEmpty(charSequenceJ3)) {
            setNavigationContentDescription(charSequenceJ3);
        }
        Drawable drawableE2 = q2VarL.e(11);
        if (drawableE2 != null) {
            setLogo(drawableE2);
        }
        CharSequence charSequenceJ4 = q2VarL.j(12);
        if (!TextUtils.isEmpty(charSequenceJ4)) {
            setLogoDescription(charSequenceJ4);
        }
        if (q2VarL.k(28)) {
            setTitleTextColor(typedArray.getColor(28, -1));
        }
        if (q2VarL.k(19)) {
            setSubtitleTextColor(typedArray.getColor(19, -1));
        }
        q2VarL.m();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            if (this.f5341h == null) {
                this.f5341h = new AppCompatImageView(getContext(), null);
            }
            if (!k(this.f5341h)) {
                b(this.f5341h, true);
            }
        } else {
            ImageView imageView = this.f5341h;
            if (imageView != null && k(imageView)) {
                removeView(this.f5341h);
                this.K.remove(this.f5341h);
            }
        }
        ImageView imageView2 = this.f5341h;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.f5341h == null) {
            this.f5341h = new AppCompatImageView(getContext(), null);
        }
        ImageView imageView = this.f5341h;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            e();
        }
        ImageButton imageButton = this.f5340g;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            e();
            if (!k(this.f5340g)) {
                b(this.f5340g, true);
            }
        } else {
            ImageButton imageButton = this.f5340g;
            if (imageButton != null && k(imageButton)) {
                removeView(this.f5340g);
                this.K.remove(this.f5340g);
            }
        }
        ImageButton imageButton2 = this.f5340g;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f5339f;
            if (textView != null && k(textView)) {
                removeView(this.f5339f);
                this.K.remove(this.f5339f);
            }
        } else {
            if (this.f5339f == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView = new AppCompatTextView(context, null);
                this.f5339f = appCompatTextView;
                appCompatTextView.setSingleLine();
                this.f5339f.setEllipsize(TextUtils.TruncateAt.END);
                int i16 = this.f5349s;
                if (i16 != 0) {
                    this.f5339f.setTextAppearance(context, i16);
                }
                int i17 = this.G;
                if (i17 != 0) {
                    this.f5339f.setTextColor(i17);
                }
            }
            if (!k(this.f5339f)) {
                b(this.f5339f, true);
            }
        }
        TextView textView2 = this.f5339f;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.E = charSequence;
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f5338e;
            if (textView != null && k(textView)) {
                removeView(this.f5338e);
                this.K.remove(this.f5338e);
            }
        } else {
            if (this.f5338e == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView = new AppCompatTextView(context, null);
                this.f5338e = appCompatTextView;
                appCompatTextView.setSingleLine();
                this.f5338e.setEllipsize(TextUtils.TruncateAt.END);
                int i16 = this.f5348r;
                if (i16 != 0) {
                    this.f5338e.setTextAppearance(context, i16);
                }
                int i17 = this.F;
                if (i17 != 0) {
                    this.f5338e.setTextColor(i17);
                }
            }
            if (!k(this.f5338e)) {
                b(this.f5338e, true);
            }
        }
        TextView textView2 = this.f5338e;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.D = charSequence;
    }
}
