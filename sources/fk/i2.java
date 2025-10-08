package fk;

import com.eclipsesource.mmv8.JavaCallback;
import com.eclipsesource.mmv8.V8Array;
import com.eclipsesource.mmv8.V8Function;
import com.eclipsesource.mmv8.V8Object;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes8.dex */
public class i2 implements JavaCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q0 f230010a;

    public i2(n2 n2Var, q0 q0Var) {
        this.f230010a = q0Var;
    }

    @Override // com.eclipsesource.mmv8.JavaCallback
    public Object invoke(V8Object v8Object, V8Array v8Array) {
        ConcurrentLinkedQueue concurrentLinkedQueue;
        int andIncrement;
        if (v8Array.length() >= 2) {
            boolean zIsEmpty = true;
            if (v8Array.getType(0) == 1 && v8Array.getType(1) == 7) {
                int integer = v8Array.getInteger(0);
                V8Function v8Function = (V8Function) v8Array.getObject(1);
                m2 m2VarA = m2.a();
                q0 q0Var = this.f230010a;
                synchronized (m2VarA.f230048a) {
                    try {
                        if (m2VarA.f230048a.containsKey(Integer.valueOf(integer))) {
                            concurrentLinkedQueue = (ConcurrentLinkedQueue) m2VarA.f230048a.get(Integer.valueOf(integer));
                            zIsEmpty = concurrentLinkedQueue.isEmpty();
                        } else {
                            ConcurrentLinkedQueue concurrentLinkedQueue2 = new ConcurrentLinkedQueue();
                            m2VarA.f230048a.put(Integer.valueOf(integer), concurrentLinkedQueue2);
                            concurrentLinkedQueue = concurrentLinkedQueue2;
                        }
                        andIncrement = m2VarA.f230049b.getAndIncrement();
                        k2 k2Var = new k2(andIncrement, q0Var, v8Function);
                        concurrentLinkedQueue.offer(k2Var);
                        if (zIsEmpty) {
                            q0 q0Var2 = k2Var.f230027b;
                            V8Function v8Function2 = k2Var.f230028c;
                            ((a) q0Var2.f230072b).h(new l2(m2VarA, v8Function2, q0Var2), false);
                        }
                    } catch (Throwable th6) {
                        throw th6;
                    }
                }
                return Integer.valueOf(andIncrement);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.V8DirectApiSharedBufferLock", "hy: v8 params error", null);
        return -1;
    }
}
