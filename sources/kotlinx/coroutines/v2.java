package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes12.dex */
public abstract class v2 extends f0 implements r1, j2 {

    /* renamed from: g */
    public b3 f293337g;

    @Override // kotlinx.coroutines.j2
    public boolean a() {
        return true;
    }

    @Override // kotlinx.coroutines.j2
    public g3 d() {
        return null;
    }

    @Override // kotlinx.coroutines.internal.t, kotlinx.coroutines.r1
    public void dispose() {
        boolean z16;
        b3 b3VarW = w();
        do {
            Object objJ = b3VarW.J();
            if (!(objJ instanceof v2)) {
                if (!(objJ instanceof j2) || ((j2) objJ).d() == null) {
                    return;
                }
                q();
                return;
            }
            if (objJ != this) {
                return;
            }
            u1 u1Var = c3.f292817g;
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b3.f292797d;
                if (atomicReferenceFieldUpdater.compareAndSet(b3VarW, objJ, u1Var)) {
                    z16 = true;
                    break;
                } else if (atomicReferenceFieldUpdater.get(b3VarW) != objJ) {
                    z16 = false;
                    break;
                }
            }
        } while (!z16);
    }

    public q2 getParent() {
        return w();
    }

    @Override // kotlinx.coroutines.internal.t
    public String toString() {
        return getClass().getSimpleName() + '@' + b1.a(this) + "[job@" + b1.a(w()) + ']';
    }

    public final b3 w() {
        b3 b3Var = this.f293337g;
        if (b3Var != null) {
            return b3Var;
        }
        kotlin.jvm.internal.o.o("job");
        throw null;
    }
}
