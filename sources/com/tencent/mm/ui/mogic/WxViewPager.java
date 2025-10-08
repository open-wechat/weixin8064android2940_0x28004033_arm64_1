package com.tencent.mm.ui.mogic;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager.widget.m;
import c4.r;
import g4.o1;
import g4.r1;
import g4.x0;
import j25.d;
import j25.e;
import j25.f;
import j25.g;
import j25.h;
import j25.i;
import j25.j;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class WxViewPager extends ViewGroup {
    private static final int CLOSE_ENOUGH = 2;
    private static final boolean DEBUG = false;
    private static final int DEFAULT_GUTTER_SIZE = 16;
    private static final int DEFAULT_OFFSCREEN_PAGES = 1;
    private static final int DRAW_ORDER_DEFAULT = 0;
    private static final int DRAW_ORDER_FORWARD = 1;
    private static final int DRAW_ORDER_REVERSE = 2;
    private static final int INVALID_POINTER = -1;
    private static final int MAX_SETTLE_DURATION = 600;
    private static final int MIN_DISTANCE_FOR_FLING = 25;
    private static final int MIN_FLING_VELOCITY = 400;
    public static final int SCROLL_STATE_DRAGGING = 1;
    public static final int SCROLL_STATE_IDLE = 0;
    public static final int SCROLL_STATE_SETTLING = 2;
    private static final String TAG = "WxViewPager";
    private static final boolean USE_CACHE = false;
    public boolean enableChildScroll;
    private List<ViewPager.OnPageChangeListener> listeners;
    private int mActivePointerId;
    private androidx.viewpager.widget.a mAdapter;
    private i mAdapterChangeListener;
    private int mBottomPageBounds;
    private boolean mCalledSuper;
    private int mChildHeightMeasureSpec;
    private int mChildWidthMeasureSpec;
    private int mCloseEnough;
    private int mCurItem;
    private int mDecorChildCount;
    private int mDefaultGutterSize;
    private int mDrawingOrder;
    private ArrayList<View> mDrawingOrderedChildren;
    private final Runnable mEndScrollRunnable;
    private int mExpectedAdapterCount;
    private long mFakeDragBeginTime;
    private boolean mFakeDragging;
    private boolean mFirstLayout;
    private float mFirstOffset;
    private int mFlingDistance;
    private int mGutterSize;
    private boolean mIgnoreGutter;
    private boolean mInLayout;
    private float mInitialMotionX;
    private float mInitialMotionY;
    private ViewPager.OnPageChangeListener mInternalPageChangeListener;
    private boolean mIsBeingDragged;
    private boolean mIsUnableToDrag;
    private final ArrayList<g> mItems;
    private float mLastMotionX;
    private float mLastMotionY;
    private float mLastOffset;
    private androidx.core.widget.i mLeftEdge;
    private Drawable mMarginDrawable;
    private int mMaximumVelocity;
    private int mMinimumVelocity;
    private boolean mNeedCalculatePageOffsets;
    private j mObserver;
    private int mOffscreenPageLimit;
    private ViewPager.OnPageChangeListener mOnPageChangeListener;
    private int mPageMargin;
    private m mPageTransformer;
    private boolean mPopulatePending;
    private Parcelable mRestoredAdapterState;
    private ClassLoader mRestoredClassLoader;
    private int mRestoredCurItem;
    private androidx.core.widget.i mRightEdge;
    private int mScrollState;
    private Scroller mScroller;
    private boolean mScrollingCacheEnabled;
    private Method mSetChildrenDrawingOrderEnabled;
    private final g mTempItem;
    private final Rect mTempRect;
    private int mTopPageBounds;
    private int mTouchSlop;
    private VelocityTracker mVelocityTracker;
    private static final int[] LAYOUT_ATTRS = {R.attr.layout_gravity};
    private static final Comparator<g> COMPARATOR = new d();
    private static final Interpolator sInterpolator = new e();
    private static final b sPositionComparator = new b();

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new r(new a());

        /* renamed from: d */
        public int f196105d;

        /* renamed from: e */
        public Parcelable f196106e;

        /* renamed from: f */
        public final ClassLoader f196107f;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.f196105d = parcel.readInt();
            this.f196106e = parcel.readParcelable(classLoader);
            this.f196107f = classLoader;
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.f196105d + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            super.writeToParcel(parcel, i16);
            parcel.writeInt(this.f196105d);
            parcel.writeParcelable(this.f196106e, i16);
        }
    }

    public WxViewPager(Context context) {
        super(context);
        this.mItems = new ArrayList<>();
        this.mTempItem = new g();
        this.mTempRect = new Rect();
        this.mRestoredCurItem = -1;
        this.mRestoredAdapterState = null;
        this.mRestoredClassLoader = null;
        this.mFirstOffset = -3.4028235E38f;
        this.mLastOffset = Float.MAX_VALUE;
        this.mOffscreenPageLimit = 1;
        this.mActivePointerId = -1;
        this.mFirstLayout = true;
        this.mNeedCalculatePageOffsets = false;
        this.enableChildScroll = true;
        this.mEndScrollRunnable = new f(this);
        this.mScrollState = 0;
        this.listeners = new ArrayList();
        initViewPager();
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    public void setScrollState(int i16) {
        if (this.mScrollState == i16) {
            return;
        }
        this.mScrollState = i16;
        if (this.mPageTransformer != null) {
            boolean z16 = i16 != 0;
            int childCount = getChildCount();
            for (int i17 = 0; i17 < childCount; i17++) {
                int i18 = z16 ? 2 : 0;
                View childAt = getChildAt(i17);
                WeakHashMap weakHashMap = o1.f235921a;
                childAt.setLayerType(i18, null);
            }
        }
        ViewPager.OnPageChangeListener onPageChangeListener = this.mOnPageChangeListener;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrollStateChanged(i16);
        }
        Iterator<ViewPager.OnPageChangeListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            it.next().onPageScrollStateChanged(i16);
        }
    }

    private void setScrollingCacheEnabled(boolean z16) {
        if (this.mScrollingCacheEnabled != z16) {
            this.mScrollingCacheEnabled = z16;
        }
    }

    public final void a(boolean z16) {
        boolean z17 = this.mScrollState == 2;
        if (z17) {
            setScrollingCacheEnabled(false);
            this.mScroller.abortAnimation();
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            int currX = this.mScroller.getCurrX();
            int currY = this.mScroller.getCurrY();
            if (scrollX != currX || scrollY != currY) {
                scrollTo(currX, currY);
            }
        }
        this.mPopulatePending = false;
        for (int i16 = 0; i16 < this.mItems.size(); i16++) {
            g gVar = this.mItems.get(i16);
            if (gVar.f276489c) {
                gVar.f276489c = false;
                z17 = true;
            }
        }
        if (z17) {
            if (!z16) {
                this.mEndScrollRunnable.run();
                return;
            }
            Runnable runnable = this.mEndScrollRunnable;
            WeakHashMap weakHashMap = o1.f235921a;
            x0.m(this, runnable);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i16, int i17) {
        g gVarInfoForChild;
        nh5.a.d(null, arrayList);
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i18 = 0; i18 < getChildCount(); i18++) {
                View childAt = getChildAt(i18);
                if (childAt.getVisibility() == 0 && (gVarInfoForChild = infoForChild(childAt)) != null && gVarInfoForChild.f276488b == this.mCurItem) {
                    childAt.addFocusables(arrayList, i16, i17);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if ((i17 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
                return;
            }
            arrayList.add(this);
        }
    }

    public g addNewItem(int i16, int i17) {
        g gVar = new g();
        gVar.f276488b = i16;
        gVar.f276487a = this.mAdapter.instantiateItem((ViewGroup) this, i16);
        gVar.f276490d = this.mAdapter.getPageWidth(i16);
        if (i17 < 0 || i17 >= this.mItems.size()) {
            this.mItems.add(gVar);
        } else {
            this.mItems.add(i17, gVar);
        }
        return gVar;
    }

    public void addOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        if (this.listeners.contains(onPageChangeListener)) {
            return;
        }
        this.listeners.add(onPageChangeListener);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> arrayList) {
        g gVarInfoForChild;
        for (int i16 = 0; i16 < getChildCount(); i16++) {
            View childAt = getChildAt(i16);
            if (childAt.getVisibility() == 0 && (gVarInfoForChild = infoForChild(childAt)) != null && gVarInfoForChild.f276488b == this.mCurItem) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i16, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        nh5.a.d(null, layoutParams);
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        boolean z16 = layoutParams2.f196099a | false;
        layoutParams2.f196099a = z16;
        if (!this.mInLayout) {
            super.addView(view, i16, layoutParams);
        } else {
            if (z16) {
                throw new IllegalStateException("Cannot add pager decor view during layout");
            }
            layoutParams2.f196102d = true;
            addViewInLayout(view, i16, layoutParams);
        }
    }

    public boolean arrowScroll(int i16) throws Resources.NotFoundException {
        boolean z16;
        boolean zRequestFocus;
        View viewFindFocus = findFocus();
        boolean zPageLeft = false;
        if (viewFindFocus == this) {
            viewFindFocus = null;
        } else if (viewFindFocus != null) {
            ViewParent parent = viewFindFocus.getParent();
            while (true) {
                if (!(parent instanceof ViewGroup)) {
                    z16 = false;
                    break;
                }
                if (parent == this) {
                    z16 = true;
                    break;
                }
                parent = parent.getParent();
            }
            if (!z16) {
                new StringBuilder().append(viewFindFocus.getClass().getSimpleName());
                for (ViewParent parent2 = viewFindFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
                    parent2.getClass();
                }
                viewFindFocus = null;
            }
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i16);
        if (viewFindNextFocus != null && viewFindNextFocus != viewFindFocus) {
            if (i16 == 17) {
                zRequestFocus = (viewFindFocus == null || f(this.mTempRect, viewFindNextFocus).left < f(this.mTempRect, viewFindFocus).left) ? viewFindNextFocus.requestFocus() : pageLeft();
            } else if (i16 == 66) {
                zRequestFocus = (viewFindFocus == null || f(this.mTempRect, viewFindNextFocus).left > f(this.mTempRect, viewFindFocus).left) ? viewFindNextFocus.requestFocus() : pageRight();
            }
            zPageLeft = zRequestFocus;
        } else if (i16 == 17 || i16 == 1) {
            zPageLeft = pageLeft();
        } else if (i16 == 66 || i16 == 2) {
            zPageLeft = pageRight();
        }
        if (zPageLeft) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i16));
        }
        return zPageLeft;
    }

    public final int b(int i16, float f16, int i17, int i18) {
        if (Math.abs(i18) <= this.mFlingDistance || Math.abs(i17) <= this.mMinimumVelocity) {
            i16 = (int) (i16 + f16 + (i16 >= this.mCurItem ? 0.6f : 0.4f));
        } else if (i17 <= 0) {
            i16++;
        }
        return this.mItems.size() > 0 ? Math.max(firstItemPosForDetermine(), Math.min(i16, lastItemPosForDetermine())) : i16;
    }

    public boolean beginFakeDrag() {
        if (this.mIsBeingDragged) {
            return false;
        }
        this.mFakeDragging = true;
        setScrollState(1);
        this.mLastMotionX = 0.0f;
        this.mInitialMotionX = 0.0f;
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, 0.0f, 0.0f, 0);
        this.mVelocityTracker.addMovement(motionEventObtain);
        motionEventObtain.recycle();
        this.mFakeDragBeginTime = jUptimeMillis;
        return true;
    }

    public final void c() {
        this.mIsBeingDragged = false;
        this.mIsUnableToDrag = false;
        this.mIgnoreGutter = false;
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.mVelocityTracker = null;
        }
    }

    public boolean canScroll(View view, boolean z16, int i16, int i17, int i18) {
        int i19;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i26 = i17 + scrollX;
                if (i26 >= childAt.getLeft() && i26 < childAt.getRight() && (i19 = i18 + scrollY) >= childAt.getTop() && i19 < childAt.getBottom() && canScroll(childAt, true, i16, i26 - childAt.getLeft(), i19 - childAt.getTop()) && childAt.isEnabled()) {
                    if (this.enableChildScroll) {
                        return true;
                    }
                }
            }
        }
        if (z16) {
            WeakHashMap weakHashMap = o1.f235921a;
            if (view.canScrollHorizontally(-i16)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i16) {
        if (this.mAdapter == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        return i16 < 0 ? scrollX > ((int) (((float) clientWidth) * this.mFirstOffset)) : i16 > 0 && scrollX < ((int) (((float) clientWidth) * this.mLastOffset));
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.mScroller.isFinished() || !this.mScroller.computeScrollOffset()) {
            a(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.mScroller.getCurrX();
        int currY = this.mScroller.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!j(currX)) {
                this.mScroller.abortAnimation();
                scrollTo(0, currY);
            }
        }
        WeakHashMap weakHashMap = o1.f235921a;
        x0.k(this);
    }

    public void dataSetChanged() throws Resources.NotFoundException {
        int count = this.mAdapter.getCount();
        this.mExpectedAdapterCount = count;
        boolean z16 = this.mItems.size() < (this.mOffscreenPageLimit * 2) + 1 && this.mItems.size() < count;
        int iMax = this.mCurItem;
        int i16 = 0;
        boolean z17 = false;
        while (i16 < this.mItems.size()) {
            g gVar = this.mItems.get(i16);
            int itemPosition = this.mAdapter.getItemPosition(gVar.f276487a);
            if (itemPosition != -1) {
                if (itemPosition == -2) {
                    this.mItems.remove(i16);
                    i16--;
                    if (!z17) {
                        this.mAdapter.startUpdate((ViewGroup) this);
                        z17 = true;
                    }
                    this.mAdapter.destroyItem((ViewGroup) this, gVar.f276488b, gVar.f276487a);
                    int i17 = this.mCurItem;
                    if (i17 == gVar.f276488b) {
                        iMax = Math.max(0, Math.min(i17, count - 1));
                    }
                } else {
                    int i18 = gVar.f276488b;
                    if (i18 != itemPosition) {
                        if (i18 == this.mCurItem) {
                            iMax = itemPosition;
                        }
                        gVar.f276488b = itemPosition;
                    }
                }
                z16 = true;
            }
            i16++;
        }
        if (z17) {
            this.mAdapter.finishUpdate((ViewGroup) this);
        }
        Collections.sort(this.mItems, COMPARATOR);
        if (z16) {
            int childCount = getChildCount();
            for (int i19 = 0; i19 < childCount; i19++) {
                LayoutParams layoutParams = (LayoutParams) getChildAt(i19).getLayoutParams();
                if (!layoutParams.f196099a) {
                    layoutParams.f196101c = 0.0f;
                }
            }
            setCurrentItemInternal(iMax, false, true);
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || executeKeyEvent(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        g gVarInfoForChild;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            if (childAt.getVisibility() == 0 && (gVarInfoForChild = infoForChild(childAt)) != null && gVarInfoForChild.f276488b == this.mCurItem && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    public float distanceInfluenceForSnapDuration(float f16) {
        return (float) Math.sin((float) ((f16 - 0.5f) * 0.4712389167638204d));
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        androidx.viewpager.widget.a aVar;
        super.draw(canvas);
        WeakHashMap weakHashMap = o1.f235921a;
        int overScrollMode = getOverScrollMode();
        boolean zDraw = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (aVar = this.mAdapter) != null && aVar.getCount() > 1)) {
            if (!this.mLeftEdge.b()) {
                int iSave = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((-height) + getPaddingTop(), this.mFirstOffset * width);
                this.mLeftEdge.f6777a.setSize(height, width);
                zDraw = false | this.mLeftEdge.f6777a.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            if (!this.mRightEdge.b()) {
                int iSave2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.mLastOffset + 1.0f)) * width2);
                this.mRightEdge.f6777a.setSize(height2, width2);
                zDraw |= this.mRightEdge.f6777a.draw(canvas);
                canvas.restoreToCount(iSave2);
            }
        } else {
            this.mLeftEdge.f6777a.finish();
            this.mRightEdge.f6777a.finish();
        }
        if (zDraw) {
            x0.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.mMarginDrawable;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    public void endFakeDrag() throws Resources.NotFoundException {
        if (!this.mFakeDragging) {
            throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
        }
        VelocityTracker velocityTracker = this.mVelocityTracker;
        velocityTracker.computeCurrentVelocity(1000, this.mMaximumVelocity);
        int xVelocity = (int) velocityTracker.getXVelocity(this.mActivePointerId);
        this.mPopulatePending = true;
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        g gVarG = g();
        if (gVarG != null) {
            setCurrentItemInternal(b(gVarG.f276488b, ((scrollX / clientWidth) - gVarG.f276491e) / gVarG.f276490d, xVelocity, (int) (this.mLastMotionX - this.mInitialMotionX)), true, true, xVelocity);
        }
        c();
        this.mFakeDragging = false;
    }

    public boolean executeKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 21) {
                return arrowScroll(17);
            }
            if (keyCode == 22) {
                return arrowScroll(66);
            }
            if (keyCode == 61) {
                if (keyEvent.hasNoModifiers()) {
                    return arrowScroll(2);
                }
                if (keyEvent.hasModifiers(1)) {
                    return arrowScroll(1);
                }
            }
        }
        return false;
    }

    public final Rect f(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left += viewGroup.getLeft();
            rect.right += viewGroup.getRight();
            rect.top += viewGroup.getTop();
            rect.bottom += viewGroup.getBottom();
            parent = viewGroup.getParent();
        }
        return rect;
    }

    public void fakeDragBy(float f16) {
        if (!this.mFakeDragging) {
            throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
        }
        this.mLastMotionX += f16;
        float scrollX = getScrollX() - f16;
        float clientWidth = getClientWidth();
        float f17 = this.mFirstOffset * clientWidth;
        float f18 = this.mLastOffset * clientWidth;
        g gVar = this.mItems.get(0);
        g gVar2 = this.mItems.get(r4.size() - 1);
        if (gVar.f276488b != 0) {
            f17 = gVar.f276491e * clientWidth;
        }
        if (gVar2.f276488b != this.mAdapter.getCount() - 1) {
            f18 = gVar2.f276491e * clientWidth;
        }
        if (scrollX < f17) {
            scrollX = f17;
        } else if (scrollX > f18) {
            scrollX = f18;
        }
        int i16 = (int) scrollX;
        this.mLastMotionX += scrollX - i16;
        scrollTo(i16, getScrollY());
        j(i16);
        MotionEvent motionEventObtain = MotionEvent.obtain(this.mFakeDragBeginTime, SystemClock.uptimeMillis(), 2, this.mLastMotionX, 0.0f, 0);
        this.mVelocityTracker.addMovement(motionEventObtain);
        motionEventObtain.recycle();
    }

    public int firstItemPosForDetermine() {
        return this.mItems.get(0).f276488b;
    }

    public final g g() {
        int i16;
        int clientWidth = getClientWidth();
        float f16 = 0.0f;
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f17 = clientWidth > 0 ? this.mPageMargin / clientWidth : 0.0f;
        int i17 = 0;
        boolean z16 = true;
        g gVar = null;
        int i18 = -1;
        float f18 = 0.0f;
        while (i17 < this.mItems.size()) {
            g gVar2 = this.mItems.get(i17);
            if (!z16 && gVar2.f276488b != (i16 = i18 + 1)) {
                gVar2 = this.mTempItem;
                gVar2.f276491e = f16 + f18 + f17;
                gVar2.f276488b = i16;
                gVar2.f276490d = this.mAdapter.getPageWidth(i16);
                i17--;
            }
            g gVar3 = gVar2;
            f16 = gVar3.f276491e;
            float f19 = gVar3.f276490d + f16 + f17;
            if (!z16 && scrollX < f16) {
                return gVar;
            }
            if (scrollX < f19 || i17 == this.mItems.size() - 1) {
                return gVar3;
            }
            int i19 = gVar3.f276488b;
            float f26 = gVar3.f276490d;
            i17++;
            z16 = false;
            i18 = i19;
            f18 = f26;
            gVar = gVar3;
        }
        return gVar;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public androidx.viewpager.widget.a getAdapter() {
        return this.mAdapter;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i16, int i17) {
        if (this.mDrawingOrder == 2) {
            i17 = (i16 - 1) - i17;
        }
        return ((LayoutParams) this.mDrawingOrderedChildren.get(i17).getLayoutParams()).f196104f;
    }

    public int getCurrentItem() {
        return this.mCurItem;
    }

    public int getOffscreenPageLimit() {
        return this.mOffscreenPageLimit;
    }

    public int getPageMargin() {
        return this.mPageMargin;
    }

    public final void h(int i16) {
        Iterator<ViewPager.OnPageChangeListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            it.next().onPageSelected(i16);
        }
    }

    public final void i(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.mActivePointerId) {
            int i16 = actionIndex == 0 ? 1 : 0;
            this.mLastMotionX = motionEvent.getX(i16);
            this.mActivePointerId = motionEvent.getPointerId(i16);
            VelocityTracker velocityTracker = this.mVelocityTracker;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public g infoForAnyChild(View view) {
        while (true) {
            Object parent = view.getParent();
            if (parent == this) {
                return infoForChild(view);
            }
            if (parent == null || !(parent instanceof View)) {
                return null;
            }
            view = (View) parent;
        }
    }

    public g infoForChild(View view) {
        for (int i16 = 0; i16 < this.mItems.size(); i16++) {
            g gVar = this.mItems.get(i16);
            if (this.mAdapter.isViewFromObject(view, gVar.f276487a)) {
                return gVar;
            }
        }
        return null;
    }

    public g infoForPosition(int i16) {
        for (int i17 = 0; i17 < this.mItems.size(); i17++) {
            g gVar = this.mItems.get(i17);
            if (gVar.f276488b == i16) {
                return gVar;
            }
        }
        return null;
    }

    public void initViewPager() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.mScroller = new Scroller(context, sInterpolator);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f16 = context.getResources().getDisplayMetrics().density;
        Method method = r1.f235940a;
        this.mTouchSlop = viewConfiguration.getScaledPagingTouchSlop();
        this.mMinimumVelocity = (int) (400.0f * f16);
        this.mMaximumVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        this.mLeftEdge = new androidx.core.widget.i(context);
        this.mRightEdge = new androidx.core.widget.i(context);
        this.mFlingDistance = (int) (25.0f * f16);
        this.mCloseEnough = (int) (2.0f * f16);
        this.mDefaultGutterSize = (int) (f16 * 16.0f);
        o1.l(this, new h(this));
        if (x0.c(this) == 0) {
            x0.s(this, 1);
        }
    }

    public boolean isFakeDragging() {
        return this.mFakeDragging;
    }

    public boolean isGutterDrag(float f16, float f17) {
        return (f16 < ((float) this.mGutterSize) && f17 > 0.0f) || (f16 > ((float) (getWidth() - this.mGutterSize)) && f17 < 0.0f);
    }

    public final boolean j(int i16) {
        if (this.mItems.size() == 0) {
            this.mCalledSuper = false;
            onPageScrolled(0, 0.0f, 0);
            if (this.mCalledSuper) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        g gVarG = g();
        if (gVarG == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int i17 = this.mPageMargin;
        int i18 = clientWidth + i17;
        float f16 = clientWidth;
        int i19 = gVarG.f276488b;
        float f17 = ((i16 / f16) - gVarG.f276491e) / (gVarG.f276490d + (i17 / f16));
        this.mCalledSuper = false;
        onPageScrolled(i19, f17, (int) (i18 * f17));
        if (this.mCalledSuper) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    public final boolean k(float f16) {
        boolean z16;
        boolean z17;
        float f17 = this.mLastMotionX - f16;
        this.mLastMotionX = f16;
        float scrollX = getScrollX() + f17;
        float clientWidth = getClientWidth();
        float f18 = this.mFirstOffset * clientWidth;
        float f19 = this.mLastOffset * clientWidth;
        boolean z18 = false;
        g gVar = this.mItems.get(0);
        ArrayList<g> arrayList = this.mItems;
        g gVar2 = arrayList.get(arrayList.size() - 1);
        if (gVar.f276488b != 0) {
            f18 = gVar.f276491e * clientWidth;
            z16 = false;
        } else {
            z16 = true;
        }
        if (gVar2.f276488b != this.mAdapter.getCount() - 1) {
            f19 = gVar2.f276491e * clientWidth;
            z17 = false;
        } else {
            z17 = true;
        }
        if (scrollX < f18) {
            if (z16) {
                this.mLeftEdge.c(Math.abs(f18 - scrollX) / clientWidth);
                z18 = true;
            }
            scrollX = f18;
        } else if (scrollX > f19) {
            if (z17) {
                this.mRightEdge.c(Math.abs(scrollX - f19) / clientWidth);
                z18 = true;
            }
            scrollX = f19;
        }
        int i16 = (int) scrollX;
        this.mLastMotionX += scrollX - i16;
        scrollTo(i16, getScrollY());
        j(i16);
        return z18;
    }

    public final void l(int i16, int i17, int i18, int i19) {
        if (i17 <= 0 || this.mItems.isEmpty()) {
            g gVarInfoForPosition = infoForPosition(this.mCurItem);
            int iMin = (int) ((gVarInfoForPosition != null ? Math.min(gVarInfoForPosition.f276491e, this.mLastOffset) : 0.0f) * ((i16 - getPaddingLeft()) - getPaddingRight()));
            if (iMin != getScrollX()) {
                a(false);
                scrollTo(iMin, getScrollY());
                return;
            }
            return;
        }
        int scrollX = (int) ((getScrollX() / (((i17 - getPaddingLeft()) - getPaddingRight()) + i19)) * (((i16 - getPaddingLeft()) - getPaddingRight()) + i18));
        scrollTo(scrollX, getScrollY());
        if (this.mScroller.isFinished()) {
            return;
        }
        int duration = this.mScroller.getDuration() - this.mScroller.timePassed();
        g gVarInfoForPosition2 = infoForPosition(this.mCurItem);
        if (gVarInfoForPosition2 != null) {
            this.mScroller.startScroll(scrollX, 0, (int) (gVarInfoForPosition2.f276491e * i16), 0, duration);
        }
    }

    public int lastItemPosForDetermine() {
        return this.mItems.get(r0.size() - 1).f276488b;
    }

    public final void n(int i16, boolean z16, int i17, boolean z17) throws Resources.NotFoundException {
        ViewPager.OnPageChangeListener onPageChangeListener;
        ViewPager.OnPageChangeListener onPageChangeListener2;
        ViewPager.OnPageChangeListener onPageChangeListener3;
        ViewPager.OnPageChangeListener onPageChangeListener4;
        g gVarInfoForPosition = infoForPosition(i16);
        int clientWidth = gVarInfoForPosition != null ? (int) (getClientWidth() * Math.max(this.mFirstOffset, Math.min(gVarInfoForPosition.f276491e, this.mLastOffset))) : 0;
        if (z16) {
            smoothScrollTo(clientWidth, 0, i17);
            if (z17 && (onPageChangeListener4 = this.mOnPageChangeListener) != null) {
                onPageChangeListener4.onPageSelected(i16);
            }
            if (z17 && (onPageChangeListener3 = this.mInternalPageChangeListener) != null) {
                onPageChangeListener3.onPageSelected(i16);
            }
            if (z17) {
                h(i16);
                return;
            }
            return;
        }
        if (z17 && (onPageChangeListener2 = this.mOnPageChangeListener) != null) {
            onPageChangeListener2.onPageSelected(i16);
        }
        if (z17 && (onPageChangeListener = this.mInternalPageChangeListener) != null) {
            onPageChangeListener.onPageSelected(i16);
        }
        if (z17) {
            h(i16);
        }
        a(false);
        scrollTo(clientWidth, 0);
        j(clientWidth);
    }

    public final void o() {
        if (this.mDrawingOrder != 0) {
            ArrayList<View> arrayList = this.mDrawingOrderedChildren;
            if (arrayList == null) {
                this.mDrawingOrderedChildren = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                this.mDrawingOrderedChildren.add(getChildAt(i16));
            }
            Collections.sort(this.mDrawingOrderedChildren, sPositionComparator);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mFirstLayout = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.mEndScrollRunnable);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i16;
        float f16;
        float f17;
        super.onDraw(canvas);
        if (this.mPageMargin <= 0 || this.mMarginDrawable == null || this.mItems.size() <= 0 || this.mAdapter == null) {
            return;
        }
        int scrollX = getScrollX();
        float width = getWidth();
        float f18 = this.mPageMargin / width;
        int i17 = 0;
        g gVar = this.mItems.get(0);
        float f19 = gVar.f276491e;
        int size = this.mItems.size();
        int i18 = gVar.f276488b;
        int i19 = this.mItems.get(size - 1).f276488b;
        while (i18 < i19) {
            while (true) {
                i16 = gVar.f276488b;
                if (i18 <= i16 || i17 >= size) {
                    break;
                }
                i17++;
                gVar = this.mItems.get(i17);
            }
            if (i18 == i16) {
                float f26 = gVar.f276491e;
                float f27 = gVar.f276490d;
                f16 = (f26 + f27) * width;
                f19 = f26 + f27 + f18;
            } else {
                float pageWidth = this.mAdapter.getPageWidth(i18);
                f16 = (f19 + pageWidth) * width;
                f19 += pageWidth + f18;
            }
            if (this.mPageMargin + f16 > scrollX) {
                f17 = f18;
                this.mMarginDrawable.setBounds(((int) f16) - 1, this.mTopPageBounds, ((int) ((r11 + f16) + 0.5f)) - 1, this.mBottomPageBounds);
                this.mMarginDrawable.draw(canvas);
            } else {
                f17 = f18;
            }
            if (f16 > scrollX + r2) {
                return;
            }
            i18++;
            f18 = f17;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) throws Resources.NotFoundException {
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            this.mIsBeingDragged = false;
            this.mIsUnableToDrag = false;
            this.mIgnoreGutter = false;
            this.mActivePointerId = -1;
            VelocityTracker velocityTracker = this.mVelocityTracker;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.mVelocityTracker = null;
            }
            return false;
        }
        if (action != 0) {
            if (this.mIsBeingDragged) {
                return true;
            }
            if (this.mIsUnableToDrag) {
                return false;
            }
        }
        if (action == 0) {
            float x16 = motionEvent.getX();
            this.mInitialMotionX = x16;
            this.mLastMotionX = x16;
            float y16 = motionEvent.getY();
            this.mInitialMotionY = y16;
            this.mLastMotionY = y16;
            this.mActivePointerId = motionEvent.getPointerId(0);
            this.mIsUnableToDrag = false;
            this.mScroller.computeScrollOffset();
            if (this.mScrollState != 2 || Math.abs(this.mScroller.getFinalX() - this.mScroller.getCurrX()) <= this.mCloseEnough) {
                a(false);
                this.mIsBeingDragged = false;
            } else {
                this.mScroller.abortAnimation();
                this.mPopulatePending = false;
                populate();
                this.mIsBeingDragged = true;
                setScrollState(1);
            }
        } else if (action == 2) {
            int i16 = this.mActivePointerId;
            if (i16 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i16);
                float x17 = motionEvent.getX(iFindPointerIndex);
                float f16 = x17 - this.mLastMotionX;
                float fAbs = Math.abs(f16);
                float y17 = motionEvent.getY(iFindPointerIndex);
                float fAbs2 = Math.abs(y17 - this.mInitialMotionY);
                if (f16 != 0.0f && !isGutterDrag(this.mLastMotionX, f16) && !this.mIgnoreGutter && canScroll(this, false, (int) f16, (int) x17, (int) y17)) {
                    this.mLastMotionX = x17;
                    this.mLastMotionY = y17;
                    this.mIsUnableToDrag = true;
                    return false;
                }
                int i17 = this.mTouchSlop;
                if (fAbs > i17 && fAbs * 0.5f > fAbs2) {
                    this.mIsBeingDragged = true;
                    setScrollState(1);
                    this.mLastMotionX = f16 > 0.0f ? this.mInitialMotionX + this.mTouchSlop : this.mInitialMotionX - this.mTouchSlop;
                    this.mLastMotionY = y17;
                    setScrollingCacheEnabled(true);
                } else if (fAbs2 > i17) {
                    this.mIsUnableToDrag = true;
                }
                if (this.mIsBeingDragged && k(x17)) {
                    WeakHashMap weakHashMap = o1.f235921a;
                    x0.k(this);
                }
            }
        } else if (action == 6) {
            i(motionEvent);
        }
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        return this.mIsBeingDragged;
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x008e  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onLayout(boolean r19, int r20, int r21, int r22, int r23) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 284
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.mogic.WxViewPager.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) throws Resources.NotFoundException {
        LayoutParams layoutParams;
        LayoutParams layoutParams2;
        int i18;
        setMeasuredDimension(View.getDefaultSize(0, i16), View.getDefaultSize(0, i17));
        int measuredWidth = getMeasuredWidth();
        this.mGutterSize = Math.min(measuredWidth / 10, this.mDefaultGutterSize);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i19 = 0;
        while (true) {
            boolean z16 = true;
            int i26 = 1073741824;
            if (i19 >= childCount) {
                break;
            }
            View childAt = getChildAt(i19);
            if (childAt.getVisibility() != 8 && (layoutParams2 = (LayoutParams) childAt.getLayoutParams()) != null && layoutParams2.f196099a) {
                int i27 = layoutParams2.f196100b;
                int i28 = i27 & 7;
                int i29 = i27 & 112;
                boolean z17 = i29 == 48 || i29 == 80;
                if (i28 != 3 && i28 != 5) {
                    z16 = false;
                }
                int i36 = Integer.MIN_VALUE;
                if (z17) {
                    i18 = Integer.MIN_VALUE;
                    i36 = 1073741824;
                } else {
                    i18 = z16 ? 1073741824 : Integer.MIN_VALUE;
                }
                int i37 = ((ViewGroup.LayoutParams) layoutParams2).width;
                if (i37 != -2) {
                    if (i37 == -1) {
                        i37 = paddingLeft;
                    }
                    i36 = 1073741824;
                } else {
                    i37 = paddingLeft;
                }
                int i38 = ((ViewGroup.LayoutParams) layoutParams2).height;
                if (i38 == -2) {
                    i38 = measuredHeight;
                    i26 = i18;
                } else if (i38 == -1) {
                    i38 = measuredHeight;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i37, i36), View.MeasureSpec.makeMeasureSpec(i38, i26));
                if (z17) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z16) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i19++;
        }
        this.mChildWidthMeasureSpec = View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.mChildHeightMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.mInLayout = true;
        populate();
        this.mInLayout = false;
        int childCount2 = getChildCount();
        for (int i39 = 0; i39 < childCount2; i39++) {
            View childAt2 = getChildAt(i39);
            if (childAt2.getVisibility() != 8 && (((layoutParams = (LayoutParams) childAt2.getLayoutParams()) == null || !layoutParams.f196099a) && layoutParams != null)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * layoutParams.f196101c), 1073741824), this.mChildHeightMeasureSpec);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onPageScrolled(int r13, float r14, int r15) {
        /*
            r12 = this;
            int r0 = r12.mDecorChildCount
            r1 = 0
            r2 = 1
            if (r0 <= 0) goto L6b
            int r0 = r12.getScrollX()
            int r3 = r12.getPaddingLeft()
            int r4 = r12.getPaddingRight()
            int r5 = r12.getWidth()
            int r6 = r12.getChildCount()
            r7 = r1
        L1b:
            if (r7 >= r6) goto L6b
            android.view.View r8 = r12.getChildAt(r7)
            android.view.ViewGroup$LayoutParams r9 = r8.getLayoutParams()
            com.tencent.mm.ui.mogic.WxViewPager$LayoutParams r9 = (com.tencent.mm.ui.mogic.WxViewPager.LayoutParams) r9
            boolean r10 = r9.f196099a
            if (r10 != 0) goto L2c
            goto L68
        L2c:
            int r9 = r9.f196100b
            r9 = r9 & 7
            if (r9 == r2) goto L4d
            r10 = 3
            if (r9 == r10) goto L47
            r10 = 5
            if (r9 == r10) goto L3a
            r9 = r3
            goto L5c
        L3a:
            int r9 = r5 - r4
            int r10 = r8.getMeasuredWidth()
            int r9 = r9 - r10
            int r10 = r8.getMeasuredWidth()
            int r4 = r4 + r10
            goto L59
        L47:
            int r9 = r8.getWidth()
            int r9 = r9 + r3
            goto L5c
        L4d:
            int r9 = r8.getMeasuredWidth()
            int r9 = r5 - r9
            int r9 = r9 / 2
            int r9 = java.lang.Math.max(r9, r3)
        L59:
            r11 = r9
            r9 = r3
            r3 = r11
        L5c:
            int r3 = r3 + r0
            int r10 = r8.getLeft()
            int r3 = r3 - r10
            if (r3 == 0) goto L67
            r8.offsetLeftAndRight(r3)
        L67:
            r3 = r9
        L68:
            int r7 = r7 + 1
            goto L1b
        L6b:
            androidx.viewpager.widget.ViewPager$OnPageChangeListener r0 = r12.mOnPageChangeListener
            if (r0 == 0) goto L72
            r0.onPageScrolled(r13, r14, r15)
        L72:
            androidx.viewpager.widget.ViewPager$OnPageChangeListener r0 = r12.mInternalPageChangeListener
            if (r0 == 0) goto L79
            r0.onPageScrolled(r13, r14, r15)
        L79:
            java.util.List<androidx.viewpager.widget.ViewPager$OnPageChangeListener> r0 = r12.listeners
            java.util.Iterator r0 = r0.iterator()
        L7f:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L8f
            java.lang.Object r3 = r0.next()
            androidx.viewpager.widget.ViewPager$OnPageChangeListener r3 = (androidx.viewpager.widget.ViewPager.OnPageChangeListener) r3
            r3.onPageScrolled(r13, r14, r15)
            goto L7f
        L8f:
            androidx.viewpager.widget.m r13 = r12.mPageTransformer
            if (r13 == 0) goto Lc2
            int r13 = r12.getScrollX()
            int r14 = r12.getChildCount()
        L9b:
            if (r1 >= r14) goto Lc2
            android.view.View r15 = r12.getChildAt(r1)
            android.view.ViewGroup$LayoutParams r0 = r15.getLayoutParams()
            com.tencent.mm.ui.mogic.WxViewPager$LayoutParams r0 = (com.tencent.mm.ui.mogic.WxViewPager.LayoutParams) r0
            boolean r0 = r0.f196099a
            if (r0 == 0) goto Lac
            goto Lbf
        Lac:
            int r0 = r15.getLeft()
            int r0 = r0 - r13
            float r0 = (float) r0
            int r3 = r12.getClientWidth()
            float r3 = (float) r3
            float r0 = r0 / r3
            androidx.viewpager.widget.m r3 = r12.mPageTransformer
            ux3.a r3 = (ux3.a) r3
            r3.a(r15, r0)
        Lbf:
            int r1 = r1 + 1
            goto L9b
        Lc2:
            r12.mCalledSuper = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.mogic.WxViewPager.onPageScrolled(int, float, int):void");
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i16, Rect rect) {
        int i17;
        int i18;
        int i19;
        g gVarInfoForChild;
        int childCount = getChildCount();
        if ((i16 & 2) != 0) {
            i18 = childCount;
            i17 = 0;
            i19 = 1;
        } else {
            i17 = childCount - 1;
            i18 = -1;
            i19 = -1;
        }
        while (i17 != i18) {
            View childAt = getChildAt(i17);
            if (childAt.getVisibility() == 0 && (gVarInfoForChild = infoForChild(childAt)) != null && gVarInfoForChild.f276488b == this.mCurItem && childAt.requestFocus(i16, rect)) {
                return true;
            }
            i17 += i19;
        }
        return false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) throws Resources.NotFoundException {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        androidx.viewpager.widget.a aVar = this.mAdapter;
        ClassLoader classLoader = savedState.f196107f;
        if (aVar != null) {
            aVar.restoreState(savedState.f196106e, classLoader);
            setCurrentItemInternal(savedState.f196105d, false, true);
        } else {
            this.mRestoredCurItem = savedState.f196105d;
            this.mRestoredAdapterState = savedState.f196106e;
            this.mRestoredClassLoader = classLoader;
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f196105d = this.mCurItem;
        androidx.viewpager.widget.a aVar = this.mAdapter;
        if (aVar != null) {
            savedState.f196106e = aVar.saveState();
        }
        return savedState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        if (i16 != i18) {
            int i26 = this.mPageMargin;
            l(i16, i18, i26, i26);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) throws Resources.NotFoundException {
        androidx.viewpager.widget.a aVar;
        int i16;
        int iE;
        if (this.mFakeDragging) {
            return true;
        }
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (aVar = this.mAdapter) == null || aVar.getCount() == 0) {
            return false;
        }
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.mScroller.abortAnimation();
            this.mPopulatePending = false;
            populate();
            this.mIsBeingDragged = true;
            setScrollState(1);
            float x16 = motionEvent.getX();
            this.mInitialMotionX = x16;
            this.mLastMotionX = x16;
            float y16 = motionEvent.getY();
            this.mInitialMotionY = y16;
            this.mLastMotionY = y16;
            this.mActivePointerId = motionEvent.getPointerId(0);
        } else if (action != 1) {
            if (action == 2) {
                if (!this.mIsBeingDragged) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.mActivePointerId);
                    float x17 = motionEvent.getX(iFindPointerIndex);
                    float fAbs = Math.abs(x17 - this.mLastMotionX);
                    float y17 = motionEvent.getY(iFindPointerIndex);
                    float fAbs2 = Math.abs(y17 - this.mLastMotionY);
                    int i17 = this.mTouchSlop;
                    if (fAbs > i17 && fAbs > fAbs2) {
                        this.mIsBeingDragged = true;
                        float f16 = this.mInitialMotionX;
                        this.mLastMotionX = x17 - f16 > 0.0f ? f16 + i17 : f16 - i17;
                        this.mLastMotionY = y17;
                        setScrollState(1);
                        setScrollingCacheEnabled(true);
                    }
                }
                if (this.mIsBeingDragged) {
                    i = 0 | (k(motionEvent.getX(motionEvent.findPointerIndex(this.mActivePointerId))) ? 1 : 0);
                }
            } else if (action != 3) {
                if (action == 5) {
                    int actionIndex = motionEvent.getActionIndex();
                    this.mLastMotionX = motionEvent.getX(actionIndex);
                    this.mActivePointerId = motionEvent.getPointerId(actionIndex);
                } else if (action == 6) {
                    i(motionEvent);
                    this.mLastMotionX = motionEvent.getX(motionEvent.findPointerIndex(this.mActivePointerId));
                }
            } else if (this.mIsBeingDragged) {
                n(this.mCurItem, true, 0, false);
                this.mActivePointerId = -1;
                c();
                boolean zE = this.mLeftEdge.e();
                iE = this.mRightEdge.e();
                i16 = zE;
                i = i16 | iE;
            }
        } else if (this.mIsBeingDragged) {
            VelocityTracker velocityTracker = this.mVelocityTracker;
            velocityTracker.computeCurrentVelocity(1000, this.mMaximumVelocity);
            int xVelocity = (int) velocityTracker.getXVelocity(this.mActivePointerId);
            this.mPopulatePending = true;
            int clientWidth = getClientWidth();
            int scrollX = getScrollX();
            g gVarG = g();
            if (gVarG != null) {
                int i18 = gVarG.f276488b;
                float f17 = ((scrollX / clientWidth) - gVarG.f276491e) / gVarG.f276490d;
                int iFindPointerIndex2 = motionEvent.findPointerIndex(this.mActivePointerId);
                setCurrentItemInternal(b(i18, f17, xVelocity, (int) (motionEvent.getX(iFindPointerIndex2 >= 0 ? iFindPointerIndex2 : 0) - this.mInitialMotionX)), true, true, xVelocity);
            }
            this.mActivePointerId = -1;
            c();
            boolean zE2 = this.mLeftEdge.e();
            iE = this.mRightEdge.e();
            i16 = zE2;
            i = i16 | iE;
        }
        if (i != 0) {
            WeakHashMap weakHashMap = o1.f235921a;
            x0.k(this);
        }
        return true;
    }

    public boolean pageLeft() throws Resources.NotFoundException {
        int i16 = this.mCurItem;
        if (i16 <= 0) {
            return false;
        }
        setCurrentItem(i16 - 1, true);
        return true;
    }

    public boolean pageRight() throws Resources.NotFoundException {
        androidx.viewpager.widget.a aVar = this.mAdapter;
        if (aVar == null || this.mCurItem >= aVar.getCount() - 1) {
            return false;
        }
        setCurrentItem(this.mCurItem + 1, true);
        return true;
    }

    public void populate() throws Resources.NotFoundException {
        populate(this.mCurItem);
    }

    public void removeOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.listeners.remove(onPageChangeListener);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.mInLayout) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public void setAdapter(androidx.viewpager.widget.a aVar) throws Resources.NotFoundException {
        androidx.viewpager.widget.a aVar2 = this.mAdapter;
        if (aVar2 != null) {
            aVar2.unregisterDataSetObserver(this.mObserver);
            this.mAdapter.startUpdate((ViewGroup) this);
            for (int i16 = 0; i16 < this.mItems.size(); i16++) {
                g gVar = this.mItems.get(i16);
                this.mAdapter.destroyItem((ViewGroup) this, gVar.f276488b, gVar.f276487a);
            }
            this.mAdapter.finishUpdate((ViewGroup) this);
            this.mItems.clear();
            int i17 = 0;
            while (i17 < getChildCount()) {
                if (!((LayoutParams) getChildAt(i17).getLayoutParams()).f196099a) {
                    removeViewAt(i17);
                    i17--;
                }
                i17++;
            }
            scrollTo(0, 0);
        }
        this.mAdapter = aVar;
        this.mExpectedAdapterCount = 0;
        if (aVar != null) {
            if (this.mObserver == null) {
                this.mObserver = new j(this, null);
            }
            this.mAdapter.registerDataSetObserver(this.mObserver);
            this.mPopulatePending = false;
            boolean z16 = this.mFirstLayout;
            this.mFirstLayout = true;
            this.mExpectedAdapterCount = this.mAdapter.getCount();
            if (this.mRestoredCurItem < 0) {
                if (z16) {
                    requestLayout();
                    return;
                } else {
                    populate();
                    return;
                }
            }
            this.mAdapter.restoreState(this.mRestoredAdapterState, this.mRestoredClassLoader);
            setCurrentItemInternal(this.mRestoredCurItem, false, true);
            this.mRestoredCurItem = -1;
            this.mRestoredAdapterState = null;
            this.mRestoredClassLoader = null;
        }
    }

    public void setChildrenDrawingOrderEnabledCompat(boolean z16) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (this.mSetChildrenDrawingOrderEnabled == null) {
            try {
                this.mSetChildrenDrawingOrderEnabled = ViewGroup.class.getDeclaredMethod("setChildrenDrawingOrderEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
            }
        }
        try {
            Method method = this.mSetChildrenDrawingOrderEnabled;
            if (method != null) {
                method.invoke(this, Boolean.valueOf(z16));
            }
        } catch (Exception unused2) {
        }
    }

    public void setCurrentItem(int i16) throws Resources.NotFoundException {
        this.mPopulatePending = false;
        setCurrentItemInternal(i16, !this.mFirstLayout, false);
    }

    public void setCurrentItemInternal(int i16, boolean z16, boolean z17) throws Resources.NotFoundException {
        setCurrentItemInternal(i16, z16, z17, 0);
    }

    public void setCurrentItemNotify(int i16, boolean z16) throws Resources.NotFoundException {
        this.mPopulatePending = false;
        setCurrentItemInternal(i16, z16, false, 0, true);
    }

    public ViewPager.OnPageChangeListener setInternalPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        ViewPager.OnPageChangeListener onPageChangeListener2 = this.mInternalPageChangeListener;
        this.mInternalPageChangeListener = onPageChangeListener;
        return onPageChangeListener2;
    }

    public void setLastMotion(float f16, float f17) {
        this.mLastMotionX = f16;
        this.mLastMotionY = f17;
    }

    public void setOffscreenPageLimit(int i16) throws Resources.NotFoundException {
        if (i16 < 1) {
            i16 = 1;
        }
        if (i16 != this.mOffscreenPageLimit) {
            this.mOffscreenPageLimit = i16;
            populate();
        }
    }

    public void setOnAdapterChangeListener(i iVar) {
    }

    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.mOnPageChangeListener = onPageChangeListener;
    }

    public void setPageMargin(int i16) {
        int i17 = this.mPageMargin;
        this.mPageMargin = i16;
        int width = getWidth();
        l(width, width, i16, i17);
        requestLayout();
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.mMarginDrawable = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setPageTransformer(boolean z16, m mVar) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException, InvocationTargetException {
        boolean z17 = mVar != null;
        boolean z18 = z17 != (this.mPageTransformer != null);
        this.mPageTransformer = mVar;
        setChildrenDrawingOrderEnabledCompat(z17);
        if (z17) {
            this.mDrawingOrder = z16 ? 2 : 1;
        } else {
            this.mDrawingOrder = 0;
        }
        if (z18) {
            populate();
        }
    }

    public void setScroller(Scroller scroller) {
        this.mScroller = scroller;
    }

    public void setUnableDrag(boolean z16, boolean z17) {
        this.mIsUnableToDrag = z16;
        this.mIgnoreGutter = z17;
    }

    public void smoothScrollTo(int i16, int i17) throws Resources.NotFoundException {
        smoothScrollTo(i16, i17, 0);
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.mMarginDrawable;
    }

    public static class LayoutParams extends ViewGroup.LayoutParams {

        /* renamed from: a */
        public boolean f196099a;

        /* renamed from: b */
        public final int f196100b;

        /* renamed from: c */
        public float f196101c;

        /* renamed from: d */
        public boolean f196102d;

        /* renamed from: e */
        public int f196103e;

        /* renamed from: f */
        public int f196104f;

        public LayoutParams() {
            super(-1, -1);
            this.f196101c = 0.0f;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f196101c = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, WxViewPager.LAYOUT_ATTRS);
            this.f196100b = typedArrayObtainStyledAttributes.getInteger(0, 48);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* JADX WARN: Code restructure failed: missing block: B:290:0x006e, code lost:
    
        r9 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:326:0x00fe A[PHI: r8 r10 r11
  0x00fe: PHI (r8v16 int) = (r8v15 int), (r8v6 int), (r8v19 int) binds: [B:324:0x00f3, B:321:0x00dd, B:315:0x00c7] A[DONT_GENERATE, DONT_INLINE]
  0x00fe: PHI (r10v41 float) = (r10v39 float), (r10v40 float), (r10v2 float) binds: [B:324:0x00f3, B:321:0x00dd, B:315:0x00c7] A[DONT_GENERATE, DONT_INLINE]
  0x00fe: PHI (r11v27 int) = (r11v1 int), (r11v26 int), (r11v30 int) binds: [B:324:0x00f3, B:321:0x00dd, B:315:0x00c7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:352:0x015f A[PHI: r3 r12
  0x015f: PHI (r3v39 float) = (r3v37 float), (r3v38 float), (r3v36 float) binds: [B:360:0x018c, B:357:0x0172, B:350:0x0154] A[DONT_GENERATE, DONT_INLINE]
  0x015f: PHI (r12v10 int) = (r12v8 int), (r12v9 int), (r12v7 int) binds: [B:360:0x018c, B:357:0x0172, B:350:0x0154] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void populate(int r18) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 934
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.mogic.WxViewPager.populate(int):void");
    }

    public void setCurrentItemInternal(int i16, boolean z16, boolean z17, int i17) throws Resources.NotFoundException {
        setCurrentItemInternal(i16, z16, z17, i17, false);
    }

    public void smoothScrollTo(int i16, int i17, int i18) throws Resources.NotFoundException {
        int iAbs;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int i19 = i16 - scrollX;
        int i26 = i17 - scrollY;
        if (i19 == 0 && i26 == 0) {
            a(false);
            populate();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        int i27 = clientWidth / 2;
        float f16 = clientWidth;
        float f17 = i27;
        float fDistanceInfluenceForSnapDuration = f17 + (distanceInfluenceForSnapDuration(Math.min(1.0f, (Math.abs(i19) * 1.0f) / f16)) * f17);
        int iAbs2 = Math.abs(i18);
        if (iAbs2 > 0) {
            iAbs = Math.round(Math.abs(fDistanceInfluenceForSnapDuration / iAbs2) * 1000.0f) * 4;
        } else {
            iAbs = (int) (((Math.abs(i19) / ((f16 * this.mAdapter.getPageWidth(this.mCurItem)) + this.mPageMargin)) + 3.0f) * 100.0f);
        }
        this.mScroller.startScroll(scrollX, scrollY, i19, i26, Math.min(iAbs, 600));
        WeakHashMap weakHashMap = o1.f235921a;
        x0.k(this);
    }

    public void setCurrentItem(int i16, boolean z16) throws Resources.NotFoundException {
        this.mPopulatePending = false;
        setCurrentItemInternal(i16, z16, false);
    }

    public void setCurrentItemInternal(int i16, boolean z16, boolean z17, int i17, boolean z18) throws Resources.NotFoundException {
        ViewPager.OnPageChangeListener onPageChangeListener;
        ViewPager.OnPageChangeListener onPageChangeListener2;
        androidx.viewpager.widget.a aVar = this.mAdapter;
        if (aVar != null && aVar.getCount() > 0) {
            if (!z17 && this.mCurItem == i16 && this.mItems.size() != 0) {
                setScrollingCacheEnabled(false);
                return;
            }
            if (i16 < 0) {
                i16 = 0;
            } else if (i16 >= this.mAdapter.getCount()) {
                i16 = this.mAdapter.getCount() - 1;
            }
            int i18 = this.mOffscreenPageLimit;
            int i19 = this.mCurItem;
            if (i16 > i19 + i18 || i16 < i19 - i18) {
                for (int i26 = 0; i26 < this.mItems.size(); i26++) {
                    this.mItems.get(i26).f276489c = true;
                }
            }
            boolean z19 = this.mCurItem != i16;
            if (this.mFirstLayout) {
                this.mCurItem = i16;
                if ((z18 || z19) && (onPageChangeListener = this.mOnPageChangeListener) != null) {
                    onPageChangeListener.onPageSelected(i16);
                }
                if ((z18 || z19) && (onPageChangeListener2 = this.mInternalPageChangeListener) != null) {
                    onPageChangeListener2.onPageSelected(i16);
                }
                if (z18 || z19) {
                    h(i16);
                }
                requestLayout();
                return;
            }
            populate(i16);
            n(i16, z16, i17, z19);
            return;
        }
        setScrollingCacheEnabled(false);
    }

    public void setCurrentItem(int i16, boolean z16, boolean z17) throws Resources.NotFoundException {
        this.mPopulatePending = false;
        setCurrentItemInternal(i16, z16, z17);
    }

    public void setPageMarginDrawable(int i16) {
        setPageMarginDrawable(getContext().getResources().getDrawable(i16));
    }

    public WxViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mItems = new ArrayList<>();
        this.mTempItem = new g();
        this.mTempRect = new Rect();
        this.mRestoredCurItem = -1;
        this.mRestoredAdapterState = null;
        this.mRestoredClassLoader = null;
        this.mFirstOffset = -3.4028235E38f;
        this.mLastOffset = Float.MAX_VALUE;
        this.mOffscreenPageLimit = 1;
        this.mActivePointerId = -1;
        this.mFirstLayout = true;
        this.mNeedCalculatePageOffsets = false;
        this.enableChildScroll = true;
        this.mEndScrollRunnable = new f(this);
        this.mScrollState = 0;
        this.listeners = new ArrayList();
        initViewPager();
    }
}
