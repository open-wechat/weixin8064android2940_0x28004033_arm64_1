package gg5;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes6.dex */
public class i0 {

    /* renamed from: a, reason: collision with root package name */
    public Class f246949a;

    /* renamed from: b, reason: collision with root package name */
    public Class[] f246950b;

    /* renamed from: c, reason: collision with root package name */
    public Constructor f246951c;

    public i0(Class cls, Class... clsArr) throws NoSuchMethodException, SecurityException {
        this.f246949a = cls;
        this.f246950b = clsArr;
        this.f246951c = null;
        if (cls == null) {
            return;
        }
        try {
            try {
                this.f246951c = cls.getConstructor(clsArr);
            } catch (NoSuchMethodException unused) {
                Constructor declaredConstructor = this.f246949a.getDeclaredConstructor(this.f246950b);
                this.f246951c = declaredConstructor;
                declaredConstructor.setAccessible(true);
            }
        } catch (NoSuchMethodException e16) {
            w3.c("ReflectConstructor", "init error:" + e16.getLocalizedMessage());
        }
    }

    public Object a(Object... objArr) {
        Constructor constructor = this.f246951c;
        if (constructor == null) {
            throw new UnsupportedOperationException(toString());
        }
        try {
            return constructor.newInstance(objArr);
        } catch (IllegalAccessException e16) {
            throw new RejectedExecutionException(e16);
        } catch (IllegalArgumentException e17) {
            throw e17;
        } catch (InstantiationException e18) {
            throw new RejectedExecutionException(e18);
        } catch (InvocationTargetException e19) {
            throw new RuntimeException(e19.getCause());
        }
    }

    public String toString() {
        Constructor constructor = this.f246951c;
        if (constructor != null) {
            return constructor.toString();
        }
        if (this.f246949a == null) {
            return "";
        }
        return "" + this.f246949a.toString();
    }
}
