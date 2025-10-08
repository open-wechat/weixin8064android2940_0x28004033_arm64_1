package kotlin.jvm.internal;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes8.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public static final Object[] f292781a = new Object[0];

    public static final Object[] a(Collection collection) {
        o.g(collection, "collection");
        int size = collection.size();
        Object[] objArr = f292781a;
        if (size == 0) {
            return objArr;
        }
        Iterator it = collection.iterator();
        if (!it.hasNext()) {
            return objArr;
        }
        Object[] objArrCopyOf = new Object[size];
        int i16 = 0;
        while (true) {
            int i17 = i16 + 1;
            objArrCopyOf[i16] = it.next();
            if (i17 >= objArrCopyOf.length) {
                if (!it.hasNext()) {
                    return objArrCopyOf;
                }
                int i18 = ((i17 * 3) + 1) >>> 1;
                if (i18 <= i17) {
                    i18 = 2147483645;
                    if (i17 >= 2147483645) {
                        throw new OutOfMemoryError();
                    }
                }
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i18);
                o.f(objArrCopyOf, "copyOf(...)");
            } else if (!it.hasNext()) {
                Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, i17);
                o.f(objArrCopyOf2, "copyOf(...)");
                return objArrCopyOf2;
            }
            i16 = i17;
        }
    }

    public static final Object[] b(Collection collection, Object[] objArr) throws NegativeArraySizeException {
        Object[] objArrCopyOf;
        o.g(collection, "collection");
        objArr.getClass();
        int size = collection.size();
        int i16 = 0;
        if (size == 0) {
            if (objArr.length <= 0) {
                return objArr;
            }
            objArr[0] = null;
            return objArr;
        }
        Iterator it = collection.iterator();
        if (!it.hasNext()) {
            if (objArr.length <= 0) {
                return objArr;
            }
            objArr[0] = null;
            return objArr;
        }
        if (size <= objArr.length) {
            objArrCopyOf = objArr;
        } else {
            Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), size);
            o.e(objNewInstance, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrCopyOf = (Object[]) objNewInstance;
        }
        while (true) {
            int i17 = i16 + 1;
            objArrCopyOf[i16] = it.next();
            if (i17 >= objArrCopyOf.length) {
                if (!it.hasNext()) {
                    return objArrCopyOf;
                }
                int i18 = ((i17 * 3) + 1) >>> 1;
                if (i18 <= i17) {
                    i18 = 2147483645;
                    if (i17 >= 2147483645) {
                        throw new OutOfMemoryError();
                    }
                }
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i18);
                o.f(objArrCopyOf, "copyOf(...)");
            } else if (!it.hasNext()) {
                if (objArrCopyOf == objArr) {
                    objArr[i17] = null;
                    return objArr;
                }
                Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, i17);
                o.f(objArrCopyOf2, "copyOf(...)");
                return objArrCopyOf2;
            }
            i16 = i17;
        }
    }
}
