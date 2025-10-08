package kotlinx.coroutines.internal;

import java.lang.reflect.InvocationTargetException;

/* loaded from: classes12.dex */
public abstract class d0 {
    public static final v0 a(di5.l lVar, Object obj, v0 v0Var) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            lVar.invoke(obj);
        } catch (Throwable th6) {
            if (v0Var == null || v0Var.getCause() == th6) {
                return new v0("Exception in undelivered element handler for " + obj, th6);
            }
            oh5.a.a(v0Var, th6);
        }
        return v0Var;
    }
}
