package rg;

import android.os.Looper;
import java.lang.reflect.Field;
import java.util.Iterator;

/* loaded from: classes11.dex */
public final class a1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k1 f345227a;

    public a1(k1 k1Var) {
        this.f345227a = k1Var;
    }

    public final Object a() throws NoSuchFieldException, SecurityException {
        Object next;
        ki5.d dVarA = kotlin.jvm.internal.i0.a(Looper.class);
        try {
            Iterator it = li5.f.b(dVarA).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (kotlin.jvm.internal.o.b(((ki5.s) next).getName(), "sObserver")) {
                    break;
                }
            }
            kotlin.jvm.internal.o.d(next);
            Field fieldA = mi5.c.a((ki5.v) next);
            kotlin.jvm.internal.o.d(fieldA);
            fieldA.setAccessible(true);
            return fieldA.get(null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("Matrix.battery.LooperTaskMonitorFeatureKt", e16, "reflectLooperObserver failed", new Object[0]);
            try {
                Field declaredField = ci5.a.b(dVarA).getDeclaredField("sObserver");
                declaredField.setAccessible(true);
                return declaredField.get(null);
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.n("Matrix.battery.LooperTaskMonitorFeatureKt", e17, "reflectLooperObserver2 failed", new Object[0]);
                boolean z16 = k1.f345319n;
                if (k1.f345319n) {
                    zn.a.a(1, "errReflectLooper", e16, null, "reflectLooperObserver", e16.getMessage(), e17.getMessage());
                }
                return null;
            }
        }
    }
}
