package com.google.android.gms.dynamic;

import android.os.IBinder;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.lang.reflect.Field;

/* loaded from: classes11.dex */
public final class ObjectWrapper<T> extends IObjectWrapper.Stub {
    private final T zzabn;

    private ObjectWrapper(T t16) {
        this.zzabn = t16;
    }

    public static <T> T unwrap(IObjectWrapper iObjectWrapper) throws SecurityException {
        if (iObjectWrapper instanceof ObjectWrapper) {
            return ((ObjectWrapper) iObjectWrapper).zzabn;
        }
        IBinder iBinderAsBinder = iObjectWrapper.asBinder();
        Field[] declaredFields = iBinderAsBinder.getClass().getDeclaredFields();
        Field field = null;
        int i16 = 0;
        for (Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i16++;
                field = field2;
            }
        }
        if (i16 != 1) {
            int length = declaredFields.length;
            StringBuilder sb6 = new StringBuilder(64);
            sb6.append("Unexpected number of IObjectWrapper declared fields: ");
            sb6.append(length);
            throw new IllegalArgumentException(sb6.toString());
        }
        if (field.isAccessible()) {
            throw new IllegalArgumentException("IObjectWrapper declared field not private!");
        }
        field.setAccessible(true);
        try {
            return (T) field.get(iBinderAsBinder);
        } catch (IllegalAccessException e16) {
            throw new IllegalArgumentException("Could not access the field in remoteBinder.", e16);
        } catch (NullPointerException e17) {
            throw new IllegalArgumentException("Binder object is null.", e17);
        }
    }

    public static <T> IObjectWrapper wrap(T t16) {
        return new ObjectWrapper(t16);
    }
}
