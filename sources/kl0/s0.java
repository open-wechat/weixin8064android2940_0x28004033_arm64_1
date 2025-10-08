package kl0;

import com.tencent.mm.sdk.platformtools.m2;
import java.lang.Thread;
import java.lang.reflect.Field;
import java.util.Set;

/* loaded from: classes11.dex */
public final class s0 implements f4.a {

    /* renamed from: a */
    public static final s0 f291290a = new s0();

    public static final void a(Set set, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, int i16) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        set.add(uncaughtExceptionHandler);
        Field[] declaredFields = uncaughtExceptionHandler.getClass().getDeclaredFields();
        kotlin.jvm.internal.o.f(declaredFields, "getDeclaredFields(...)");
        for (Field field : declaredFields) {
            field.setAccessible(true);
            Object obj = field.get(uncaughtExceptionHandler);
            m2.s("MicroMsg.SignalHookHandler", wk5.i0.q("\t", i16) + " - " + field.getName() + ": " + field.getClass().getName() + " = " + obj, null);
            if ((obj instanceof Thread.UncaughtExceptionHandler) && !set.contains(obj)) {
                a(set, (Thread.UncaughtExceptionHandler) obj, i16 + 1);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x014d  */
    @Override // f4.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void accept(java.lang.Object r24) throws java.lang.IllegalAccessException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 599
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kl0.s0.accept(java.lang.Object):void");
    }
}
