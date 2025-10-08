package x3;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public class k extends i {

    /* renamed from: f, reason: collision with root package name */
    public final Class f419686f;

    /* renamed from: g, reason: collision with root package name */
    public final Constructor f419687g;

    /* renamed from: h, reason: collision with root package name */
    public final Method f419688h;

    /* renamed from: i, reason: collision with root package name */
    public final Method f419689i;

    /* renamed from: j, reason: collision with root package name */
    public final Method f419690j;

    /* renamed from: k, reason: collision with root package name */
    public final Method f419691k;

    /* renamed from: l, reason: collision with root package name */
    public final Method f419692l;

    public k() throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        Class<?> cls;
        Method method;
        Constructor<?> constructor;
        Method methodL;
        Method methodM;
        Method method2;
        Method methodN;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            constructor = cls.getConstructor(new Class[0]);
            methodL = l(cls);
            methodM = m(cls);
            method2 = cls.getMethod("freeze", new Class[0]);
            method = cls.getMethod("abortCreation", new Class[0]);
            methodN = n(cls);
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            cls = null;
            method = null;
            constructor = null;
            methodL = null;
            methodM = null;
            method2 = null;
            methodN = null;
        }
        this.f419686f = cls;
        this.f419687g = constructor;
        this.f419688h = methodL;
        this.f419689i = methodM;
        this.f419690j = method2;
        this.f419691k = method;
        this.f419692l = methodN;
    }

    @Override // x3.i, x3.p
    public Typeface a(Context context, w3.g gVar, Resources resources, int i16) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Object objNewInstance;
        if (!(this.f419688h != null)) {
            return super.a(context, gVar, resources, i16);
        }
        try {
            objNewInstance = this.f419687g.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance == null) {
            return null;
        }
        for (w3.h hVar : gVar.f388704a) {
            if (!i(context, objNewInstance, hVar.f388705a, hVar.f388709e, hVar.f388706b, hVar.f388707c ? 1 : 0, FontVariationAxis.fromFontVariationSettings(hVar.f388708d))) {
                try {
                    this.f419691k.invoke(objNewInstance, new Object[0]);
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                }
                return null;
            }
        }
        if (k(objNewInstance)) {
            return j(objNewInstance);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0069  */
    @Override // x3.i, x3.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.graphics.Typeface b(android.content.Context r17, android.os.CancellationSignal r18, d4.n[] r19, int r20) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.io.IOException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 258
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.k.b(android.content.Context, android.os.CancellationSignal, d4.n[], int):android.graphics.Typeface");
    }

    @Override // x3.p
    public Typeface d(Context context, Resources resources, int i16, String str, int i17) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Object objNewInstance;
        if (!(this.f419688h != null)) {
            return super.d(context, resources, i16, str, i17);
        }
        try {
            objNewInstance = this.f419687g.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance == null) {
            return null;
        }
        if (!i(context, objNewInstance, str, 0, -1, -1, null)) {
            try {
                this.f419691k.invoke(objNewInstance, new Object[0]);
            } catch (IllegalAccessException | InvocationTargetException unused2) {
            }
            return null;
        }
        if (k(objNewInstance)) {
            return j(objNewInstance);
        }
        return null;
    }

    public final boolean i(Context context, Object obj, String str, int i16, int i17, int i18, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f419688h.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Typeface j(Object obj) throws ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) this.f419686f, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.f419692l.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean k(Object obj) {
        try {
            return ((Boolean) this.f419690j.invoke(obj, new Object[0])).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Method l(Class cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    public Method m(Class cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromBuffer", ByteBuffer.class, cls2, FontVariationAxis[].class, cls2, cls2);
    }

    public Method n(Class cls) throws NoSuchMethodException, SecurityException {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance((Class<?>) cls, 1).getClass(), cls2, cls2);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}
