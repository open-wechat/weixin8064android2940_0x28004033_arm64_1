package sn5;

import java.util.List;

/* loaded from: classes14.dex */
public abstract class f {
    public static void a(List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        if (list.size() != 1) {
            throw new e(list);
        }
        Throwable th6 = (Throwable) list.get(0);
        if (th6 instanceof RuntimeException) {
            throw ((RuntimeException) th6);
        }
        if (!(th6 instanceof Error)) {
            throw new RuntimeException(th6);
        }
        throw ((Error) th6);
    }

    public static void b(Throwable th6) {
        if (th6 instanceof j) {
            throw ((j) th6);
        }
        if (th6 instanceof i) {
            throw ((i) th6);
        }
        if (th6 instanceof h) {
            throw ((h) th6);
        }
        if (th6 instanceof StackOverflowError) {
            throw ((StackOverflowError) th6);
        }
        if (th6 instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th6);
        }
        if (th6 instanceof ThreadDeath) {
            throw ((ThreadDeath) th6);
        }
        if (th6 instanceof LinkageError) {
            throw ((LinkageError) th6);
        }
    }

    public static void c(Throwable th6, rn5.m mVar) {
        b(th6);
        mVar.onError(th6);
    }

    public static void d(Throwable th6, rn5.m mVar, Object obj) {
        b(th6);
        mVar.onError(m.a(th6, obj));
    }
}
