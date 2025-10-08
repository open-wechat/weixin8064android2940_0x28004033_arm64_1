package sn5;

import java.util.HashSet;

/* loaded from: classes14.dex */
public abstract class m extends RuntimeException {
    public static Throwable a(Throwable th6, Object obj) {
        if (th6 == null) {
            th6 = new NullPointerException();
        }
        int i16 = 0;
        Throwable runtimeException = th6;
        int i17 = 0;
        while (true) {
            if (runtimeException.getCause() == null) {
                break;
            }
            int i18 = i17 + 1;
            if (i17 >= 25) {
                runtimeException = new RuntimeException("Stack too deep to get final cause");
                break;
            }
            runtimeException = runtimeException.getCause();
            i17 = i18;
        }
        if ((runtimeException instanceof l) && ((l) runtimeException).f357635d == obj) {
            return th6;
        }
        l lVar = new l(obj);
        HashSet hashSet = new HashSet();
        Throwable cause = th6;
        while (true) {
            if (cause.getCause() == null) {
                cause.initCause(lVar);
                break;
            }
            int i19 = i16 + 1;
            if (i16 >= 25) {
                break;
            }
            cause = cause.getCause();
            if (!hashSet.contains(cause.getCause())) {
                hashSet.add(cause.getCause());
                i16 = i19;
            }
            try {
                cause.initCause(lVar);
                break;
            } catch (Throwable unused) {
            }
        }
        return th6;
    }
}
