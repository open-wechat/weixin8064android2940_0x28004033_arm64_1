package g4;

import android.graphics.Rect;
import android.os.Build;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Objects;

/* loaded from: classes12.dex */
public class o2 extends t2 {

    /* renamed from: h, reason: collision with root package name */
    public static boolean f235924h;

    /* renamed from: i, reason: collision with root package name */
    public static Method f235925i;

    /* renamed from: j, reason: collision with root package name */
    public static Class f235926j;

    /* renamed from: k, reason: collision with root package name */
    public static Field f235927k;

    /* renamed from: l, reason: collision with root package name */
    public static Field f235928l;

    /* renamed from: c, reason: collision with root package name */
    public final WindowInsets f235929c;

    /* renamed from: d, reason: collision with root package name */
    public x3.d[] f235930d;

    /* renamed from: e, reason: collision with root package name */
    public x3.d f235931e;

    /* renamed from: f, reason: collision with root package name */
    public v2 f235932f;

    /* renamed from: g, reason: collision with root package name */
    public x3.d f235933g;

    public o2(v2 v2Var, WindowInsets windowInsets) {
        super(v2Var);
        this.f235931e = null;
        this.f235929c = windowInsets;
    }

    private x3.d u(int i16, boolean z16) {
        x3.d dVarA = x3.d.f419667e;
        for (int i17 = 1; i17 <= 256; i17 <<= 1) {
            if ((i16 & i17) != 0) {
                x3.d dVarV = v(i17, z16);
                dVarA = x3.d.a(Math.max(dVarA.f419668a, dVarV.f419668a), Math.max(dVarA.f419669b, dVarV.f419669b), Math.max(dVarA.f419670c, dVarV.f419670c), Math.max(dVarA.f419671d, dVarV.f419671d));
            }
        }
        return dVarA;
    }

    private x3.d w() {
        v2 v2Var = this.f235932f;
        return v2Var != null ? v2Var.f235962a.j() : x3.d.f419667e;
    }

    private x3.d x(View view) throws IllegalAccessException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (Build.VERSION.SDK_INT >= 30) {
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }
        if (!f235924h) {
            z();
        }
        Method method = f235925i;
        if (method != null && f235926j != null && f235927k != null) {
            try {
                Object objInvoke = method.invoke(view, new Object[0]);
                if (objInvoke == null) {
                    return null;
                }
                Rect rect = (Rect) f235927k.get(f235928l.get(objInvoke));
                if (rect != null) {
                    return x3.d.a(rect.left, rect.top, rect.right, rect.bottom);
                }
                return null;
            } catch (ReflectiveOperationException e16) {
                e16.getMessage();
            }
        }
        return null;
    }

    private static void z() throws ClassNotFoundException, SecurityException {
        try {
            f235925i = View.class.getDeclaredMethod("getViewRootImpl", new Class[0]);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            f235926j = cls;
            f235927k = cls.getDeclaredField("mVisibleInsets");
            f235928l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            f235927k.setAccessible(true);
            f235928l.setAccessible(true);
        } catch (ReflectiveOperationException e16) {
            e16.getMessage();
        }
        f235924h = true;
    }

    @Override // g4.t2
    public void d(View view) throws IllegalAccessException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        x3.d dVarX = x(view);
        if (dVarX == null) {
            dVarX = x3.d.f419667e;
        }
        r(dVarX);
    }

    @Override // g4.t2
    public void e(v2 v2Var) {
        v2Var.f235962a.s(this.f235932f);
        v2Var.f235962a.r(this.f235933g);
    }

    @Override // g4.t2
    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return Objects.equals(this.f235933g, ((o2) obj).f235933g);
        }
        return false;
    }

    @Override // g4.t2
    public x3.d g(int i16) {
        return u(i16, false);
    }

    @Override // g4.t2
    public x3.d h(int i16) {
        return u(i16, true);
    }

    @Override // g4.t2
    public final x3.d l() {
        if (this.f235931e == null) {
            WindowInsets windowInsets = this.f235929c;
            this.f235931e = x3.d.a(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.f235931e;
    }

    @Override // g4.t2
    public boolean o() {
        return this.f235929c.isRound();
    }

    @Override // g4.t2
    public boolean p(int i16) {
        for (int i17 = 1; i17 <= 256; i17 <<= 1) {
            if ((i16 & i17) != 0 && !y(i17)) {
                return false;
            }
        }
        return true;
    }

    @Override // g4.t2
    public void q(x3.d[] dVarArr) {
        this.f235930d = dVarArr;
    }

    @Override // g4.t2
    public void r(x3.d dVar) {
        this.f235933g = dVar;
    }

    @Override // g4.t2
    public void s(v2 v2Var) {
        this.f235932f = v2Var;
    }

    public x3.d v(int i16, boolean z16) {
        x3.d dVarJ;
        int i17;
        if (i16 == 1) {
            return z16 ? x3.d.a(0, Math.max(w().f419669b, l().f419669b), 0, 0) : x3.d.a(0, l().f419669b, 0, 0);
        }
        if (i16 == 2) {
            if (z16) {
                x3.d dVarW = w();
                x3.d dVarJ2 = j();
                return x3.d.a(Math.max(dVarW.f419668a, dVarJ2.f419668a), 0, Math.max(dVarW.f419670c, dVarJ2.f419670c), Math.max(dVarW.f419671d, dVarJ2.f419671d));
            }
            x3.d dVarL = l();
            v2 v2Var = this.f235932f;
            dVarJ = v2Var != null ? v2Var.f235962a.j() : null;
            int iMin = dVarL.f419671d;
            if (dVarJ != null) {
                iMin = Math.min(iMin, dVarJ.f419671d);
            }
            return x3.d.a(dVarL.f419668a, 0, dVarL.f419670c, iMin);
        }
        x3.d dVar = x3.d.f419667e;
        if (i16 == 8) {
            x3.d[] dVarArr = this.f235930d;
            dVarJ = dVarArr != null ? dVarArr[3] : null;
            if (dVarJ != null) {
                return dVarJ;
            }
            x3.d dVarL2 = l();
            x3.d dVarW2 = w();
            int i18 = dVarL2.f419671d;
            if (i18 > dVarW2.f419671d) {
                return x3.d.a(0, 0, 0, i18);
            }
            x3.d dVar2 = this.f235933g;
            return (dVar2 == null || dVar2.equals(dVar) || (i17 = this.f235933g.f419671d) <= dVarW2.f419671d) ? dVar : x3.d.a(0, 0, 0, i17);
        }
        if (i16 == 16) {
            return k();
        }
        if (i16 == 32) {
            return i();
        }
        if (i16 == 64) {
            return m();
        }
        if (i16 != 128) {
            return dVar;
        }
        v2 v2Var2 = this.f235932f;
        p pVarF = v2Var2 != null ? v2Var2.f235962a.f() : f();
        if (pVarF == null) {
            return dVar;
        }
        int i19 = Build.VERSION.SDK_INT;
        DisplayCutout displayCutout = pVarF.f235934a;
        return x3.d.a(i19 >= 28 ? n.d(displayCutout) : 0, i19 >= 28 ? n.f(displayCutout) : 0, i19 >= 28 ? n.e(displayCutout) : 0, i19 >= 28 ? n.c(displayCutout) : 0);
    }

    public boolean y(int i16) {
        if (i16 != 1 && i16 != 2) {
            if (i16 == 4) {
                return false;
            }
            if (i16 != 8 && i16 != 128) {
                return true;
            }
        }
        return !v(i16, false).equals(x3.d.f419667e);
    }

    public o2(v2 v2Var, o2 o2Var) {
        this(v2Var, new WindowInsets(o2Var.f235929c));
    }
}
