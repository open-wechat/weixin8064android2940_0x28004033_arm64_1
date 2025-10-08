package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzzq;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public abstract class zzzq<MessageType extends zzzq<MessageType, BuilderType>, BuilderType> extends zzyu<MessageType, BuilderType> {
    private static Map<Object, zzzq<?, ?>> zzbsa = new ConcurrentHashMap();
    protected zzabk zzbry = zzabk.zzuq();
    private int zzbrz = -1;

    public static abstract class zza<MessageType extends zza<MessageType, BuilderType>, BuilderType> extends zzzq<MessageType, BuilderType> implements zzaam {
        protected zzzm<Object> zzbsb = zzzm.zzti();
    }

    public enum zzb {
        private static final int zzbsc = 1;
        private static final int zzbsd = 2;
        public static final int zzbse = 3;
        private static final int zzbsf = 4;
        private static final int zzbsg = 5;
        public static final int zzbsh = 6;
        public static final int zzbsi = 7;
        private static final /* synthetic */ int[] zzbsj = {1, 2, 3, 4, 5, 6, 7};
        public static final int zzbsk = 1;
        private static final int zzbsl = 2;
        private static final /* synthetic */ int[] zzbsm = {1, 2};
        private static final int zzbsn = 1;
        private static final int zzbso = 2;
        private static final /* synthetic */ int[] zzbsp = {1, 2};
    }

    public static Object zza(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e16) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e16);
        } catch (InvocationTargetException e17) {
            Throwable cause = e17.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static <T extends zzzq<?, ?>> T zzf(Class<T> cls) throws ClassNotFoundException {
        T t16 = (T) zzbsa.get(cls);
        if (t16 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                t16 = (T) zzbsa.get(cls);
            } catch (ClassNotFoundException e16) {
                throw new IllegalStateException("Class initialization cannot fail.", e16);
            }
        }
        if (t16 != null) {
            return t16;
        }
        String name = cls.getName();
        throw new IllegalStateException(name.length() != 0 ? "Unable to get default instance for: ".concat(name) : new String("Unable to get default instance for: "));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (((zzzq) zza(6, (Object) null, (Object) null)).getClass().isInstance(obj)) {
            return zzaat.zzud().zzt(this).equals(this, (zzzq) obj);
        }
        return false;
    }

    public int hashCode() {
        int i16 = this.zzbqt;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = zzaat.zzud().zzt(this).hashCode(this);
        this.zzbqt = iHashCode;
        return iHashCode;
    }

    public String toString() {
        return zzaan.zza(this, super.toString());
    }

    public abstract Object zza(int i16, Object obj, Object obj2);
}
