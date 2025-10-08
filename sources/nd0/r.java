package nd0;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Objects;

/* loaded from: classes12.dex */
public class r extends w {

    /* renamed from: h, reason: collision with root package name */
    public static boolean f310069h;

    /* renamed from: i, reason: collision with root package name */
    public static Method f310070i;

    /* renamed from: j, reason: collision with root package name */
    public static Class f310071j;

    /* renamed from: k, reason: collision with root package name */
    public static Class f310072k;

    /* renamed from: l, reason: collision with root package name */
    public static Field f310073l;

    /* renamed from: m, reason: collision with root package name */
    public static Field f310074m;

    /* renamed from: c, reason: collision with root package name */
    public final WindowInsets f310075c;

    /* renamed from: d, reason: collision with root package name */
    public l[] f310076d;

    /* renamed from: e, reason: collision with root package name */
    public l f310077e;

    /* renamed from: f, reason: collision with root package name */
    public x f310078f;

    /* renamed from: g, reason: collision with root package name */
    public l f310079g;

    public r(x xVar, WindowInsets windowInsets) {
        super(xVar);
        this.f310077e = null;
        this.f310075c = windowInsets;
    }

    @Override // nd0.w
    public void d(View view) throws IllegalAccessException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        l lVarA;
        if (Build.VERSION.SDK_INT >= 30) {
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }
        if (!f310069h) {
            try {
                f310070i = View.class.getDeclaredMethod("getViewRootImpl", new Class[0]);
                f310071j = Class.forName("android.view.ViewRootImpl");
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                f310072k = cls;
                f310073l = cls.getDeclaredField("mVisibleInsets");
                f310074m = f310071j.getDeclaredField("mAttachInfo");
                f310073l.setAccessible(true);
                f310074m.setAccessible(true);
            } catch (ReflectiveOperationException e16) {
                e16.getMessage();
            }
            f310069h = true;
        }
        Method method = f310070i;
        if (method != null && f310072k != null && f310073l != null) {
            try {
                Object objInvoke = method.invoke(view, new Object[0]);
                if (objInvoke != null) {
                    Rect rect = (Rect) f310073l.get(f310074m.get(objInvoke));
                    lVarA = rect != null ? l.a(rect.left, rect.top, rect.right, rect.bottom) : null;
                }
            } catch (ReflectiveOperationException e17) {
                e17.getMessage();
            }
        }
        if (lVarA == null) {
            lVarA = l.f310057e;
        }
        this.f310079g = lVarA;
    }

    @Override // nd0.w
    public void e(x xVar) {
        xVar.f310087a.p(this.f310078f);
        xVar.f310087a.o(this.f310079g);
    }

    @Override // nd0.w
    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return Objects.equals(this.f310079g, ((r) obj).f310079g);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0076  */
    @Override // nd0.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public nd0.l f(int r10) {
        /*
            r9 = this;
            nd0.l r0 = nd0.l.f310057e
            r1 = 1
            r3 = r0
            r2 = r1
        L5:
            r4 = 256(0x100, float:3.59E-43)
            if (r2 > r4) goto Lcb
            r4 = r10 & r2
            if (r4 != 0) goto Lf
            goto Lc7
        Lf:
            r4 = 0
            if (r2 == r1) goto L99
            r5 = 2
            r6 = 0
            if (r2 == r5) goto L78
            r5 = 8
            if (r2 == r5) goto L39
            r4 = 16
            if (r2 == r4) goto L33
            r4 = 32
            if (r2 == r4) goto L2d
            r4 = 64
            if (r2 == r4) goto L27
            goto L76
        L27:
            nd0.l r4 = r9.k()
            goto La3
        L2d:
            nd0.l r4 = r9.g()
            goto La3
        L33:
            nd0.l r4 = r9.i()
            goto La3
        L39:
            nd0.l[] r5 = r9.f310076d
            if (r5 == 0) goto L40
            r6 = 3
            r6 = r5[r6]
        L40:
            if (r6 == 0) goto L44
            r4 = r6
            goto La3
        L44:
            nd0.l r5 = r9.j()
            nd0.x r6 = r9.f310078f
            if (r6 == 0) goto L53
            nd0.w r6 = r6.f310087a
            nd0.l r6 = r6.h()
            goto L54
        L53:
            r6 = r0
        L54:
            int r5 = r5.f310061d
            int r7 = r6.f310061d
            if (r5 <= r7) goto L5f
            nd0.l r4 = nd0.l.a(r4, r4, r4, r5)
            goto La3
        L5f:
            nd0.l r5 = r9.f310079g
            if (r5 == 0) goto L76
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L76
            nd0.l r5 = r9.f310079g
            int r5 = r5.f310061d
            int r6 = r6.f310061d
            if (r5 <= r6) goto L76
            nd0.l r4 = nd0.l.a(r4, r4, r4, r5)
            goto La3
        L76:
            r4 = r0
            goto La3
        L78:
            nd0.l r5 = r9.j()
            nd0.x r7 = r9.f310078f
            if (r7 == 0) goto L86
            nd0.w r6 = r7.f310087a
            nd0.l r6 = r6.h()
        L86:
            int r7 = r5.f310061d
            if (r6 == 0) goto L90
            int r6 = r6.f310061d
            int r7 = java.lang.Math.min(r7, r6)
        L90:
            int r6 = r5.f310058a
            int r5 = r5.f310060c
            nd0.l r4 = nd0.l.a(r6, r4, r5, r7)
            goto La3
        L99:
            nd0.l r5 = r9.j()
            int r5 = r5.f310059b
            nd0.l r4 = nd0.l.a(r4, r5, r4, r4)
        La3:
            int r5 = r3.f310058a
            int r6 = r4.f310058a
            int r5 = java.lang.Math.max(r5, r6)
            int r6 = r3.f310059b
            int r7 = r4.f310059b
            int r6 = java.lang.Math.max(r6, r7)
            int r7 = r3.f310060c
            int r8 = r4.f310060c
            int r7 = java.lang.Math.max(r7, r8)
            int r3 = r3.f310061d
            int r4 = r4.f310061d
            int r3 = java.lang.Math.max(r3, r4)
            nd0.l r3 = nd0.l.a(r5, r6, r7, r3)
        Lc7:
            int r2 = r2 << 1
            goto L5
        Lcb:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: nd0.r.f(int):nd0.l");
    }

    @Override // nd0.w
    public final l j() {
        if (this.f310077e == null) {
            WindowInsets windowInsets = this.f310075c;
            this.f310077e = l.a(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.f310077e;
    }

    @Override // nd0.w
    public boolean m() {
        return this.f310075c.isRound();
    }

    @Override // nd0.w
    public void n(l[] lVarArr) {
        this.f310076d = lVarArr;
    }

    @Override // nd0.w
    public void o(l lVar) {
        this.f310079g = lVar;
    }

    @Override // nd0.w
    public void p(x xVar) {
        this.f310078f = xVar;
    }

    public r(x xVar, r rVar) {
        this(xVar, new WindowInsets(rVar.f310075c));
    }
}
