package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import com.tencent.mm.R;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class ListPopupWindow implements l0.k0 {
    public static final Method F;
    public static final Method G;
    public static final Method H;
    public final Handler A;
    public final Rect B;
    public Rect C;
    public boolean D;
    public final PopupWindow E;

    /* renamed from: d */
    public final Context f5270d;

    /* renamed from: e */
    public ListAdapter f5271e;

    /* renamed from: f */
    public b1 f5272f;

    /* renamed from: g */
    public final int f5273g;

    /* renamed from: h */
    public int f5274h;

    /* renamed from: i */
    public int f5275i;

    /* renamed from: m */
    public int f5276m;

    /* renamed from: n */
    public final int f5277n;

    /* renamed from: o */
    public boolean f5278o;

    /* renamed from: p */
    public boolean f5279p;

    /* renamed from: q */
    public boolean f5280q;

    /* renamed from: r */
    public int f5281r;

    /* renamed from: s */
    public final int f5282s;

    /* renamed from: t */
    public DataSetObserver f5283t;

    /* renamed from: u */
    public View f5284u;

    /* renamed from: v */
    public AdapterView.OnItemClickListener f5285v;

    /* renamed from: w */
    public final l1 f5286w;

    /* renamed from: x */
    public final k1 f5287x;

    /* renamed from: y */
    public final j1 f5288y;

    /* renamed from: z */
    public final h1 f5289z;

    static {
        try {
            F = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
        } catch (NoSuchMethodException unused) {
        }
        try {
            G = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", View.class, Integer.TYPE, Boolean.TYPE);
        } catch (NoSuchMethodException unused2) {
        }
        try {
            H = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
        } catch (NoSuchMethodException unused3) {
        }
    }

    public ListPopupWindow(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.gj);
    }

    public b1 c(Context context, boolean z16) {
        return new b1(context, z16);
    }

    public void d(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.f5283t;
        if (dataSetObserver == null) {
            this.f5283t = new i1(this);
        } else {
            ListAdapter listAdapter2 = this.f5271e;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f5271e = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f5283t);
        }
        b1 b1Var = this.f5272f;
        if (b1Var != null) {
            b1Var.setAdapter(this.f5271e);
        }
    }

    @Override // l0.k0
    public void dismiss() {
        PopupWindow popupWindow = this.E;
        popupWindow.dismiss();
        popupWindow.setContentView(null);
        this.f5272f = null;
        this.A.removeCallbacks(this.f5286w);
    }

    public void e(int i16) {
        Drawable background = this.E.getBackground();
        if (background == null) {
            this.f5274h = i16;
            return;
        }
        Rect rect = this.B;
        background.getPadding(rect);
        this.f5274h = rect.left + rect.right + i16;
    }

    @Override // l0.k0
    public ListView getListView() {
        return this.f5272f;
    }

    @Override // l0.k0
    public boolean isShowing() {
        return this.E.isShowing();
    }

    @Override // l0.k0
    public void show() {
        int paddingTop;
        int maxAvailableHeight;
        b1 b1Var;
        b1 b1Var2 = this.f5272f;
        PopupWindow popupWindow = this.E;
        Context context = this.f5270d;
        if (b1Var2 == null) {
            b1 b1VarC = c(context, !this.D);
            this.f5272f = b1VarC;
            b1VarC.setAdapter(this.f5271e);
            this.f5272f.setOnItemClickListener(this.f5285v);
            this.f5272f.setFocusable(true);
            this.f5272f.setFocusableInTouchMode(true);
            this.f5272f.setOnItemSelectedListener(new g1(this));
            this.f5272f.setOnScrollListener(this.f5288y);
            popupWindow.setContentView(this.f5272f);
        }
        Drawable background = popupWindow.getBackground();
        Rect rect = this.B;
        if (background != null) {
            background.getPadding(rect);
            int i16 = rect.top;
            paddingTop = rect.bottom + i16;
            if (!this.f5278o) {
                this.f5276m = -i16;
            }
        } else {
            rect.setEmpty();
            paddingTop = 0;
        }
        boolean z16 = popupWindow.getInputMethodMode() == 2;
        View view = this.f5284u;
        int i17 = this.f5276m;
        Method method = G;
        if (method != null) {
            try {
                maxAvailableHeight = ((Integer) method.invoke(popupWindow, view, Integer.valueOf(i17), Boolean.valueOf(z16))).intValue();
            } catch (Exception unused) {
            }
        } else {
            maxAvailableHeight = popupWindow.getMaxAvailableHeight(view, i17);
        }
        int i18 = this.f5273g;
        if (i18 != -1) {
            int i19 = this.f5274h;
            maxAvailableHeight = this.f5272f.b(i19 != -2 ? i19 != -1 ? View.MeasureSpec.makeMeasureSpec(i19, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE), 0, -1, maxAvailableHeight + 0, -1);
            paddingTop = maxAvailableHeight > 0 ? paddingTop + this.f5272f.getPaddingTop() + this.f5272f.getPaddingBottom() + 0 : 0;
        }
        int i26 = maxAvailableHeight + paddingTop;
        boolean z17 = popupWindow.getInputMethodMode() == 2;
        androidx.core.widget.r.d(popupWindow, this.f5277n);
        if (popupWindow.isShowing()) {
            View view2 = this.f5284u;
            WeakHashMap weakHashMap = g4.o1.f235921a;
            if (g4.a1.b(view2)) {
                int width = this.f5274h;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = this.f5284u.getWidth();
                }
                if (i18 == -1) {
                    i18 = z17 ? i26 : -1;
                    if (z17) {
                        popupWindow.setWidth(this.f5274h == -1 ? -1 : 0);
                        popupWindow.setHeight(0);
                    } else {
                        popupWindow.setWidth(this.f5274h == -1 ? -1 : 0);
                        popupWindow.setHeight(-1);
                    }
                } else if (i18 == -2) {
                    i18 = i26;
                }
                popupWindow.setOutsideTouchable(true);
                View view3 = this.f5284u;
                int i27 = this.f5275i;
                int i28 = this.f5276m;
                if (width < 0) {
                    width = -1;
                }
                popupWindow.update(view3, i27, i28, width, i18 < 0 ? -1 : i18);
                return;
            }
            return;
        }
        int width2 = this.f5274h;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = this.f5284u.getWidth();
        }
        if (i18 == -1) {
            i18 = -1;
        } else if (i18 == -2) {
            i18 = i26;
        }
        popupWindow.setWidth(width2);
        popupWindow.setHeight(i18);
        Method method2 = F;
        if (method2 != null) {
            try {
                method2.invoke(popupWindow, Boolean.TRUE);
            } catch (Exception unused2) {
            }
        }
        popupWindow.setOutsideTouchable(true);
        popupWindow.setTouchInterceptor(this.f5287x);
        if (this.f5280q) {
            androidx.core.widget.r.c(popupWindow, this.f5279p);
        }
        Method method3 = H;
        if (method3 != null) {
            try {
                method3.invoke(popupWindow, this.C);
            } catch (Exception unused3) {
            }
        }
        androidx.core.widget.q.a(popupWindow, this.f5284u, this.f5275i, this.f5276m, this.f5281r);
        this.f5272f.setSelection(-1);
        if ((!this.D || this.f5272f.isInTouchMode()) && (b1Var = this.f5272f) != null) {
            b1Var.setListSelectionHidden(true);
            b1Var.requestLayout();
        }
        if (this.D) {
            return;
        }
        this.A.post(this.f5289z);
    }

    public ListPopupWindow(Context context, AttributeSet attributeSet, int i16) {
        this(context, attributeSet, i16, 0);
    }

    public ListPopupWindow(Context context, AttributeSet attributeSet, int i16, int i17) {
        this.f5273g = -2;
        this.f5274h = -2;
        this.f5277n = 1002;
        this.f5281r = 0;
        this.f5282s = Integer.MAX_VALUE;
        this.f5286w = new l1(this);
        this.f5287x = new k1(this);
        this.f5288y = new j1(this);
        this.f5289z = new h1(this);
        this.B = new Rect();
        this.f5270d = context;
        this.A = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g0.a.f234470p, i16, i17);
        this.f5275i = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.f5276m = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f5278o = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        AppCompatPopupWindow appCompatPopupWindow = new AppCompatPopupWindow(context, attributeSet, i16, i17);
        this.E = appCompatPopupWindow;
        appCompatPopupWindow.setInputMethodMode(1);
    }
}
