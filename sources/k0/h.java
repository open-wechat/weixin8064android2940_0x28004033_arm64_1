package k0;

import android.view.InflateException;
import android.view.MenuItem;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes8.dex */
public class h implements MenuItem.OnMenuItemClickListener {

    /* renamed from: f, reason: collision with root package name */
    public static final Class[] f285279f = {MenuItem.class};

    /* renamed from: d, reason: collision with root package name */
    public final Object f285280d;

    /* renamed from: e, reason: collision with root package name */
    public final Method f285281e;

    public h(Object obj, String str) {
        this.f285280d = obj;
        Class<?> cls = obj.getClass();
        try {
            this.f285281e = cls.getMethod(str, f285279f);
        } catch (Exception e16) {
            InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
            inflateException.initCause(e16);
            throw inflateException;
        }
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Method method = this.f285281e;
        try {
            Class<?> returnType = method.getReturnType();
            Class<?> cls = Boolean.TYPE;
            Object obj = this.f285280d;
            if (returnType == cls) {
                return ((Boolean) method.invoke(obj, menuItem)).booleanValue();
            }
            method.invoke(obj, menuItem);
            return true;
        } catch (Exception e16) {
            throw new RuntimeException(e16);
        }
    }
}
