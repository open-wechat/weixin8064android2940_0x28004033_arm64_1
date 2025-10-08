package pl5;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.ExecutorService;

/* loaded from: classes14.dex */
public final class z {

    /* renamed from: a */
    public ExecutorService f328662a;

    /* renamed from: b */
    public final Deque f328663b = new ArrayDeque();

    /* renamed from: c */
    public final Deque f328664c = new ArrayDeque();

    /* renamed from: d */
    public final Deque f328665d = new ArrayDeque();

    public void a(t0 t0Var) {
        Deque deque = this.f328664c;
        synchronized (this) {
            if (!((ArrayDeque) deque).remove(t0Var)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        b();
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean b() {
        /*
            Method dump skipped, instructions count: 243
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: pl5.z.b():boolean");
    }
}
