package fk;

import com.eclipsesource.mmv8.V8Object;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes8.dex */
public class n2 extends r1 {

    /* renamed from: b */
    public WeakReference f230054b = null;

    @Override // fk.r1
    public void a() {
        if (this.f230054b != null) {
            m2 m2VarA = m2.a();
            q0 q0Var = (q0) this.f230054b.get();
            synchronized (m2VarA.f230048a) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.V8DirectApiSharedBufferLock", "hy: trigger release engine %d", Integer.valueOf(q0Var.hashCode()));
                Iterator it = m2VarA.f230048a.keySet().iterator();
                while (it.hasNext()) {
                    ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) m2VarA.f230048a.get((Integer) it.next());
                    if (concurrentLinkedQueue != null) {
                        Iterator it5 = concurrentLinkedQueue.iterator();
                        while (it5.hasNext()) {
                            k2 k2Var = (k2) it5.next();
                            if (k2Var.f230027b == q0Var) {
                                k2Var.f230028c.release();
                                concurrentLinkedQueue.remove(k2Var);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // fk.r1
    public void c(q0 q0Var, V8Object v8Object) {
        Object[] objArr = new Object[1];
        objArr[0] = Integer.valueOf(q0Var != null ? q0Var.hashCode() : 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.V8DirectApiSharedBufferLock", "hy: trigger setup worker %d", objArr);
        this.f230054b = new WeakReference(q0Var);
        v8Object.registerJavaMethod(new i2(this, q0Var), "lockSharedNativeBuffer");
        v8Object.registerJavaMethod(new j2(this), "unlockSharedNativeBuffer");
    }
}
