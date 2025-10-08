package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes9.dex */
public class e1 extends h1 {

    /* renamed from: c, reason: collision with root package name */
    public static e1 f7296c;

    /* renamed from: b, reason: collision with root package name */
    public final Application f7297b;

    public e1(Application application) {
        this.f7297b = application;
    }

    @Override // androidx.lifecycle.h1, androidx.lifecycle.f1
    public c1 a(Class cls) {
        if (!a.class.isAssignableFrom(cls)) {
            return super.a(cls);
        }
        try {
            return (c1) cls.getConstructor(Application.class).newInstance(this.f7297b);
        } catch (IllegalAccessException e16) {
            throw new RuntimeException("Cannot create an instance of " + cls, e16);
        } catch (InstantiationException e17) {
            throw new RuntimeException("Cannot create an instance of " + cls, e17);
        } catch (NoSuchMethodException e18) {
            throw new RuntimeException("Cannot create an instance of " + cls, e18);
        } catch (InvocationTargetException e19) {
            throw new RuntimeException("Cannot create an instance of " + cls, e19);
        }
    }
}
