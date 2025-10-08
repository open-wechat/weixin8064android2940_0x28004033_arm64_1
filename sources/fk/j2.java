package fk;

import com.eclipsesource.mmv8.JavaCallback;
import com.eclipsesource.mmv8.V8Array;
import com.eclipsesource.mmv8.V8Object;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes8.dex */
public class j2 implements JavaCallback {
    public j2(n2 n2Var) {
    }

    @Override // com.eclipsesource.mmv8.JavaCallback
    public Object invoke(V8Object v8Object, V8Array v8Array) {
        if (v8Array.length() < 2 || v8Array.getType(0) != 1 || v8Array.getType(1) != 1) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.V8DirectApiSharedBufferLock", "hy: v8 params error", null);
            return null;
        }
        int integer = v8Array.getInteger(0);
        int integer2 = v8Array.getInteger(1);
        m2 m2VarA = m2.a();
        synchronized (m2VarA.f230048a) {
            ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) m2VarA.f230048a.get(Integer.valueOf(integer));
            if (concurrentLinkedQueue != null) {
                if (((k2) concurrentLinkedQueue.poll()) != null) {
                    k2 k2Var = (k2) concurrentLinkedQueue.peek();
                    if (k2Var != null) {
                        q0 q0Var = k2Var.f230027b;
                        ((a) q0Var.f230072b).h(new l2(m2VarA, k2Var.f230028c, q0Var), false);
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.V8DirectApiSharedBufferLock", "hy: bufferId: %d itemId: %d not found", Integer.valueOf(integer), Integer.valueOf(integer2));
                }
            }
        }
        return null;
    }
}
