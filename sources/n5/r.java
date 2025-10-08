package n5;

import android.view.View;
import androidx.transition.Transition;
import com.tencent.mm.R;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes11.dex */
public class r extends d1 {

    /* renamed from: d, reason: collision with root package name */
    public final View f308843d;

    /* renamed from: e, reason: collision with root package name */
    public final e0 f308844e;

    public r(View view, e0 e0Var) {
        this.f308843d = view;
        this.f308844e = e0Var;
    }

    @Override // n5.d1, n5.b1
    public void a(Transition transition) {
        this.f308844e.setVisibility(0);
    }

    @Override // n5.d1, n5.b1
    public void c(Transition transition) {
        this.f308844e.setVisibility(4);
    }

    @Override // n5.b1
    public void d(Transition transition) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        transition.D(this);
        if (!d0.f308765g) {
            try {
                if (!d0.f308761c) {
                    try {
                        d0.f308760b = Class.forName("android.view.GhostView");
                    } catch (ClassNotFoundException unused) {
                    }
                    d0.f308761c = true;
                }
                Method declaredMethod = d0.f308760b.getDeclaredMethod("removeGhost", View.class);
                d0.f308764f = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            d0.f308765g = true;
        }
        Method method = d0.f308764f;
        View view = this.f308843d;
        if (method != null) {
            try {
                method.invoke(null, view);
            } catch (IllegalAccessException unused3) {
            } catch (InvocationTargetException e16) {
                throw new RuntimeException(e16.getCause());
            }
        }
        view.setTag(R.id.oj9, null);
        view.setTag(R.id.f42598kp3, null);
    }
}
