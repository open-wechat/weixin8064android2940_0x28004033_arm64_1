package androidx.appcompat.widget;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.R;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class d3 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {

    /* renamed from: p, reason: collision with root package name */
    public static d3 f5408p;

    /* renamed from: q, reason: collision with root package name */
    public static d3 f5409q;

    /* renamed from: d, reason: collision with root package name */
    public final View f5410d;

    /* renamed from: e, reason: collision with root package name */
    public final CharSequence f5411e;

    /* renamed from: f, reason: collision with root package name */
    public final int f5412f;

    /* renamed from: g, reason: collision with root package name */
    public final Runnable f5413g = new b3(this);

    /* renamed from: h, reason: collision with root package name */
    public final Runnable f5414h = new c3(this);

    /* renamed from: i, reason: collision with root package name */
    public int f5415i;

    /* renamed from: m, reason: collision with root package name */
    public int f5416m;

    /* renamed from: n, reason: collision with root package name */
    public e3 f5417n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f5418o;

    public d3(View view, CharSequence charSequence) {
        this.f5410d = view;
        this.f5411e = charSequence;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
        Method method = g4.r1.f235940a;
        this.f5412f = Build.VERSION.SDK_INT >= 28 ? g4.q1.a(viewConfiguration) : viewConfiguration.getScaledTouchSlop() / 2;
        this.f5415i = Integer.MAX_VALUE;
        this.f5416m = Integer.MAX_VALUE;
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    public static void b(d3 d3Var) {
        d3 d3Var2 = f5408p;
        if (d3Var2 != null) {
            d3Var2.f5410d.removeCallbacks(d3Var2.f5413g);
        }
        f5408p = d3Var;
        if (d3Var != null) {
            d3Var.f5410d.postDelayed(d3Var.f5413g, ViewConfiguration.getLongPressTimeout());
        }
    }

    public void a() {
        d3 d3Var = f5409q;
        View view = this.f5410d;
        if (d3Var == this) {
            f5409q = null;
            e3 e3Var = this.f5417n;
            if (e3Var != null) {
                View view2 = e3Var.f5428b;
                if (view2.getParent() != null) {
                    ((WindowManager) e3Var.f5427a.getSystemService("window")).removeView(view2);
                }
                this.f5417n = null;
                this.f5415i = Integer.MAX_VALUE;
                this.f5416m = Integer.MAX_VALUE;
                view.removeOnAttachStateChangeListener(this);
            }
        }
        if (f5408p == this) {
            b(null);
        }
        view.removeCallbacks(this.f5414h);
    }

    public void c(boolean z16) {
        int height;
        int i16;
        String str;
        int i17;
        String str2;
        long longPressTimeout;
        long j16;
        long j17;
        WeakHashMap weakHashMap = g4.o1.f235921a;
        View view = this.f5410d;
        if (g4.a1.b(view)) {
            b(null);
            d3 d3Var = f5409q;
            if (d3Var != null) {
                d3Var.a();
            }
            f5409q = this;
            this.f5418o = z16;
            e3 e3Var = new e3(view.getContext());
            this.f5417n = e3Var;
            int width = this.f5415i;
            int i18 = this.f5416m;
            boolean z17 = this.f5418o;
            View view2 = e3Var.f5428b;
            boolean z18 = view2.getParent() != null;
            Context context = e3Var.f5427a;
            if (z18) {
                if (view2.getParent() != null) {
                    ((WindowManager) context.getSystemService("window")).removeView(view2);
                }
            }
            e3Var.f5429c.setText(this.f5411e);
            WindowManager.LayoutParams layoutParams = e3Var.f5430d;
            layoutParams.token = view.getApplicationWindowToken();
            int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.ace);
            if (view.getWidth() < dimensionPixelOffset) {
                width = view.getWidth() / 2;
            }
            if (view.getHeight() >= dimensionPixelOffset) {
                int dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(R.dimen.acd);
                height = i18 + dimensionPixelOffset2;
                i16 = i18 - dimensionPixelOffset2;
            } else {
                height = view.getHeight();
                i16 = 0;
            }
            layoutParams.gravity = 49;
            int dimensionPixelOffset3 = context.getResources().getDimensionPixelOffset(z17 ? R.dimen.ach : R.dimen.acg);
            View rootView = view.getRootView();
            ViewGroup.LayoutParams layoutParams2 = rootView.getLayoutParams();
            if (!(layoutParams2 instanceof WindowManager.LayoutParams) || ((WindowManager.LayoutParams) layoutParams2).type != 2) {
                Context context2 = view.getContext();
                while (true) {
                    if (!(context2 instanceof ContextWrapper)) {
                        break;
                    }
                    if (context2 instanceof Activity) {
                        rootView = ((Activity) context2).getWindow().getDecorView();
                        break;
                    }
                    context2 = ((ContextWrapper) context2).getBaseContext();
                }
            }
            if (rootView == null) {
                str2 = "window";
            } else {
                Rect rect = e3Var.f5431e;
                rootView.getWindowVisibleDisplayFrame(rect);
                if (rect.left >= 0 || rect.top >= 0) {
                    str = "window";
                    i17 = 0;
                } else {
                    Resources resources = context.getResources();
                    str = "window";
                    int identifier = resources.getIdentifier("status_bar_height", "dimen", Platform.ANDROID);
                    int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
                    DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                    i17 = 0;
                    rect.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
                }
                int[] iArr = e3Var.f5433g;
                rootView.getLocationOnScreen(iArr);
                int[] iArr2 = e3Var.f5432f;
                view.getLocationOnScreen(iArr2);
                int i19 = iArr2[i17] - iArr[i17];
                iArr2[i17] = i19;
                iArr2[1] = iArr2[1] - iArr[1];
                layoutParams.x = (i19 + width) - (rootView.getWidth() / 2);
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i17, i17);
                view2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredHeight = view2.getMeasuredHeight();
                int i26 = iArr2[1];
                int i27 = ((i16 + i26) - dimensionPixelOffset3) - measuredHeight;
                int i28 = i26 + height + dimensionPixelOffset3;
                if (z17) {
                    if (i27 >= 0) {
                        layoutParams.y = i27;
                    } else {
                        layoutParams.y = i28;
                    }
                } else if (measuredHeight + i28 <= rect.height()) {
                    layoutParams.y = i28;
                } else {
                    layoutParams.y = i27;
                }
                str2 = str;
            }
            ((WindowManager) context.getSystemService(str2)).addView(view2, layoutParams);
            view.addOnAttachStateChangeListener(this);
            if (this.f5418o) {
                j17 = 2500;
            } else {
                if ((g4.x0.g(view) & 1) == 1) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j16 = 3000;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j16 = 15000;
                }
                j17 = j16 - longPressTimeout;
            }
            Runnable runnable = this.f5414h;
            view.removeCallbacks(runnable);
            view.postDelayed(runnable, j17);
        }
    }

    @Override // android.view.View.OnHoverListener
    public boolean onHover(View view, MotionEvent motionEvent) {
        boolean z16;
        if (this.f5417n != null && this.f5418o) {
            return false;
        }
        View view2 = this.f5410d;
        AccessibilityManager accessibilityManager = (AccessibilityManager) view2.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                this.f5415i = Integer.MAX_VALUE;
                this.f5416m = Integer.MAX_VALUE;
                a();
            }
        } else if (view2.isEnabled() && this.f5417n == null) {
            int x16 = (int) motionEvent.getX();
            int y16 = (int) motionEvent.getY();
            int iAbs = Math.abs(x16 - this.f5415i);
            int i16 = this.f5412f;
            if (iAbs > i16 || Math.abs(y16 - this.f5416m) > i16) {
                this.f5415i = x16;
                this.f5416m = y16;
                z16 = true;
            } else {
                z16 = false;
            }
            if (z16) {
                b(this);
            }
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        this.f5415i = view.getWidth() / 2;
        this.f5416m = view.getHeight() / 2;
        c(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        a();
    }
}
