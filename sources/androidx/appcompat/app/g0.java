package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.f3;
import androidx.appcompat.widget.h3;
import androidx.appcompat.widget.z2;
import g4.a1;
import g4.b2;
import g4.d1;
import g4.o1;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class g0 extends o implements l0.p, LayoutInflater.Factory2 {
    public static final int[] Y = {R.attr.windowBackground};
    public View A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public e0[] f4961J;
    public e0 K;
    public boolean L;
    public boolean M;
    public boolean P;
    public b0 Q;
    public boolean R;
    public int S;
    public boolean U;
    public Rect V;
    public Rect W;
    public AppCompatViewInflater X;

    /* renamed from: e, reason: collision with root package name */
    public final Context f4962e;

    /* renamed from: f, reason: collision with root package name */
    public final Window f4963f;

    /* renamed from: g, reason: collision with root package name */
    public final Window.Callback f4964g;

    /* renamed from: h, reason: collision with root package name */
    public final Window.Callback f4965h;

    /* renamed from: i, reason: collision with root package name */
    public final n f4966i;

    /* renamed from: m, reason: collision with root package name */
    public b f4967m;

    /* renamed from: n, reason: collision with root package name */
    public MenuInflater f4968n;

    /* renamed from: o, reason: collision with root package name */
    public CharSequence f4969o;

    /* renamed from: p, reason: collision with root package name */
    public androidx.appcompat.widget.w0 f4970p;

    /* renamed from: q, reason: collision with root package name */
    public w f4971q;

    /* renamed from: r, reason: collision with root package name */
    public f0 f4972r;

    /* renamed from: s, reason: collision with root package name */
    public k0.b f4973s;

    /* renamed from: t, reason: collision with root package name */
    public ActionBarContextView f4974t;

    /* renamed from: u, reason: collision with root package name */
    public PopupWindow f4975u;

    /* renamed from: v, reason: collision with root package name */
    public Runnable f4976v;

    /* renamed from: x, reason: collision with root package name */
    public boolean f4978x;

    /* renamed from: y, reason: collision with root package name */
    public ViewGroup f4979y;

    /* renamed from: z, reason: collision with root package name */
    public TextView f4980z;

    /* renamed from: w, reason: collision with root package name */
    public b2 f4977w = null;
    public int N = -100;
    public final Runnable T = new p(this);

    public g0(Context context, Window window, n nVar) {
        int resourceId;
        Drawable drawableI = null;
        this.f4962e = context;
        this.f4963f = window;
        this.f4966i = nVar;
        Window.Callback callback = window.getCallback();
        this.f4964g = callback;
        if (callback instanceof z) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        z zVar = new z(this, callback);
        this.f4965h = zVar;
        window.setCallback(zVar);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, Y);
        if (typedArrayObtainStyledAttributes.hasValue(0) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) != 0) {
            drawableI = androidx.appcompat.widget.h0.f().i(context, resourceId, true);
        }
        if (drawableI != null) {
            window.setBackgroundDrawable(drawableI);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00da  */
    @Override // androidx.appcompat.app.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a() {
        /*
            Method dump skipped, instructions count: 348
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.g0.a():boolean");
    }

    @Override // l0.p
    public boolean b(l0.r rVar, MenuItem menuItem) {
        int length;
        int i16;
        e0 e0Var;
        Window.Callback callbackR = r();
        if (callbackR != null && !this.M) {
            l0.r rVarK = rVar.k();
            e0[] e0VarArr = this.f4961J;
            if (e0VarArr != null) {
                length = e0VarArr.length;
                i16 = 0;
            } else {
                length = 0;
                i16 = 0;
            }
            while (true) {
                if (i16 < length) {
                    e0Var = e0VarArr[i16];
                    if (e0Var != null && e0Var.f4946h == rVarK) {
                        break;
                    }
                    i16++;
                } else {
                    e0Var = null;
                    break;
                }
            }
            if (e0Var != null) {
                return callbackR.onMenuItemSelected(e0Var.f4939a, menuItem);
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x005d, code lost:
    
        if (r6 != false) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0085  */
    @Override // l0.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(l0.r r6) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.g0.c(l0.r):void");
    }

    @Override // androidx.appcompat.app.o
    public void d() {
        s();
        b bVar = this.f4967m;
        if (bVar == null || !bVar.p()) {
            this.S |= 1;
            if (this.R) {
                return;
            }
            View decorView = this.f4963f.getDecorView();
            Runnable runnable = this.T;
            WeakHashMap weakHashMap = o1.f235921a;
            g4.x0.m(decorView, runnable);
            this.R = true;
        }
    }

    @Override // androidx.appcompat.app.o
    public void e(Bundle bundle) {
        String strC;
        Window.Callback callback = this.f4964g;
        if (callback instanceof Activity) {
            try {
                Activity activity = (Activity) callback;
                try {
                    strC = s3.b0.c(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e16) {
                    throw new IllegalArgumentException(e16);
                }
            } catch (IllegalArgumentException unused) {
                strC = null;
            }
            if (strC != null) {
                b bVar = this.f4967m;
                if (bVar == null) {
                    this.U = true;
                } else {
                    bVar.A(true);
                }
            }
        }
        if (bundle == null || this.N != -100) {
            return;
        }
        this.N = bundle.getInt("appcompat:local_night_mode", -100);
    }

    @Override // androidx.appcompat.app.o
    public boolean f(int i16) {
        if (i16 == 8) {
            i16 = 108;
        } else if (i16 == 9) {
            i16 = 109;
        }
        if (this.H && i16 == 108) {
            return false;
        }
        if (this.D && i16 == 1) {
            this.D = false;
        }
        if (i16 == 1) {
            w();
            this.H = true;
            return true;
        }
        if (i16 == 2) {
            w();
            this.B = true;
            return true;
        }
        if (i16 == 5) {
            w();
            this.C = true;
            return true;
        }
        if (i16 == 10) {
            w();
            this.F = true;
            return true;
        }
        if (i16 == 108) {
            w();
            this.D = true;
            return true;
        }
        if (i16 != 109) {
            return this.f4963f.requestFeature(i16);
        }
        w();
        this.E = true;
        return true;
    }

    @Override // androidx.appcompat.app.o
    public void g(int i16) {
        p();
        ViewGroup viewGroup = (ViewGroup) this.f4979y.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f4962e).inflate(i16, viewGroup);
        this.f4964g.onContentChanged();
    }

    @Override // androidx.appcompat.app.o
    public final void h(CharSequence charSequence) {
        this.f4969o = charSequence;
        androidx.appcompat.widget.w0 w0Var = this.f4970p;
        if (w0Var != null) {
            w0Var.setWindowTitle(charSequence);
            return;
        }
        b bVar = this.f4967m;
        if (bVar != null) {
            bVar.K(charSequence);
            return;
        }
        TextView textView = this.f4980z;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0195  */
    @Override // androidx.appcompat.app.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public k0.b i(k0.a r9) {
        /*
            Method dump skipped, instructions count: 443
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.g0.i(k0.a):k0.b");
    }

    public void j(int i16, e0 e0Var, Menu menu) {
        if (menu == null) {
            if (e0Var == null && i16 >= 0) {
                e0[] e0VarArr = this.f4961J;
                if (i16 < e0VarArr.length) {
                    e0Var = e0VarArr[i16];
                }
            }
            if (e0Var != null) {
                menu = e0Var.f4946h;
            }
        }
        if ((e0Var == null || e0Var.f4951m) && !this.M) {
            this.f4964g.onPanelClosed(i16, menu);
        }
    }

    public void k(l0.r rVar) {
        androidx.appcompat.widget.q qVar;
        if (this.I) {
            return;
        }
        this.I = true;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f4970p;
        actionBarOverlayLayout.f();
        ActionMenuView actionMenuView = ((z2) actionBarOverlayLayout.f5172h).f5606a.f5337d;
        if (actionMenuView != null && (qVar = actionMenuView.f5193z) != null) {
            qVar.l();
            androidx.appcompat.widget.i iVar = qVar.B;
            if (iVar != null && iVar.b()) {
                iVar.f294877j.dismiss();
            }
        }
        Window.Callback callbackR = r();
        if (callbackR != null && !this.M) {
            callbackR.onPanelClosed(108, rVar);
        }
        this.I = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void l(androidx.appcompat.app.e0 r6, boolean r7) {
        /*
            r5 = this;
            r0 = 1
            r1 = 0
            if (r7 == 0) goto L35
            int r2 = r6.f4939a
            if (r2 != 0) goto L35
            androidx.appcompat.widget.w0 r2 = r5.f4970p
            if (r2 == 0) goto L35
            androidx.appcompat.widget.ActionBarOverlayLayout r2 = (androidx.appcompat.widget.ActionBarOverlayLayout) r2
            r2.f()
            androidx.appcompat.widget.x0 r2 = r2.f5172h
            androidx.appcompat.widget.z2 r2 = (androidx.appcompat.widget.z2) r2
            androidx.appcompat.widget.Toolbar r2 = r2.f5606a
            androidx.appcompat.widget.ActionMenuView r2 = r2.f5337d
            if (r2 == 0) goto L2c
            androidx.appcompat.widget.q r2 = r2.f5193z
            if (r2 == 0) goto L27
            boolean r2 = r2.m()
            if (r2 == 0) goto L27
            r2 = r0
            goto L28
        L27:
            r2 = r1
        L28:
            if (r2 == 0) goto L2c
            r2 = r0
            goto L2d
        L2c:
            r2 = r1
        L2d:
            if (r2 == 0) goto L35
            l0.r r6 = r6.f4946h
            r5.k(r6)
            return
        L35:
            android.content.Context r2 = r5.f4962e
            java.lang.String r3 = "window"
            java.lang.Object r2 = r2.getSystemService(r3)
            android.view.WindowManager r2 = (android.view.WindowManager) r2
            r3 = 0
            if (r2 == 0) goto L54
            boolean r4 = r6.f4951m
            if (r4 == 0) goto L54
            android.view.ViewGroup r4 = r6.f4943e
            if (r4 == 0) goto L54
            r2.removeView(r4)
            if (r7 == 0) goto L54
            int r7 = r6.f4939a
            r5.j(r7, r6, r3)
        L54:
            r6.f4949k = r1
            r6.f4950l = r1
            r6.f4951m = r1
            r6.f4944f = r3
            r6.f4952n = r0
            androidx.appcompat.app.e0 r7 = r5.K
            if (r7 != r6) goto L64
            r5.K = r3
        L64:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.g0.l(androidx.appcompat.app.e0, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m(android.view.KeyEvent r14) {
        /*
            Method dump skipped, instructions count: 418
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.g0.m(android.view.KeyEvent):boolean");
    }

    public void n(int i16) {
        e0 e0VarQ = q(i16, true);
        if (e0VarQ.f4946h != null) {
            Bundle bundle = new Bundle();
            e0VarQ.f4946h.u(bundle);
            if (bundle.size() > 0) {
                e0VarQ.f4954p = bundle;
            }
            e0VarQ.f4946h.z();
            e0VarQ.f4946h.clear();
        }
        e0VarQ.f4953o = true;
        e0VarQ.f4952n = true;
        if ((i16 == 108 || i16 == 0) && this.f4970p != null) {
            e0 e0VarQ2 = q(0, false);
            e0VarQ2.f4949k = false;
            v(e0VarQ2, null);
        }
    }

    public final void o() {
        if (this.Q == null) {
            if (t0.f5073d == null) {
                Context applicationContext = this.f4962e.getApplicationContext();
                t0.f5073d = new t0(applicationContext, (LocationManager) applicationContext.getSystemService(oa.b.LOCATION));
            }
            this.Q = new b0(this, t0.f5073d);
        }
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        if (this.X == null) {
            String string = this.f4962e.obtainStyledAttributes(g0.a.f234465k).getString(110);
            if (string == null || AppCompatViewInflater.class.getName().equals(string)) {
                this.X = new AppCompatViewInflater();
            } else {
                try {
                    this.X = (AppCompatViewInflater) Class.forName(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Throwable unused) {
                    this.X = new AppCompatViewInflater();
                }
            }
        }
        AppCompatViewInflater appCompatViewInflater = this.X;
        int i16 = f3.f5444a;
        return appCompatViewInflater.createView(view, str, context, attributeSet, false, false, true, false);
    }

    public final void p() {
        ViewGroup viewGroup;
        if (this.f4978x) {
            return;
        }
        int[] iArr = g0.a.f234465k;
        Context context = this.f4962e;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!typedArrayObtainStyledAttributes.hasValue(111)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(120, false)) {
            f(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(111, false)) {
            f(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(112, false)) {
            f(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(113, false)) {
            f(10);
        }
        this.G = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        Window window = this.f4963f;
        window.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (this.H) {
            viewGroup = this.F ? (ViewGroup) layoutInflaterFrom.inflate(com.tencent.mm.R.layout.f43995b0, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(com.tencent.mm.R.layout.f43994az, (ViewGroup) null);
            q qVar = new q(this);
            WeakHashMap weakHashMap = o1.f235921a;
            d1.u(viewGroup, qVar);
        } else if (this.G) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(com.tencent.mm.R.layout.f43985aq, (ViewGroup) null);
            this.E = false;
            this.D = false;
        } else if (this.D) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(com.tencent.mm.R.attr.f34911s, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new k0.d(context, typedValue.resourceId) : context).inflate(com.tencent.mm.R.layout.f43996b1, (ViewGroup) null);
            androidx.appcompat.widget.w0 w0Var = (androidx.appcompat.widget.w0) viewGroup.findViewById(com.tencent.mm.R.id.crd);
            this.f4970p = w0Var;
            w0Var.setWindowCallback(r());
            if (this.E) {
                ((ActionBarOverlayLayout) this.f4970p).d(109);
            }
            if (this.B) {
                ((ActionBarOverlayLayout) this.f4970p).d(2);
            }
            if (this.C) {
                ((ActionBarOverlayLayout) this.f4970p).d(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.D + ", windowActionBarOverlay: " + this.E + ", android:windowIsFloating: " + this.G + ", windowActionModeOverlay: " + this.F + ", windowNoTitle: " + this.H + " }");
        }
        if (this.f4970p == null) {
            this.f4980z = (TextView) viewGroup.findViewById(com.tencent.mm.R.id.obc);
        }
        Method method = h3.f5463a;
        try {
            Method method2 = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", new Class[0]);
            if (!method2.isAccessible()) {
                method2.setAccessible(true);
            }
            method2.invoke(viewGroup, new Object[0]);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(com.tencent.mm.R.id.f39174eg);
        ViewGroup viewGroup2 = (ViewGroup) window.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        window.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new r(this));
        this.f4979y = viewGroup;
        Window.Callback callback = this.f4964g;
        CharSequence title = callback instanceof Activity ? ((Activity) callback).getTitle() : this.f4969o;
        if (!TextUtils.isEmpty(title)) {
            androidx.appcompat.widget.w0 w0Var2 = this.f4970p;
            if (w0Var2 != null) {
                w0Var2.setWindowTitle(title);
            } else {
                b bVar = this.f4967m;
                if (bVar != null) {
                    bVar.K(title);
                } else {
                    TextView textView = this.f4980z;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.f4979y.findViewById(R.id.content);
        View decorView = window.getDecorView();
        contentFrameLayout2.f5251m.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        WeakHashMap weakHashMap2 = o1.f235921a;
        if (a1.c(contentFrameLayout2)) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        typedArrayObtainStyledAttributes2.getValue(118, contentFrameLayout2.getMinWidthMajor());
        typedArrayObtainStyledAttributes2.getValue(119, contentFrameLayout2.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes2.hasValue(116)) {
            typedArrayObtainStyledAttributes2.getValue(116, contentFrameLayout2.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(117)) {
            typedArrayObtainStyledAttributes2.getValue(117, contentFrameLayout2.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(114)) {
            typedArrayObtainStyledAttributes2.getValue(114, contentFrameLayout2.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(115)) {
            typedArrayObtainStyledAttributes2.getValue(115, contentFrameLayout2.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.f4978x = true;
        e0 e0VarQ = q(0, false);
        if (this.M || e0VarQ.f4946h != null) {
            return;
        }
        this.S |= 4096;
        if (this.R) {
            return;
        }
        g4.x0.m(window.getDecorView(), this.T);
        this.R = true;
    }

    public e0 q(int i16, boolean z16) {
        e0[] e0VarArr = this.f4961J;
        if (e0VarArr == null || e0VarArr.length <= i16) {
            e0[] e0VarArr2 = new e0[i16 + 1];
            if (e0VarArr != null) {
                System.arraycopy(e0VarArr, 0, e0VarArr2, 0, e0VarArr.length);
            }
            this.f4961J = e0VarArr2;
            e0VarArr = e0VarArr2;
        }
        e0 e0Var = e0VarArr[i16];
        if (e0Var != null) {
            return e0Var;
        }
        e0 e0Var2 = new e0(i16);
        e0VarArr[i16] = e0Var2;
        return e0Var2;
    }

    public final Window.Callback r() {
        return this.f4963f.getCallback();
    }

    public final void s() {
        p();
        if (this.D && this.f4967m == null) {
            Window.Callback callback = this.f4964g;
            if (callback instanceof Activity) {
                this.f4967m = new y0((Activity) callback, this.E);
            } else if (callback instanceof Dialog) {
                this.f4967m = new y0((Dialog) callback);
            }
            b bVar = this.f4967m;
            if (bVar != null) {
                bVar.A(this.U);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x017f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void t(androidx.appcompat.app.e0 r14, android.view.KeyEvent r15) {
        /*
            Method dump skipped, instructions count: 475
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.g0.t(androidx.appcompat.app.e0, android.view.KeyEvent):void");
    }

    public final boolean u(e0 e0Var, int i16, KeyEvent keyEvent, int i17) {
        l0.r rVar;
        boolean zPerformShortcut = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((e0Var.f4949k || v(e0Var, keyEvent)) && (rVar = e0Var.f4946h) != null) {
            zPerformShortcut = rVar.performShortcut(i16, keyEvent, i17);
        }
        if (zPerformShortcut && (i17 & 1) == 0 && this.f4970p == null) {
            l(e0Var, true);
        }
        return zPerformShortcut;
    }

    public final boolean v(e0 e0Var, KeyEvent keyEvent) {
        androidx.appcompat.widget.w0 w0Var;
        androidx.appcompat.widget.w0 w0Var2;
        Resources.Theme themeNewTheme;
        androidx.appcompat.widget.w0 w0Var3;
        androidx.appcompat.widget.w0 w0Var4;
        if (this.M) {
            return false;
        }
        if (e0Var.f4949k) {
            return true;
        }
        e0 e0Var2 = this.K;
        if (e0Var2 != null && e0Var2 != e0Var) {
            l(e0Var2, false);
        }
        Window.Callback callbackR = r();
        int i16 = e0Var.f4939a;
        if (callbackR != null) {
            e0Var.f4945g = callbackR.onCreatePanelView(i16);
        }
        boolean z16 = i16 == 0 || i16 == 108;
        if (z16 && (w0Var4 = this.f4970p) != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) w0Var4;
            actionBarOverlayLayout.f();
            ((z2) actionBarOverlayLayout.f5172h).f5618m = true;
        }
        if (e0Var.f4945g == null && (!z16 || !(this.f4967m instanceof q0))) {
            l0.r rVar = e0Var.f4946h;
            if (rVar == null || e0Var.f4953o) {
                if (rVar == null) {
                    Context context = this.f4962e;
                    if ((i16 == 0 || i16 == 108) && this.f4970p != null) {
                        TypedValue typedValue = new TypedValue();
                        Resources.Theme theme = context.getTheme();
                        theme.resolveAttribute(com.tencent.mm.R.attr.f34911s, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            themeNewTheme = context.getResources().newTheme();
                            themeNewTheme.setTo(theme);
                            themeNewTheme.applyStyle(typedValue.resourceId, true);
                            themeNewTheme.resolveAttribute(com.tencent.mm.R.attr.f34912t, typedValue, true);
                        } else {
                            theme.resolveAttribute(com.tencent.mm.R.attr.f34912t, typedValue, true);
                            themeNewTheme = null;
                        }
                        if (typedValue.resourceId != 0) {
                            if (themeNewTheme == null) {
                                themeNewTheme = context.getResources().newTheme();
                                themeNewTheme.setTo(theme);
                            }
                            themeNewTheme.applyStyle(typedValue.resourceId, true);
                        }
                        if (themeNewTheme != null) {
                            k0.d dVar = new k0.d(context, 0);
                            dVar.getTheme().setTo(themeNewTheme);
                            context = dVar;
                        }
                    }
                    l0.r rVar2 = new l0.r(context);
                    rVar2.f294949h = this;
                    l0.r rVar3 = e0Var.f4946h;
                    if (rVar2 != rVar3) {
                        if (rVar3 != null) {
                            rVar3.r(e0Var.f4947i);
                        }
                        e0Var.f4946h = rVar2;
                        l0.n nVar = e0Var.f4947i;
                        if (nVar != null) {
                            rVar2.b(nVar, rVar2.f294945d);
                        }
                    }
                    if (e0Var.f4946h == null) {
                        return false;
                    }
                }
                if (z16 && (w0Var2 = this.f4970p) != null) {
                    if (this.f4971q == null) {
                        this.f4971q = new w(this);
                    }
                    l0.r rVar4 = e0Var.f4946h;
                    w wVar = this.f4971q;
                    ActionBarOverlayLayout actionBarOverlayLayout2 = (ActionBarOverlayLayout) w0Var2;
                    actionBarOverlayLayout2.f();
                    ((z2) actionBarOverlayLayout2.f5172h).f(rVar4, wVar);
                }
                e0Var.f4946h.z();
                if (!callbackR.onCreatePanelMenu(i16, e0Var.f4946h)) {
                    l0.r rVar5 = e0Var.f4946h;
                    if (rVar5 != null) {
                        if (rVar5 != null) {
                            rVar5.r(e0Var.f4947i);
                        }
                        e0Var.f4946h = null;
                    }
                    if (z16 && (w0Var = this.f4970p) != null) {
                        w wVar2 = this.f4971q;
                        ActionBarOverlayLayout actionBarOverlayLayout3 = (ActionBarOverlayLayout) w0Var;
                        actionBarOverlayLayout3.f();
                        ((z2) actionBarOverlayLayout3.f5172h).f(null, wVar2);
                    }
                    return false;
                }
                e0Var.f4953o = false;
            }
            e0Var.f4946h.z();
            Bundle bundle = e0Var.f4954p;
            if (bundle != null) {
                e0Var.f4946h.s(bundle);
                e0Var.f4954p = null;
            }
            if (!callbackR.onPreparePanel(0, e0Var.f4945g, e0Var.f4946h)) {
                if (z16 && (w0Var3 = this.f4970p) != null) {
                    w wVar3 = this.f4971q;
                    ActionBarOverlayLayout actionBarOverlayLayout4 = (ActionBarOverlayLayout) w0Var3;
                    actionBarOverlayLayout4.f();
                    ((z2) actionBarOverlayLayout4.f5172h).f(null, wVar3);
                }
                e0Var.f4946h.y();
                return false;
            }
            e0Var.f4946h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
            e0Var.f4946h.y();
        }
        e0Var.f4949k = true;
        e0Var.f4950l = false;
        this.K = e0Var;
        return true;
    }

    public final void w() {
        if (this.f4978x) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
