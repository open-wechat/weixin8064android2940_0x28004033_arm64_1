package com.tencent.mm.ui.chatting.view;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001eB\u001b\b\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u00a2\u0006\u0004\b\u001a\u0010\u001bB#\b\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\u0006\u0010\u001c\u001a\u00020\u0002\u00a2\u0006\u0004\b\u001a\u0010\u001dJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0002J\u000e\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002J\u0010\u0010\u000b\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\u0002J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0002H\u0007R$\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014\u00a8\u0006\u001f"}, d2 = {"Lcom/tencent/mm/ui/chatting/view/FoldableCellLayout;", "Landroid/widget/FrameLayout;", "", "getPaddingLeftWithForeground", "getPaddingRightWithForeground", "getPaddingTopWithForeground", "getPaddingBottomWithForeground", "num", "Loh5/f0;", "setBackgroundFillCardNum", "layoutId", "setBackgroundCardLayout", "height", "setHeightForAnim", "Landroid/view/View$OnClickListener;", "w", "Landroid/view/View$OnClickListener;", "getOnBackgroundCardClickListener", "()Landroid/view/View$OnClickListener;", "setOnBackgroundCardClickListener", "(Landroid/view/View$OnClickListener;)V", "OnBackgroundCardClickListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "ViewWrapperForAnim", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class FoldableCellLayout extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final String f190277d;

    /* renamed from: e, reason: collision with root package name */
    public final long f190278e;

    /* renamed from: f, reason: collision with root package name */
    public final long f190279f;

    /* renamed from: g, reason: collision with root package name */
    public final int f190280g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f190281h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f190282i;

    /* renamed from: m, reason: collision with root package name */
    public final int f190283m;

    /* renamed from: n, reason: collision with root package name */
    public final float f190284n;

    /* renamed from: o, reason: collision with root package name */
    public final int f190285o;

    /* renamed from: p, reason: collision with root package name */
    public final int f190286p;

    /* renamed from: q, reason: collision with root package name */
    public final int f190287q;

    /* renamed from: r, reason: collision with root package name */
    public final List f190288r;

    /* renamed from: s, reason: collision with root package name */
    public final List f190289s;

    /* renamed from: t, reason: collision with root package name */
    public final List f190290t;

    /* renamed from: u, reason: collision with root package name */
    public final ArrayList f190291u;

    /* renamed from: v, reason: collision with root package name */
    public int f190292v;

    /* renamed from: w, reason: collision with root package name and from kotlin metadata */
    public View.OnClickListener OnBackgroundCardClickListener;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007\u00a8\u0006\t"}, d2 = {"Lcom/tencent/mm/ui/chatting/view/FoldableCellLayout$ViewWrapperForAnim;", "", "", "width", "Loh5/f0;", "setWidthForAnim", "", "scaleX", "setScaleX", "app_release"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes3.dex */
    public static final class ViewWrapperForAnim {

        /* renamed from: a, reason: collision with root package name */
        public final View f190294a;

        public ViewWrapperForAnim(View targetView) {
            kotlin.jvm.internal.o.g(targetView, "targetView");
            this.f190294a = targetView;
        }

        public final void setScaleX(float f16) {
            this.f190294a.setScaleX(f16);
        }

        public final void setWidthForAnim(int i16) {
            View view = this.f190294a;
            view.getLayoutParams().width = i16;
            view.requestLayout();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoldableCellLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.f190277d = "MicroMsg.CardCellLayout";
        this.f190278e = 150L;
        this.f190279f = 200L;
        this.f190280g = 2;
        this.f190288r = new ArrayList();
        this.f190289s = new ArrayList();
        this.f190290t = new ArrayList();
        this.f190291u = new ArrayList(1);
        setForegroundGravity(1);
        this.f190283m = getContext().getResources().getDimensionPixelOffset(R.dimen.f36735j3);
        this.f190284n = is4.a.f(getContext(), R.dimen.f37059sb);
        this.f190285o = getContext().getResources().getColor(R.color.f35656i4);
        this.f190286p = getContext().getResources().getColor(R.color.f35655i3);
        this.f190287q = getContext().getResources().getColor(android.R.color.transparent);
    }

    private final int getPaddingBottomWithForeground() {
        int paddingBottom = getPaddingBottom();
        if (paddingBottom < 0) {
            return 0;
        }
        return paddingBottom;
    }

    private final int getPaddingLeftWithForeground() {
        int paddingLeft = getPaddingLeft();
        if (paddingLeft < 0) {
            return 0;
        }
        return paddingLeft;
    }

    private final int getPaddingRightWithForeground() {
        int paddingRight = getPaddingRight();
        if (paddingRight < 0) {
            return 0;
        }
        return paddingRight;
    }

    private final int getPaddingTopWithForeground() {
        int paddingTop = getPaddingTop();
        if (paddingTop < 0) {
            return 0;
        }
        return paddingTop;
    }

    public final void a(View contentView, FrameLayout.LayoutParams params) {
        kotlin.jvm.internal.o.g(contentView, "contentView");
        kotlin.jvm.internal.o.g(params, "params");
        FrameLayout frameLayout = new FrameLayout(getContext());
        View viewInflate = View.inflate(frameLayout.getContext(), this.f190292v, null);
        int i16 = this.f190283m * 2;
        float f16 = this.f190284n;
        frameLayout.addView(viewInflate, new FrameLayout.LayoutParams(-1, i16 + ((int) f16)));
        params.topMargin = (int) f16;
        frameLayout.addView(contentView, params);
        frameLayout.setTag(contentView.getTag());
        frameLayout.setId(R.id.bqv);
        addView(frameLayout, new FrameLayout.LayoutParams(-2, -2));
    }

    public final boolean b(View view, int i16) {
        View viewFindViewById = view.findViewById(R.id.bo6);
        if (viewFindViewById == null) {
            return false;
        }
        if (i16 == this.f190287q) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/ui/chatting/view/FoldableCellLayout", "changeCardShadow", "(Landroid/view/View;I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/ui/chatting/view/FoldableCellLayout", "changeCardShadow", "(Landroid/view/View;I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/ui/chatting/view/FoldableCellLayout", "changeCardShadow", "(Landroid/view/View;I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/ui/chatting/view/FoldableCellLayout", "changeCardShadow", "(Landroid/view/View;I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        Drawable background = viewFindViewById.getBackground();
        if (background != null) {
            background.setTintMode(PorterDuff.Mode.MULTIPLY);
            background.setTint(i16);
        }
        ((ArrayList) this.f190289s).add(viewFindViewById);
        return true;
    }

    public final void c(View view, int i16, int i17, int i18, int i19, int i26, boolean z16) {
        int i27;
        int paddingLeftWithForeground = getPaddingLeftWithForeground();
        int paddingRightWithForeground = (i18 - i16) - getPaddingRightWithForeground();
        int paddingTopWithForeground = getPaddingTopWithForeground();
        getPaddingBottomWithForeground();
        if (view.getVisibility() != 8) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int absoluteGravity = Gravity.getAbsoluteGravity(1, getLayoutDirection()) & 7;
            if (absoluteGravity == 1) {
                i27 = ((paddingLeftWithForeground + (((paddingRightWithForeground - paddingLeftWithForeground) - measuredWidth) / 2)) + layoutParams2.leftMargin) - layoutParams2.rightMargin;
            } else if (absoluteGravity == 3 || absoluteGravity != 5 || z16) {
                int i28 = layoutParams2.leftMargin;
                i27 = paddingLeftWithForeground + i28;
            } else {
                i27 = (paddingRightWithForeground - measuredWidth) - layoutParams2.rightMargin;
            }
            int i29 = paddingTopWithForeground + layoutParams2.topMargin + i26;
            view.layout(i27, i29, measuredWidth + i27, measuredHeight + i29);
        }
    }

    public final void d(View view, int i16, int i17, int i18, int i19) {
        int childMeasureSpec;
        int childMeasureSpec2;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (marginLayoutParams.width == -1) {
            int measuredWidth = (((((getMeasuredWidth() - getPaddingLeftWithForeground()) - getPaddingRightWithForeground()) - marginLayoutParams.leftMargin) - i18) - marginLayoutParams.rightMargin) - i18;
            if (measuredWidth <= 0) {
                measuredWidth = 0;
            }
            childMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        } else {
            childMeasureSpec = ViewGroup.getChildMeasureSpec(i16, getPaddingLeftWithForeground() + getPaddingRightWithForeground() + marginLayoutParams.leftMargin + i18 + marginLayoutParams.rightMargin + i18, marginLayoutParams.width);
        }
        if (marginLayoutParams.height == -1) {
            int measuredHeight = ((((getMeasuredHeight() - getPaddingTopWithForeground()) - getPaddingBottomWithForeground()) - marginLayoutParams.topMargin) - marginLayoutParams.bottomMargin) - i19;
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight > 0 ? measuredHeight : 0, 1073741824);
        } else {
            childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i17, getPaddingTopWithForeground() + getPaddingBottomWithForeground() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i19, marginLayoutParams.height);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public final void e(di5.a aVar) {
        ObjectAnimator objectAnimatorOfFloat;
        m2.j(this.f190277d, "prepare to pull down, exported: " + this.f190282i + ", isExcuting: " + this.f190281h, null);
        if (this.f190282i || this.f190281h) {
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this, "heightForAnim", getMeasuredHeight(), getMeasuredHeight() * getChildCount());
        if (getChildCount() <= 1) {
            return;
        }
        AnimatorSet.Builder builderPlay = animatorSet.play(objectAnimatorOfInt);
        View childAt = getChildAt(0);
        int childCount = getChildCount();
        int i16 = this.f190283m;
        if (childCount > 2) {
            kotlin.jvm.internal.o.d(childAt);
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(new ViewWrapperForAnim(childAt), "scaleX", childAt.getMeasuredWidth() / (childAt.getMeasuredWidth() + ((i16 * 2) * 2.0f)), 1.0f);
        } else {
            kotlin.jvm.internal.o.d(childAt);
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(new ViewWrapperForAnim(childAt), "scaleX", childAt.getMeasuredWidth() / (childAt.getMeasuredWidth() + (i16 * 2.0f)), 1.0f);
        }
        builderPlay.with(objectAnimatorOfFloat);
        View childAt2 = getChildAt(1);
        if (getChildCount() > 2) {
            kotlin.jvm.internal.o.d(childAt2);
            builderPlay.with(ObjectAnimator.ofFloat(new ViewWrapperForAnim(childAt2), "scaleX", childAt2.getMeasuredWidth() / (childAt2.getMeasuredWidth() + (i16 * 2.0f)), 1.0f));
        }
        View childAt3 = getChildAt(0);
        float f16 = 0.0f;
        float f17 = this.f190284n;
        builderPlay.with(ObjectAnimator.ofFloat(childAt3, "translationY", 0.0f, -f17));
        int childCount2 = getChildCount();
        int measuredHeight = 0;
        int i17 = 1;
        while (i17 < childCount2) {
            View childAt4 = getChildAt(i17);
            measuredHeight += getChildAt(i17 - 1).getMeasuredHeight();
            float[] fArr = new float[2];
            fArr[0] = f16;
            int i18 = 2 > i17 ? i17 : 2;
            i17++;
            int i19 = (measuredHeight - (i18 * i16)) - (((int) f17) * i17);
            if (i19 <= 0) {
                i19 = 0;
            }
            fArr[1] = i19;
            builderPlay.with(ObjectAnimator.ofFloat(childAt4, "translationY", fArr));
            f16 = 0.0f;
        }
        animatorSet.setDuration(getChildCount() >= 5 ? this.f190279f : this.f190278e);
        animatorSet.addListener(new f(this, aVar, animatorSet));
        if (getChildCount() > 2) {
            int childCount3 = getChildCount() - 1;
            for (int i26 = 2; i26 < childCount3; i26++) {
                View childAt5 = getChildAt(i26);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(childAt5, arrayList.toArray(), "com/tencent/mm/ui/chatting/view/FoldableCellLayout", "pullDownContent", "(Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                childAt5.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(childAt5, "com/tencent/mm/ui/chatting/view/FoldableCellLayout", "pullDownContent", "(Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        animatorSet.start();
    }

    public final boolean f(View view, boolean z16) {
        View viewFindViewById = view.findViewById(R.id.bo7);
        if (viewFindViewById == null) {
            return false;
        }
        int i16 = z16 ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/ui/chatting/view/FoldableCellLayout", "setElevation", "(Landroid/view/View;Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/ui/chatting/view/FoldableCellLayout", "setElevation", "(Landroid/view/View;Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return true;
    }

    public final View.OnClickListener getOnBackgroundCardClickListener() {
        return this.OnBackgroundCardClickListener;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f190290t.clear();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f190290t.clear();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        if (getChildCount() <= 2) {
            if (getChildCount() > 1) {
                View childAt = getChildAt(0);
                kotlin.jvm.internal.o.d(childAt);
                c(childAt, i16, i17, i18, i19, 0, false);
                View childAt2 = getChildAt(1);
                kotlin.jvm.internal.o.d(childAt2);
                c(childAt2, i16, i17, i18, i19, this.f190283m, false);
                return;
            }
            return;
        }
        View childAt3 = getChildAt(0);
        kotlin.jvm.internal.o.d(childAt3);
        c(childAt3, i16, i17, i18, i19, 0, false);
        View childAt4 = getChildAt(1);
        kotlin.jvm.internal.o.d(childAt4);
        c(childAt4, i16, i17, i18, i19, this.f190283m, false);
        int childCount = getChildCount();
        for (int i26 = 2; i26 < childCount; i26++) {
            View childAt5 = getChildAt(i26);
            kotlin.jvm.internal.o.d(childAt5);
            c(childAt5, i16, i17, i18, i19, this.f190283m * 2, false);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        int i18;
        if (this.f190281h || this.f190282i) {
            super.onMeasure(i16, i17);
            return;
        }
        int childCount = getChildCount();
        int i19 = this.f190287q;
        int i26 = this.f190285o;
        if (childCount > 2) {
            View childAt = getChildAt(0);
            kotlin.jvm.internal.o.d(childAt);
            b(childAt, this.f190286p);
            f(childAt, false);
            View childAt2 = getChildAt(1);
            kotlin.jvm.internal.o.d(childAt2);
            b(childAt2, i26);
            f(childAt2, true);
            View childAt3 = getChildAt(childCount - 1);
            kotlin.jvm.internal.o.d(childAt3);
            b(childAt3, i19);
            f(childAt3, true);
        } else if (childCount > 1) {
            View childAt4 = getChildAt(0);
            kotlin.jvm.internal.o.d(childAt4);
            b(childAt4, i26);
            f(childAt4, false);
            View childAt5 = getChildAt(1);
            kotlin.jvm.internal.o.d(childAt5);
            b(childAt5, i19);
            f(childAt5, true);
        }
        boolean z16 = (View.MeasureSpec.getMode(i16) == 1073741824 && View.MeasureSpec.getMode(i17) == 1073741824) ? false : true;
        ArrayList arrayList = this.f190291u;
        arrayList.clear();
        int iCombineMeasuredStates = 0;
        int i27 = 0;
        int i28 = 0;
        int i29 = 0;
        while (true) {
            i18 = this.f190283m;
            if (i27 >= childCount) {
                break;
            }
            View childAt6 = getChildAt(i27);
            if (childAt6.getVisibility() != 8) {
                int i36 = iCombineMeasuredStates;
                measureChildWithMargins(childAt6, i16, 0, i17, 0);
                ViewGroup.LayoutParams layoutParams = childAt6.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                int measuredWidth = childAt6.getMeasuredWidth() + layoutParams2.leftMargin + layoutParams2.rightMargin;
                if (i28 < measuredWidth) {
                    i28 = measuredWidth;
                }
                int measuredHeight = childAt6.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin + (i18 * (2 > i27 ? i27 : 2));
                if (i29 < measuredHeight) {
                    i29 = measuredHeight;
                }
                iCombineMeasuredStates = View.combineMeasuredStates(i36, childAt6.getMeasuredState());
                if (z16 && (layoutParams2.width == -1 || layoutParams2.height == -1)) {
                    arrayList.add(childAt6);
                }
            }
            i27++;
        }
        int i37 = iCombineMeasuredStates;
        int paddingLeftWithForeground = i28 + getPaddingLeftWithForeground() + getPaddingRightWithForeground();
        int iMax = Math.max(i29 + getPaddingTopWithForeground() + getPaddingBottomWithForeground(), getSuggestedMinimumHeight());
        int iMax2 = Math.max(paddingLeftWithForeground, getSuggestedMinimumWidth());
        Drawable foreground = getForeground();
        if (foreground != null) {
            int minimumHeight = foreground.getMinimumHeight();
            if (iMax < minimumHeight) {
                iMax = minimumHeight;
            }
            int minimumWidth = foreground.getMinimumWidth();
            if (iMax2 < minimumWidth) {
                iMax2 = minimumWidth;
            }
        }
        setMeasuredDimension(View.resolveSizeAndState(iMax2, i16, i37), View.resolveSizeAndState(iMax, i17, i37 << 16));
        float f16 = this.f190284n;
        if (childCount <= 2) {
            if (childCount > 1) {
                View childAt7 = getChildAt(0);
                kotlin.jvm.internal.o.d(childAt7);
                d(childAt7, i16, i17, this.f190283m, (int) f16);
                View childAt8 = getChildAt(1);
                kotlin.jvm.internal.o.d(childAt8);
                d(childAt8, i16, i17, 0, 0);
                return;
            }
            return;
        }
        View childAt9 = getChildAt(0);
        kotlin.jvm.internal.o.d(childAt9);
        d(childAt9, i16, i17, i18 * 2, (int) f16);
        View childAt10 = getChildAt(1);
        kotlin.jvm.internal.o.d(childAt10);
        d(childAt10, i16, i17, this.f190283m, (int) f16);
        for (int i38 = 2; i38 < childCount; i38++) {
            View childAt11 = getChildAt(i38);
            kotlin.jvm.internal.o.d(childAt11);
            d(childAt11, i16, i17, 0, 0);
            if (i38 != childCount - 1) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(childAt11, arrayList2.toArray(), "com/tencent/mm/ui/chatting/view/FoldableCellLayout", "onMeasure", "(II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                childAt11.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(childAt11, "com/tencent/mm/ui/chatting/view/FoldableCellLayout", "onMeasure", "(II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
    }

    public final void setBackgroundCardLayout(int i16) {
        this.f190292v = i16;
        List list = this.f190290t;
        if (list.isEmpty()) {
            View viewInflate = View.inflate(getContext(), this.f190292v, null);
            viewInflate.setLayoutParams(new ViewGroup.LayoutParams(-1, this.f190283m * 2));
            viewInflate.setOnClickListener(this.OnBackgroundCardClickListener);
            list.add(viewInflate);
        }
    }

    public final void setBackgroundFillCardNum(int i16) {
        int i17 = this.f190280g;
        int i18 = i16;
        if (i17 <= i18) {
            i18 = i17;
        }
        boolean z16 = this.f190282i;
        List list = this.f190290t;
        if (z16 || this.f190281h) {
            removeAllViews();
            getLayoutParams().height = -2;
            ((ArrayList) list).clear();
        }
        int i19 = i18 + 1;
        int childCount = getChildCount();
        int i26 = 0;
        for (int i27 = childCount - 1; i26 < i27; i27 = i27) {
            View childAt = getChildAt(i26);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(childAt, arrayList.toArray(), "com/tencent/mm/ui/chatting/view/FoldableCellLayout", "setBackgroundFillCardNum", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            childAt.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(childAt, "com/tencent/mm/ui/chatting/view/FoldableCellLayout", "setBackgroundFillCardNum", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            i26++;
        }
        if (childCount < i19) {
            int i28 = findViewById(R.id.bqv) == null ? i18 - childCount : i19 - childCount;
            for (int i29 = 0; i29 < i28; i29++) {
                boolean z17 = !list.isEmpty();
                float f16 = this.f190284n;
                int i36 = this.f190283m;
                if (z17) {
                    View view = (View) ((ArrayList) list).remove(0);
                    view.setLayoutParams(new FrameLayout.LayoutParams(-1, (i36 * 2) + ((int) f16)));
                    view.setOnClickListener(this.OnBackgroundCardClickListener);
                    addView(view, 0);
                } else {
                    View viewInflate = View.inflate(getContext(), this.f190292v, null);
                    viewInflate.setLayoutParams(new FrameLayout.LayoutParams(-1, (i36 * 2) + ((int) f16)));
                    viewInflate.setOnClickListener(this.OnBackgroundCardClickListener);
                    addView(viewInflate, 0);
                }
            }
        } else if (childCount > i19) {
            if (findViewById(R.id.bqv) != null) {
                i18 = i19;
            }
            while (i18 < childCount) {
                if (((ArrayList) list).size() < i17) {
                    View childAt2 = getChildAt(0);
                    kotlin.jvm.internal.o.f(childAt2, "getChildAt(...)");
                    ((ArrayList) list).add(childAt2);
                }
                removeViewAt(0);
                i18++;
            }
        }
        this.f190282i = false;
        this.f190281h = false;
    }

    public final void setHeightForAnim(int i16) {
        getLayoutParams().height = i16;
        requestLayout();
    }

    public final void setOnBackgroundCardClickListener(View.OnClickListener onClickListener) {
        this.OnBackgroundCardClickListener = onClickListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoldableCellLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.f190277d = "MicroMsg.CardCellLayout";
        this.f190278e = 150L;
        this.f190279f = 200L;
        this.f190280g = 2;
        this.f190288r = new ArrayList();
        this.f190289s = new ArrayList();
        this.f190290t = new ArrayList();
        this.f190291u = new ArrayList(1);
        setForegroundGravity(1);
        this.f190283m = getContext().getResources().getDimensionPixelOffset(R.dimen.f36735j3);
        this.f190284n = is4.a.f(getContext(), R.dimen.f37059sb);
        this.f190285o = getContext().getResources().getColor(R.color.f35656i4);
        this.f190286p = getContext().getResources().getColor(R.color.f35655i3);
        this.f190287q = getContext().getResources().getColor(android.R.color.transparent);
    }
}
