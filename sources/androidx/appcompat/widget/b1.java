package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.tencent.mm.R;
import java.lang.reflect.Field;

/* loaded from: classes12.dex */
public class b1 extends ListView {

    /* renamed from: d */
    public final Rect f5379d;

    /* renamed from: e */
    public int f5380e;

    /* renamed from: f */
    public int f5381f;

    /* renamed from: g */
    public int f5382g;

    /* renamed from: h */
    public int f5383h;

    /* renamed from: i */
    public int f5384i;

    /* renamed from: m */
    public final Field f5385m;

    /* renamed from: n */
    public z0 f5386n;

    /* renamed from: o */
    public boolean f5387o;

    /* renamed from: p */
    public final boolean f5388p;

    /* renamed from: q */
    public boolean f5389q;

    /* renamed from: r */
    public androidx.core.widget.k f5390r;

    /* renamed from: s */
    public a1 f5391s;

    public b1(Context context, boolean z16) throws NoSuchFieldException, SecurityException {
        super(context, null, R.attr.e8);
        this.f5379d = new Rect();
        this.f5380e = 0;
        this.f5381f = 0;
        this.f5382g = 0;
        this.f5383h = 0;
        this.f5388p = z16;
        setCacheColorHint(0);
        try {
            Field declaredField = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
            this.f5385m = declaredField;
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException unused) {
        }
    }

    public int b(int i16, int i17, int i18, int i19, int i26) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        getListPaddingLeft();
        getListPaddingRight();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int measuredHeight = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        int i27 = 0;
        int i28 = 0;
        int i29 = 0;
        View view = null;
        while (i27 < count) {
            int itemViewType = adapter.getItemViewType(i27);
            if (itemViewType != i28) {
                view = null;
                i28 = itemViewType;
            }
            view = adapter.getView(i27, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i36 = layoutParams.height;
            view.measure(i16, i36 > 0 ? View.MeasureSpec.makeMeasureSpec(i36, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i27 > 0) {
                measuredHeight += dividerHeight;
            }
            measuredHeight += view.getMeasuredHeight();
            if (measuredHeight >= i19) {
                return (i26 < 0 || i27 <= i26 || i29 <= 0 || measuredHeight == i19) ? i19 : i29;
            }
            if (i26 >= 0 && i27 >= i26) {
                i29 = measuredHeight;
            }
            i27++;
        }
        return measuredHeight;
    }

    /* JADX WARN: Removed duplicated region for block: B:150:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean c(android.view.MotionEvent r17, int r18) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 357
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.b1.c(android.view.MotionEvent, int):boolean");
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Drawable selector;
        Rect rect = this.f5379d;
        if (!rect.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(rect);
            selector.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        if (this.f5391s != null) {
            return;
        }
        super.drawableStateChanged();
        z0 z0Var = this.f5386n;
        if (z0Var != null) {
            z0Var.f5604e = true;
        }
        Drawable selector = getSelector();
        if (selector != null && this.f5389q && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean hasFocus() {
        return this.f5388p || super.hasFocus();
    }

    @Override // android.view.View
    public boolean hasWindowFocus() {
        return this.f5388p || super.hasWindowFocus();
    }

    @Override // android.view.View
    public boolean isFocused() {
        return this.f5388p || super.isFocused();
    }

    @Override // android.view.View
    public boolean isInTouchMode() {
        return (this.f5388p && this.f5387o) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.f5391s = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        if (Build.VERSION.SDK_INT < 26) {
            return super.onHoverEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f5391s == null) {
            a1 a1Var = new a1(this);
            this.f5391s = a1Var;
            post(a1Var);
        }
        boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked == 9 || actionMasked == 7) {
            int iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
            if (iPointToPosition != -1 && iPointToPosition != getSelectedItemPosition()) {
                View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
                if (childAt.isEnabled()) {
                    setSelectionFromTop(iPointToPosition, childAt.getTop() - getTop());
                }
                Drawable selector = getSelector();
                if (selector != null && this.f5389q && isPressed()) {
                    selector.setState(getDrawableState());
                }
            }
        } else {
            setSelection(-1);
        }
        return zOnHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f5384i = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        a1 a1Var = this.f5391s;
        if (a1Var != null) {
            b1 b1Var = a1Var.f5368d;
            b1Var.f5391s = null;
            b1Var.removeCallbacks(a1Var);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListSelectionHidden(boolean z16) {
        this.f5387o = z16;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        z0 z0Var = drawable != null ? new z0(drawable) : null;
        this.f5386n = z0Var;
        super.setSelector(z0Var);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f5380e = rect.left;
        this.f5381f = rect.top;
        this.f5382g = rect.right;
        this.f5383h = rect.bottom;
    }
}
