package com.google.android.gms.common.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes11.dex */
public final class Objects {

    public static final class ToStringHelper {
        private final List<String> zzul;
        private final Object zzum;

        private ToStringHelper(Object obj) {
            this.zzum = Preconditions.checkNotNull(obj);
            this.zzul = new ArrayList();
        }

        public final ToStringHelper add(String str, Object obj) {
            List<String> list = this.zzul;
            String str2 = (String) Preconditions.checkNotNull(str);
            String strValueOf = String.valueOf(obj);
            StringBuilder sb6 = new StringBuilder(String.valueOf(str2).length() + 1 + strValueOf.length());
            sb6.append(str2);
            sb6.append("=");
            sb6.append(strValueOf);
            list.add(sb6.toString());
            return this;
        }

        public final ToStringHelper addValue(Object obj) {
            this.zzul.add(String.valueOf(obj));
            return this;
        }

        public final String toString() {
            StringBuilder sb6 = new StringBuilder(100);
            sb6.append(this.zzum.getClass().getSimpleName());
            sb6.append('{');
            int size = this.zzul.size();
            for (int i16 = 0; i16 < size; i16++) {
                sb6.append(this.zzul.get(i16));
                if (i16 < size - 1) {
                    sb6.append(", ");
                }
            }
            sb6.append('}');
            return sb6.toString();
        }
    }

    private Objects() {
        throw new AssertionError("Uninstantiable");
    }

    public static boolean equal(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int hashCode(Object... objArr) {
        return Arrays.hashCode(objArr);
    }

    public static ToStringHelper toStringHelper(Object obj) {
        return new ToStringHelper(obj);
    }
}
