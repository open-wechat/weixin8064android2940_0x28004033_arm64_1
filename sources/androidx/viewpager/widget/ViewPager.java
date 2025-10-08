package androidx.viewpager.widget;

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
import android.widget.EdgeEffect;
import android.widget.Scroller;
import androidx.customview.view.AbsSavedState;
import g4.d1;
import g4.o1;
import g4.x0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class ViewPager extends ViewGroup {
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
    private static final String TAG = "ViewPager";
    private static final boolean USE_CACHE = false;
    private int mActivePointerId;
    a mAdapter;
    private List<l> mAdapterChangeListeners;
    private int mBottomPageBounds;
    private boolean mCalledSuper;
    private int mChildHeightMeasureSpec;
    private int mChildWidthMeasureSpec;
    private int mCloseEnough;
    int mCurItem;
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
    private boolean mInLayout;
    private float mInitialMotionX;
    private float mInitialMotionY;
    private OnPageChangeListener mInternalPageChangeListener;
    private boolean mIsBeingDragged;
    private boolean mIsScrollStarted;
    private boolean mIsUnableToDrag;
    private final ArrayList<ItemInfo> mItems;
    private float mLastMotionX;
    private float mLastMotionY;
    private float mLastOffset;
    private EdgeEffect mLeftEdge;
    private Drawable mMarginDrawable;
    private int mMaximumVelocity;
    private int mMinimumVelocity;
    private boolean mNeedCalculatePageOffsets;
    private n mObserver;
    private int mOffscreenPageLimit;
    private OnPageChangeListener mOnPageChangeListener;
    private List<OnPageChangeListener> mOnPageChangeListeners;
    private int mPageMargin;
    private m mPageTransformer;
    private int mPageTransformerLayerType;
    private boolean mPopulatePending;
    private Parcelable mRestoredAdapterState;
    private ClassLoader mRestoredClassLoader;
    private int mRestoredCurItem;
    private EdgeEffect mRightEdge;
    private int mScrollState;
    private Scroller mScroller;
    private boolean mScrollingCacheEnabled;
    private final ItemInfo mTempItem;
    private final Rect mTempRect;
    private int mTopPageBounds;
    private int mTouchSlop;
    private VelocityTracker mVelocityTracker;
    static final int[] LAYOUT_ATTRS = {R.attr.layout_gravity};
    private static final Comparator<ItemInfo> COMPARATOR = new f();
    private static final Interpolator sInterpolator = new g();
    private static final q sPositionComparator = new q();

    public static class ItemInfo {
        Object object;
        float offset;
        int position;
        boolean scrolling;
        float widthFactor;
    }

    /* loaded from: classes4.dex */
    public interface OnPageChangeListener {
        void onPageScrollStateChanged(int i16);

        void onPageScrolled(int i16, float f16, int i17);

        void onPageSelected(int i16);
    }

    /* loaded from: classes10.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new o();

        /* renamed from: f */
        public int f8111f;

        /* renamed from: g */
        public Parcelable f8112g;

        /* renamed from: h */
        public final ClassLoader f8113h;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.f8111f = parcel.readInt();
            this.f8112g = parcel.readParcelable(classLoader);
            this.f8113h = classLoader;
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.f8111f + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeParcelable(this.f6787d, i16);
            parcel.writeInt(this.f8111f);
            parcel.writeParcelable(this.f8112g, i16);
        }
    }

    public ViewPager(Context context) {
        super(context);
        this.mItems = new ArrayList<>();
        this.mTempItem = new ItemInfo();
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
        this.mEndScrollRunnable = new h(this);
        this.mScrollState = 0;
        initViewPager();
    }

    private void f(MotionEvent motionEvent) {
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

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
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
            if (!this.mScroller.isFinished()) {
                this.mScroller.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.mScroller.getCurrX();
                int currY = this.mScroller.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        g(currX);
                    }
                }
            }
        }
        this.mPopulatePending = false;
        for (int i16 = 0; i16 < this.mItems.size(); i16++) {
            ItemInfo itemInfo = this.mItems.get(i16);
            if (itemInfo.scrolling) {
                itemInfo.scrolling = false;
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
        ItemInfo itemInfoInfoForChild;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i18 = 0; i18 < getChildCount(); i18++) {
                View childAt = getChildAt(i18);
                if (childAt.getVisibility() == 0 && (itemInfoInfoForChild = infoForChild(childAt)) != null && itemInfoInfoForChild.position == this.mCurItem) {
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

    public ItemInfo addNewItem(int i16, int i17) {
        ItemInfo itemInfo = new ItemInfo();
        itemInfo.position = i16;
        itemInfo.object = this.mAdapter.instantiateItem((ViewGroup) this, i16);
        itemInfo.widthFactor = this.mAdapter.getPageWidth(i16);
        if (i17 < 0 || i17 >= this.mItems.size()) {
            this.mItems.add(itemInfo);
        } else {
            this.mItems.add(i17, itemInfo);
        }
        return itemInfo;
    }

    public void addOnAdapterChangeListener(l lVar) {
        if (this.mAdapterChangeListeners == null) {
            this.mAdapterChangeListeners = new ArrayList();
        }
        this.mAdapterChangeListeners.add(lVar);
    }

    public void addOnPageChangeListener(OnPageChangeListener onPageChangeListener) {
        if (this.mOnPageChangeListeners == null) {
            this.mOnPageChangeListeners = new ArrayList();
        }
        this.mOnPageChangeListeners.add(onPageChangeListener);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> arrayList) {
        ItemInfo itemInfoInfoForChild;
        for (int i16 = 0; i16 < getChildCount(); i16++) {
            View childAt = getChildAt(i16);
            if (childAt.getVisibility() == 0 && (itemInfoInfoForChild = infoForChild(childAt)) != null && itemInfoInfoForChild.position == this.mCurItem) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i16, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        boolean z16 = layoutParams2.f8105a | (view.getClass().getAnnotation(j.class) != null);
        layoutParams2.f8105a = z16;
        if (!this.mInLayout) {
            super.addView(view, i16, layoutParams);
        } else {
            if (z16) {
                throw new IllegalStateException("Cannot add pager decor view during layout");
            }
            layoutParams2.f8108d = true;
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
                zRequestFocus = (viewFindFocus == null || d(this.mTempRect, viewFindNextFocus).left < d(this.mTempRect, viewFindFocus).left) ? viewFindNextFocus.requestFocus() : pageLeft();
            } else if (i16 == 66) {
                zRequestFocus = (viewFindFocus == null || d(this.mTempRect, viewFindNextFocus).left > d(this.mTempRect, viewFindFocus).left) ? viewFindNextFocus.requestFocus() : pageRight();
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
            i16 += (int) (f16 + (i16 >= this.mCurItem ? 0.4f : 0.6f));
        } else if (i17 <= 0) {
            i16++;
        }
        if (this.mItems.size() <= 0) {
            return i16;
        }
        return Math.max(this.mItems.get(0).position, Math.min(i16, this.mItems.get(r4.size() - 1).position));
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

    public final void c(int i16) {
        OnPageChangeListener onPageChangeListener = this.mOnPageChangeListener;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageSelected(i16);
        }
        List<OnPageChangeListener> list = this.mOnPageChangeListeners;
        if (list != null) {
            int size = list.size();
            for (int i17 = 0; i17 < size; i17++) {
                OnPageChangeListener onPageChangeListener2 = this.mOnPageChangeListeners.get(i17);
                if (onPageChangeListener2 != null) {
                    onPageChangeListener2.onPageSelected(i16);
                }
            }
        }
        OnPageChangeListener onPageChangeListener3 = this.mInternalPageChangeListener;
        if (onPageChangeListener3 != null) {
            onPageChangeListener3.onPageSelected(i16);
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
                if (i26 >= childAt.getLeft() && i26 < childAt.getRight() && (i19 = i18 + scrollY) >= childAt.getTop() && i19 < childAt.getBottom() && canScroll(childAt, true, i16, i26 - childAt.getLeft(), i19 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z16 && view.canScrollHorizontally(-i16);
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

    public void clearOnPageChangeListeners() {
        List<OnPageChangeListener> list = this.mOnPageChangeListeners;
        if (list != null) {
            list.clear();
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        this.mIsScrollStarted = true;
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
            if (!g(currX)) {
                this.mScroller.abortAnimation();
                scrollTo(0, currY);
            }
        }
        WeakHashMap weakHashMap = o1.f235921a;
        x0.k(this);
    }

    public final Rect d(Rect rect, View view) {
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

    void dataSetChanged() throws Resources.NotFoundException {
        int count = this.mAdapter.getCount();
        this.mExpectedAdapterCount = count;
        boolean z16 = this.mItems.size() < (this.mOffscreenPageLimit * 2) + 1 && this.mItems.size() < count;
        int iMax = this.mCurItem;
        int i16 = 0;
        boolean z17 = false;
        while (i16 < this.mItems.size()) {
            ItemInfo itemInfo = this.mItems.get(i16);
            int itemPosition = this.mAdapter.getItemPosition(itemInfo.object);
            if (itemPosition != -1) {
                if (itemPosition == -2) {
                    this.mItems.remove(i16);
                    i16--;
                    if (!z17) {
                        this.mAdapter.startUpdate((ViewGroup) this);
                        z17 = true;
                    }
                    this.mAdapter.destroyItem((ViewGroup) this, itemInfo.position, itemInfo.object);
                    int i17 = this.mCurItem;
                    if (i17 == itemInfo.position) {
                        iMax = Math.max(0, Math.min(i17, count - 1));
                    }
                } else {
                    int i18 = itemInfo.position;
                    if (i18 != itemPosition) {
                        if (i18 == this.mCurItem) {
                            iMax = itemPosition;
                        }
                        itemInfo.position = itemPosition;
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
                if (!layoutParams.f8105a) {
                    layoutParams.f8107c = 0.0f;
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
        ItemInfo itemInfoInfoForChild;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            if (childAt.getVisibility() == 0 && (itemInfoInfoForChild = infoForChild(childAt)) != null && itemInfoInfoForChild.position == this.mCurItem && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    float distanceInfluenceForSnapDuration(float f16) {
        return (float) Math.sin((f16 - 0.5f) * 0.47123894f);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        a aVar;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean zDraw = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (aVar = this.mAdapter) != null && aVar.getCount() > 1)) {
            if (!this.mLeftEdge.isFinished()) {
                int iSave = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((-height) + getPaddingTop(), this.mFirstOffset * width);
                this.mLeftEdge.setSize(height, width);
                zDraw = false | this.mLeftEdge.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            if (!this.mRightEdge.isFinished()) {
                int iSave2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.mLastOffset + 1.0f)) * width2);
                this.mRightEdge.setSize(height2, width2);
                zDraw |= this.mRightEdge.draw(canvas);
                canvas.restoreToCount(iSave2);
            }
        } else {
            this.mLeftEdge.finish();
            this.mRightEdge.finish();
        }
        if (zDraw) {
            WeakHashMap weakHashMap = o1.f235921a;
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

    public final ItemInfo e() {
        int i16;
        int clientWidth = getClientWidth();
        float f16 = 0.0f;
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f17 = clientWidth > 0 ? this.mPageMargin / clientWidth : 0.0f;
        int i17 = 0;
        boolean z16 = true;
        ItemInfo itemInfo = null;
        int i18 = -1;
        float f18 = 0.0f;
        while (i17 < this.mItems.size()) {
            ItemInfo itemInfo2 = this.mItems.get(i17);
            if (!z16 && itemInfo2.position != (i16 = i18 + 1)) {
                itemInfo2 = this.mTempItem;
                itemInfo2.offset = f16 + f18 + f17;
                itemInfo2.position = i16;
                itemInfo2.widthFactor = this.mAdapter.getPageWidth(i16);
                i17--;
            }
            ItemInfo itemInfo3 = itemInfo2;
            f16 = itemInfo3.offset;
            float f19 = itemInfo3.widthFactor + f16 + f17;
            if (!z16 && scrollX < f16) {
                return itemInfo;
            }
            if (scrollX < f19 || i17 == this.mItems.size() - 1) {
                return itemInfo3;
            }
            int i19 = itemInfo3.position;
            float f26 = itemInfo3.widthFactor;
            i17++;
            z16 = false;
            i18 = i19;
            f18 = f26;
            itemInfo = itemInfo3;
        }
        return itemInfo;
    }

    public void endFakeDrag() throws Resources.NotFoundException {
        if (!this.mFakeDragging) {
            throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
        }
        if (this.mAdapter != null) {
            VelocityTracker velocityTracker = this.mVelocityTracker;
            velocityTracker.computeCurrentVelocity(1000, this.mMaximumVelocity);
            int xVelocity = (int) velocityTracker.getXVelocity(this.mActivePointerId);
            this.mPopulatePending = true;
            int clientWidth = getClientWidth();
            int scrollX = getScrollX();
            ItemInfo itemInfoE = e();
            setCurrentItemInternal(b(itemInfoE.position, ((scrollX / clientWidth) - itemInfoE.offset) / itemInfoE.widthFactor, xVelocity, (int) (this.mLastMotionX - this.mInitialMotionX)), true, true, xVelocity);
        }
        this.mIsBeingDragged = false;
        this.mIsUnableToDrag = false;
        VelocityTracker velocityTracker2 = this.mVelocityTracker;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
            this.mVelocityTracker = null;
        }
        this.mFakeDragging = false;
    }

    public boolean executeKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 21) {
                return keyEvent.hasModifiers(2) ? pageLeft() : arrowScroll(17);
            }
            if (keyCode == 22) {
                return keyEvent.hasModifiers(2) ? pageRight() : arrowScroll(66);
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

    public void fakeDragBy(float f16) {
        if (!this.mFakeDragging) {
            throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
        }
        if (this.mAdapter == null) {
            return;
        }
        this.mLastMotionX += f16;
        float scrollX = getScrollX() - f16;
        float clientWidth = getClientWidth();
        float f17 = this.mFirstOffset * clientWidth;
        float f18 = this.mLastOffset * clientWidth;
        ItemInfo itemInfo = this.mItems.get(0);
        ItemInfo itemInfo2 = this.mItems.get(r4.size() - 1);
        if (itemInfo.position != 0) {
            f17 = itemInfo.offset * clientWidth;
        }
        if (itemInfo2.position != this.mAdapter.getCount() - 1) {
            f18 = itemInfo2.offset * clientWidth;
        }
        if (scrollX < f17) {
            scrollX = f17;
        } else if (scrollX > f18) {
            scrollX = f18;
        }
        int i16 = (int) scrollX;
        this.mLastMotionX += scrollX - i16;
        scrollTo(i16, getScrollY());
        g(i16);
        MotionEvent motionEventObtain = MotionEvent.obtain(this.mFakeDragBeginTime, SystemClock.uptimeMillis(), 2, this.mLastMotionX, 0.0f, 0);
        this.mVelocityTracker.addMovement(motionEventObtain);
        motionEventObtain.recycle();
    }

    public final boolean g(int i16) {
        if (this.mItems.size() == 0) {
            if (this.mFirstLayout) {
                return false;
            }
            this.mCalledSuper = false;
            onPageScrolled(0, 0.0f, 0);
            if (this.mCalledSuper) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        ItemInfo itemInfoE = e();
        int clientWidth = getClientWidth();
        int i17 = this.mPageMargin;
        int i18 = clientWidth + i17;
        float f16 = clientWidth;
        int i19 = itemInfoE.position;
        float f17 = ((i16 / f16) - itemInfoE.offset) / (itemInfoE.widthFactor + (i17 / f16));
        this.mCalledSuper = false;
        onPageScrolled(i19, f17, (int) (i18 * f17));
        if (this.mCalledSuper) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public a getAdapter() {
        return this.mAdapter;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i16, int i17) {
        if (this.mDrawingOrder == 2) {
            i17 = (i16 - 1) - i17;
        }
        return ((LayoutParams) this.mDrawingOrderedChildren.get(i17).getLayoutParams()).f8110f;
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

    public final boolean h(float f16) {
        boolean z16;
        boolean z17;
        float f17 = this.mLastMotionX - f16;
        this.mLastMotionX = f16;
        float scrollX = getScrollX() + f17;
        float clientWidth = getClientWidth();
        float f18 = this.mFirstOffset * clientWidth;
        float f19 = this.mLastOffset * clientWidth;
        boolean z18 = false;
        ItemInfo itemInfo = this.mItems.get(0);
        ArrayList<ItemInfo> arrayList = this.mItems;
        ItemInfo itemInfo2 = arrayList.get(arrayList.size() - 1);
        if (itemInfo.position != 0) {
            f18 = itemInfo.offset * clientWidth;
            z16 = false;
        } else {
            z16 = true;
        }
        if (itemInfo2.position != this.mAdapter.getCount() - 1) {
            f19 = itemInfo2.offset * clientWidth;
            z17 = false;
        } else {
            z17 = true;
        }
        if (scrollX < f18) {
            if (z16) {
                this.mLeftEdge.onPull(Math.abs(f18 - scrollX) / clientWidth);
                z18 = true;
            }
            scrollX = f18;
        } else if (scrollX > f19) {
            if (z17) {
                this.mRightEdge.onPull(Math.abs(scrollX - f19) / clientWidth);
                z18 = true;
            }
            scrollX = f19;
        }
        int i16 = (int) scrollX;
        this.mLastMotionX += scrollX - i16;
        scrollTo(i16, getScrollY());
        g(i16);
        return z18;
    }

    public final void i(int i16, int i17, int i18, int i19) {
        if (i17 > 0 && !this.mItems.isEmpty()) {
            if (!this.mScroller.isFinished()) {
                this.mScroller.setFinalX(getCurrentItem() * getClientWidth());
                return;
            } else {
                scrollTo((int) ((getScrollX() / (((i17 - getPaddingLeft()) - getPaddingRight()) + i19)) * (((i16 - getPaddingLeft()) - getPaddingRight()) + i18)), getScrollY());
                return;
            }
        }
        ItemInfo itemInfoInfoForPosition = infoForPosition(this.mCurItem);
        int iMin = (int) ((itemInfoInfoForPosition != null ? Math.min(itemInfoInfoForPosition.offset, this.mLastOffset) : 0.0f) * ((i16 - getPaddingLeft()) - getPaddingRight()));
        if (iMin != getScrollX()) {
            a(false);
            scrollTo(iMin, getScrollY());
        }
    }

    public ItemInfo infoForAnyChild(View view) {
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

    public ItemInfo infoForChild(View view) {
        for (int i16 = 0; i16 < this.mItems.size(); i16++) {
            ItemInfo itemInfo = this.mItems.get(i16);
            if (this.mAdapter.isViewFromObject(view, itemInfo.object)) {
                return itemInfo;
            }
        }
        return null;
    }

    public ItemInfo infoForPosition(int i16) {
        for (int i17 = 0; i17 < this.mItems.size(); i17++) {
            ItemInfo itemInfo = this.mItems.get(i17);
            if (itemInfo.position == i16) {
                return itemInfo;
            }
        }
        return null;
    }

    void initViewPager() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.mScroller = new Scroller(context, sInterpolator);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f16 = context.getResources().getDisplayMetrics().density;
        this.mTouchSlop = viewConfiguration.getScaledPagingTouchSlop();
        this.mMinimumVelocity = (int) (400.0f * f16);
        this.mMaximumVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        this.mLeftEdge = new EdgeEffect(context);
        this.mRightEdge = new EdgeEffect(context);
        this.mFlingDistance = (int) (25.0f * f16);
        this.mCloseEnough = (int) (2.0f * f16);
        this.mDefaultGutterSize = (int) (f16 * 16.0f);
        o1.l(this, new k(this));
        if (x0.c(this) == 0) {
            x0.s(this, 1);
        }
        d1.u(this, new i(this));
    }

    public boolean isFakeDragging() {
        return this.mFakeDragging;
    }

    public final boolean j() {
        this.mActivePointerId = -1;
        this.mIsBeingDragged = false;
        this.mIsUnableToDrag = false;
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.mVelocityTracker = null;
        }
        this.mLeftEdge.onRelease();
        this.mRightEdge.onRelease();
        return this.mLeftEdge.isFinished() || this.mRightEdge.isFinished();
    }

    public final void k(int i16, boolean z16, int i17, boolean z17) throws Resources.NotFoundException {
        ItemInfo itemInfoInfoForPosition = infoForPosition(i16);
        int clientWidth = itemInfoInfoForPosition != null ? (int) (getClientWidth() * Math.max(this.mFirstOffset, Math.min(itemInfoInfoForPosition.offset, this.mLastOffset))) : 0;
        if (z16) {
            smoothScrollTo(clientWidth, 0, i17);
            if (z17) {
                c(i16);
                return;
            }
            return;
        }
        if (z17) {
            c(i16);
        }
        a(false);
        scrollTo(clientWidth, 0);
        g(clientWidth);
    }

    public final void l() {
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
        Scroller scroller = this.mScroller;
        if (scroller != null && !scroller.isFinished()) {
            this.mScroller.abortAnimation();
        }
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
        ItemInfo itemInfo = this.mItems.get(0);
        float f19 = itemInfo.offset;
        int size = this.mItems.size();
        int i18 = itemInfo.position;
        int i19 = this.mItems.get(size - 1).position;
        while (i18 < i19) {
            while (true) {
                i16 = itemInfo.position;
                if (i18 <= i16 || i17 >= size) {
                    break;
                }
                i17++;
                itemInfo = this.mItems.get(i17);
            }
            if (i18 == i16) {
                float f26 = itemInfo.offset;
                float f27 = itemInfo.widthFactor;
                f16 = (f26 + f27) * width;
                f19 = f26 + f27 + f18;
            } else {
                float pageWidth = this.mAdapter.getPageWidth(i18);
                f16 = (f19 + pageWidth) * width;
                f19 += pageWidth + f18;
            }
            if (this.mPageMargin + f16 > scrollX) {
                f17 = f18;
                this.mMarginDrawable.setBounds(Math.round(f16), this.mTopPageBounds, Math.round(this.mPageMargin + f16), this.mBottomPageBounds);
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
            j();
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
            this.mIsScrollStarted = true;
            this.mScroller.computeScrollOffset();
            if (this.mScrollState != 2 || Math.abs(this.mScroller.getFinalX() - this.mScroller.getCurrX()) <= this.mCloseEnough) {
                a(false);
                this.mIsBeingDragged = false;
            } else {
                this.mScroller.abortAnimation();
                this.mPopulatePending = false;
                populate();
                this.mIsBeingDragged = true;
                ViewParent parent = getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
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
                if (f16 != 0.0f) {
                    float f17 = this.mLastMotionX;
                    if (!((f17 < ((float) this.mGutterSize) && f16 > 0.0f) || (f17 > ((float) (getWidth() - this.mGutterSize)) && f16 < 0.0f)) && canScroll(this, false, (int) f16, (int) x17, (int) y17)) {
                        this.mLastMotionX = x17;
                        this.mLastMotionY = y17;
                        this.mIsUnableToDrag = true;
                        return false;
                    }
                }
                float f18 = this.mTouchSlop;
                if (fAbs > f18 && fAbs * 0.5f > fAbs2) {
                    this.mIsBeingDragged = true;
                    ViewParent parent2 = getParent();
                    if (parent2 != null) {
                        parent2.requestDisallowInterceptTouchEvent(true);
                    }
                    setScrollState(1);
                    float f19 = this.mInitialMotionX;
                    float f26 = this.mTouchSlop;
                    this.mLastMotionX = f16 > 0.0f ? f19 + f26 : f19 - f26;
                    this.mLastMotionY = y17;
                    setScrollingCacheEnabled(true);
                } else if (fAbs2 > f18) {
                    this.mIsUnableToDrag = true;
                }
                if (this.mIsBeingDragged && h(x17)) {
                    WeakHashMap weakHashMap = o1.f235921a;
                    x0.k(this);
                }
            }
        } else if (action == 6) {
            f(motionEvent);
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onLayout(boolean, int, int, int, int):void");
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
            if (childAt.getVisibility() != 8 && (layoutParams2 = (LayoutParams) childAt.getLayoutParams()) != null && layoutParams2.f8105a) {
                int i27 = layoutParams2.f8106b;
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
            if (childAt2.getVisibility() != 8 && ((layoutParams = (LayoutParams) childAt2.getLayoutParams()) == null || !layoutParams.f8105a)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * layoutParams.f8107c), 1073741824), this.mChildHeightMeasureSpec);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0064  */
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
            androidx.viewpager.widget.ViewPager$LayoutParams r9 = (androidx.viewpager.widget.ViewPager.LayoutParams) r9
            boolean r10 = r9.f8105a
            if (r10 != 0) goto L2c
            goto L68
        L2c:
            int r9 = r9.f8106b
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
            java.util.List<androidx.viewpager.widget.ViewPager$OnPageChangeListener> r0 = r12.mOnPageChangeListeners
            if (r0 == 0) goto L8d
            int r0 = r0.size()
            r3 = r1
        L7b:
            if (r3 >= r0) goto L8d
            java.util.List<androidx.viewpager.widget.ViewPager$OnPageChangeListener> r4 = r12.mOnPageChangeListeners
            java.lang.Object r4 = r4.get(r3)
            androidx.viewpager.widget.ViewPager$OnPageChangeListener r4 = (androidx.viewpager.widget.ViewPager.OnPageChangeListener) r4
            if (r4 == 0) goto L8a
            r4.onPageScrolled(r13, r14, r15)
        L8a:
            int r3 = r3 + 1
            goto L7b
        L8d:
            androidx.viewpager.widget.ViewPager$OnPageChangeListener r0 = r12.mInternalPageChangeListener
            if (r0 == 0) goto L94
            r0.onPageScrolled(r13, r14, r15)
        L94:
            androidx.viewpager.widget.m r13 = r12.mPageTransformer
            if (r13 == 0) goto Lc7
            int r13 = r12.getScrollX()
            int r14 = r12.getChildCount()
        La0:
            if (r1 >= r14) goto Lc7
            android.view.View r15 = r12.getChildAt(r1)
            android.view.ViewGroup$LayoutParams r0 = r15.getLayoutParams()
            androidx.viewpager.widget.ViewPager$LayoutParams r0 = (androidx.viewpager.widget.ViewPager.LayoutParams) r0
            boolean r0 = r0.f8105a
            if (r0 == 0) goto Lb1
            goto Lc4
        Lb1:
            int r0 = r15.getLeft()
            int r0 = r0 - r13
            float r0 = (float) r0
            int r3 = r12.getClientWidth()
            float r3 = (float) r3
            float r0 = r0 / r3
            androidx.viewpager.widget.m r3 = r12.mPageTransformer
            ux3.a r3 = (ux3.a) r3
            r3.a(r15, r0)
        Lc4:
            int r1 = r1 + 1
            goto La0
        Lc7:
            r12.mCalledSuper = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onPageScrolled(int, float, int):void");
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i16, Rect rect) {
        int i17;
        int i18;
        int i19;
        ItemInfo itemInfoInfoForChild;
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
            if (childAt.getVisibility() == 0 && (itemInfoInfoForChild = infoForChild(childAt)) != null && itemInfoInfoForChild.position == this.mCurItem && childAt.requestFocus(i16, rect)) {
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
        super.onRestoreInstanceState(savedState.f6787d);
        a aVar = this.mAdapter;
        ClassLoader classLoader = savedState.f8113h;
        if (aVar != null) {
            aVar.restoreState(savedState.f8112g, classLoader);
            setCurrentItemInternal(savedState.f8111f, false, true);
        } else {
            this.mRestoredCurItem = savedState.f8111f;
            this.mRestoredAdapterState = savedState.f8112g;
            this.mRestoredClassLoader = classLoader;
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f8111f = this.mCurItem;
        a aVar = this.mAdapter;
        if (aVar != null) {
            savedState.f8112g = aVar.saveState();
        }
        return savedState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        if (i16 != i18) {
            int i26 = this.mPageMargin;
            i(i16, i18, i26, i26);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x00e2  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r8) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 360
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onTouchEvent(android.view.MotionEvent):boolean");
    }

    boolean pageLeft() throws Resources.NotFoundException {
        int i16 = this.mCurItem;
        if (i16 <= 0) {
            return false;
        }
        setCurrentItem(i16 - 1, true);
        return true;
    }

    boolean pageRight() throws Resources.NotFoundException {
        a aVar = this.mAdapter;
        if (aVar == null || this.mCurItem >= aVar.getCount() - 1) {
            return false;
        }
        setCurrentItem(this.mCurItem + 1, true);
        return true;
    }

    void populate() throws Resources.NotFoundException {
        populate(this.mCurItem);
    }

    public void removeOnAdapterChangeListener(l lVar) {
        List<l> list = this.mAdapterChangeListeners;
        if (list != null) {
            list.remove(lVar);
        }
    }

    public void removeOnPageChangeListener(OnPageChangeListener onPageChangeListener) {
        List<OnPageChangeListener> list = this.mOnPageChangeListeners;
        if (list != null) {
            list.remove(onPageChangeListener);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.mInLayout) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public void setAdapter(a aVar) throws Resources.NotFoundException {
        a aVar2 = this.mAdapter;
        if (aVar2 != null) {
            aVar2.setViewPagerObserver(null);
            this.mAdapter.startUpdate((ViewGroup) this);
            for (int i16 = 0; i16 < this.mItems.size(); i16++) {
                ItemInfo itemInfo = this.mItems.get(i16);
                this.mAdapter.destroyItem((ViewGroup) this, itemInfo.position, itemInfo.object);
            }
            this.mAdapter.finishUpdate((ViewGroup) this);
            this.mItems.clear();
            int i17 = 0;
            while (i17 < getChildCount()) {
                if (!((LayoutParams) getChildAt(i17).getLayoutParams()).f8105a) {
                    removeViewAt(i17);
                    i17--;
                }
                i17++;
            }
            this.mCurItem = 0;
            scrollTo(0, 0);
        }
        a aVar3 = this.mAdapter;
        this.mAdapter = aVar;
        this.mExpectedAdapterCount = 0;
        if (aVar != null) {
            if (this.mObserver == null) {
                this.mObserver = new n(this);
            }
            this.mAdapter.setViewPagerObserver(this.mObserver);
            this.mPopulatePending = false;
            boolean z16 = this.mFirstLayout;
            this.mFirstLayout = true;
            this.mExpectedAdapterCount = this.mAdapter.getCount();
            if (this.mRestoredCurItem >= 0) {
                this.mAdapter.restoreState(this.mRestoredAdapterState, this.mRestoredClassLoader);
                setCurrentItemInternal(this.mRestoredCurItem, false, true);
                this.mRestoredCurItem = -1;
                this.mRestoredAdapterState = null;
                this.mRestoredClassLoader = null;
            } else if (z16) {
                requestLayout();
            } else {
                populate();
            }
        }
        List<l> list = this.mAdapterChangeListeners;
        if (list == null || list.isEmpty()) {
            return;
        }
        int size = this.mAdapterChangeListeners.size();
        for (int i18 = 0; i18 < size; i18++) {
            this.mAdapterChangeListeners.get(i18).a(this, aVar3, aVar);
        }
    }

    public void setCurrentItem(int i16) throws Resources.NotFoundException {
        this.mPopulatePending = false;
        setCurrentItemInternal(i16, !this.mFirstLayout, false);
    }

    void setCurrentItemInternal(int i16, boolean z16, boolean z17) throws Resources.NotFoundException {
        setCurrentItemInternal(i16, z16, z17, 0);
    }

    OnPageChangeListener setInternalPageChangeListener(OnPageChangeListener onPageChangeListener) {
        OnPageChangeListener onPageChangeListener2 = this.mInternalPageChangeListener;
        this.mInternalPageChangeListener = onPageChangeListener;
        return onPageChangeListener2;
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

    @Deprecated
    public void setOnPageChangeListener(OnPageChangeListener onPageChangeListener) {
        this.mOnPageChangeListener = onPageChangeListener;
    }

    public void setPageMargin(int i16) {
        int i17 = this.mPageMargin;
        this.mPageMargin = i16;
        int width = getWidth();
        i(width, width, i16, i17);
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

    public void setPageTransformer(boolean z16, m mVar) throws Resources.NotFoundException {
        setPageTransformer(z16, mVar, 2);
    }

    void setScrollState(int i16) {
        if (this.mScrollState == i16) {
            return;
        }
        this.mScrollState = i16;
        if (this.mPageTransformer != null) {
            boolean z16 = i16 != 0;
            int childCount = getChildCount();
            for (int i17 = 0; i17 < childCount; i17++) {
                getChildAt(i17).setLayerType(z16 ? this.mPageTransformerLayerType : 0, null);
            }
        }
        OnPageChangeListener onPageChangeListener = this.mOnPageChangeListener;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrollStateChanged(i16);
        }
        List<OnPageChangeListener> list = this.mOnPageChangeListeners;
        if (list != null) {
            int size = list.size();
            for (int i18 = 0; i18 < size; i18++) {
                OnPageChangeListener onPageChangeListener2 = this.mOnPageChangeListeners.get(i18);
                if (onPageChangeListener2 != null) {
                    onPageChangeListener2.onPageScrollStateChanged(i16);
                }
            }
        }
        OnPageChangeListener onPageChangeListener3 = this.mInternalPageChangeListener;
        if (onPageChangeListener3 != null) {
            onPageChangeListener3.onPageScrollStateChanged(i16);
        }
    }

    void smoothScrollTo(int i16, int i17) throws Resources.NotFoundException {
        smoothScrollTo(i16, i17, 0);
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.mMarginDrawable;
    }

    public static class LayoutParams extends ViewGroup.LayoutParams {

        /* renamed from: a */
        public boolean f8105a;

        /* renamed from: b */
        public final int f8106b;

        /* renamed from: c */
        public float f8107c;

        /* renamed from: d */
        public boolean f8108d;

        /* renamed from: e */
        public int f8109e;

        /* renamed from: f */
        public int f8110f;

        public LayoutParams() {
            super(-1, -1);
            this.f8107c = 0.0f;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f8107c = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ViewPager.LAYOUT_ATTRS);
            this.f8106b = typedArrayObtainStyledAttributes.getInteger(0, 48);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* JADX WARN: Code restructure failed: missing block: B:279:0x0066, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:315:0x00f6 A[PHI: r7 r10 r15
  0x00f6: PHI (r7v19 int) = (r7v18 int), (r7v6 int), (r7v22 int) binds: [B:313:0x00eb, B:310:0x00d5, B:304:0x00bf] A[DONT_GENERATE, DONT_INLINE]
  0x00f6: PHI (r10v39 int) = (r10v1 int), (r10v38 int), (r10v42 int) binds: [B:313:0x00eb, B:310:0x00d5, B:304:0x00bf] A[DONT_GENERATE, DONT_INLINE]
  0x00f6: PHI (r15v7 float) = (r15v5 float), (r15v6 float), (r15v4 float) binds: [B:313:0x00eb, B:310:0x00d5, B:304:0x00bf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0156 A[PHI: r3 r12
  0x0156: PHI (r3v41 float) = (r3v39 float), (r3v40 float), (r3v38 float) binds: [B:349:0x0183, B:346:0x0169, B:339:0x014b] A[DONT_GENERATE, DONT_INLINE]
  0x0156: PHI (r12v8 int) = (r12v6 int), (r12v7 int), (r12v5 int) binds: [B:349:0x0183, B:346:0x0169, B:339:0x014b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void populate(int r18) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 918
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.populate(int):void");
    }

    void setCurrentItemInternal(int i16, boolean z16, boolean z17, int i17) throws Resources.NotFoundException {
        a aVar = this.mAdapter;
        if (aVar == null || aVar.getCount() <= 0) {
            setScrollingCacheEnabled(false);
            return;
        }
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
                this.mItems.get(i26).scrolling = true;
            }
        }
        boolean z18 = this.mCurItem != i16;
        if (!this.mFirstLayout) {
            populate(i16);
            k(i16, z16, i17, z18);
        } else {
            this.mCurItem = i16;
            if (z18) {
                c(i16);
            }
            requestLayout();
        }
    }

    public void setPageTransformer(boolean z16, m mVar, int i16) throws Resources.NotFoundException {
        boolean z17 = mVar != null;
        boolean z18 = z17 != (this.mPageTransformer != null);
        this.mPageTransformer = mVar;
        setChildrenDrawingOrderEnabled(z17);
        if (z17) {
            this.mDrawingOrder = z16 ? 2 : 1;
            this.mPageTransformerLayerType = i16;
        } else {
            this.mDrawingOrder = 0;
        }
        if (z18) {
            populate();
        }
    }

    void smoothScrollTo(int i16, int i17, int i18) throws Resources.NotFoundException {
        int scrollX;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        Scroller scroller = this.mScroller;
        if ((scroller == null || scroller.isFinished()) ? false : true) {
            scrollX = this.mIsScrollStarted ? this.mScroller.getCurrX() : this.mScroller.getStartX();
            this.mScroller.abortAnimation();
            setScrollingCacheEnabled(false);
        } else {
            scrollX = getScrollX();
        }
        int i19 = scrollX;
        int scrollY = getScrollY();
        int i26 = i16 - i19;
        int i27 = i17 - scrollY;
        if (i26 == 0 && i27 == 0) {
            a(false);
            populate();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        int i28 = clientWidth / 2;
        float f16 = clientWidth;
        float f17 = i28;
        float fDistanceInfluenceForSnapDuration = f17 + (distanceInfluenceForSnapDuration(Math.min(1.0f, (Math.abs(i26) * 1.0f) / f16)) * f17);
        int iAbs = Math.abs(i18);
        int iMin = Math.min(iAbs > 0 ? Math.round(Math.abs(fDistanceInfluenceForSnapDuration / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i26) / ((f16 * this.mAdapter.getPageWidth(this.mCurItem)) + this.mPageMargin)) + 1.0f) * 100.0f), 600);
        this.mIsScrollStarted = false;
        this.mScroller.startScroll(i19, scrollY, i26, i27, iMin);
        WeakHashMap weakHashMap = o1.f235921a;
        x0.k(this);
    }

    public void setCurrentItem(int i16, boolean z16) throws Resources.NotFoundException {
        this.mPopulatePending = false;
        setCurrentItemInternal(i16, z16, false);
    }

    public void setPageMarginDrawable(int i16) {
        Context context = getContext();
        Object obj = u3.j.f369215a;
        setPageMarginDrawable(u3.e.b(context, i16));
    }

    public ViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mItems = new ArrayList<>();
        this.mTempItem = new ItemInfo();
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
        this.mEndScrollRunnable = new h(this);
        this.mScrollState = 0;
        initViewPager();
    }
}
