package g4;

import android.graphics.Rect;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

/* loaded from: classes12.dex */
public class k2 extends n2 {

    /* renamed from: c, reason: collision with root package name */
    public static Field f235901c;

    /* renamed from: d, reason: collision with root package name */
    public static boolean f235902d;

    /* renamed from: e, reason: collision with root package name */
    public static Constructor f235903e;

    /* renamed from: f, reason: collision with root package name */
    public static boolean f235904f;

    /* renamed from: a, reason: collision with root package name */
    public WindowInsets f235905a;

    /* renamed from: b, reason: collision with root package name */
    public x3.d f235906b;

    public k2() {
        this.f235905a = e();
    }

    private static WindowInsets e() {
        if (!f235902d) {
            try {
                f235901c = WindowInsets.class.getDeclaredField("CONSUMED");
            } catch (ReflectiveOperationException unused) {
            }
            f235902d = true;
        }
        Field field = f235901c;
        if (field != null) {
            try {
                WindowInsets windowInsets = (WindowInsets) field.get(null);
                if (windowInsets != null) {
                    return new WindowInsets(windowInsets);
                }
            } catch (ReflectiveOperationException unused2) {
            }
        }
        if (!f235904f) {
            try {
                f235903e = WindowInsets.class.getConstructor(Rect.class);
            } catch (ReflectiveOperationException unused3) {
            }
            f235904f = true;
        }
        Constructor constructor = f235903e;
        if (constructor != null) {
            try {
                return (WindowInsets) constructor.newInstance(new Rect());
            } catch (ReflectiveOperationException unused4) {
            }
        }
        return null;
    }

    @Override // g4.n2
    public v2 b() {
        a();
        v2 v2VarH = v2.h(this.f235905a, null);
        t2 t2Var = v2VarH.f235962a;
        t2Var.q(null);
        t2Var.t(this.f235906b);
        return v2VarH;
    }

    @Override // g4.n2
    public void c(x3.d dVar) {
        this.f235906b = dVar;
    }

    @Override // g4.n2
    public void d(x3.d dVar) {
        WindowInsets windowInsets = this.f235905a;
        if (windowInsets != null) {
            this.f235905a = windowInsets.replaceSystemWindowInsets(dVar.f419668a, dVar.f419669b, dVar.f419670c, dVar.f419671d);
        }
    }

    public k2(v2 v2Var) {
        super(v2Var);
        this.f235905a = v2Var.g();
    }
}
