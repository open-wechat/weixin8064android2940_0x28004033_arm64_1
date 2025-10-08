package qd5;

import android.util.SparseArray;

/* loaded from: classes15.dex */
public class m {

    /* renamed from: b */
    public static volatile m f335757b;

    /* renamed from: c */
    public static volatile SparseArray f335758c;

    /* renamed from: a */
    public final Object f335759a = new Object();

    public m() {
        f335758c = new SparseArray(5);
    }

    public static m c() {
        m mVar;
        if (f335757b != null) {
            return f335757b;
        }
        synchronized (m.class) {
            if (f335757b == null) {
                f335757b = new m();
            }
            mVar = f335757b;
        }
        return mVar;
    }

    public boolean a(f fVar, ld5.e eVar) {
        if (fVar == null) {
            gd5.h.b("Soter.SoterTaskManager", "soter: task is null. should not happen", new Object[0]);
            return false;
        }
        if (eVar == null) {
            gd5.h.b("Soter.SoterTaskManager", "soter: instanceOnError is null. should not happen", new Object[0]);
            return false;
        }
        if (fVar.g()) {
            gd5.h.a("Soter.SoterTaskManager", "soter: prepare eat execute.", new Object[0]);
            return false;
        }
        int iHashCode = fVar.hashCode();
        if (!fVar.d()) {
            gd5.h.c("Soter.SoterTaskManager", "soter: not single instance. directly execute", new Object[0]);
            synchronized (this.f335759a) {
                f335758c.put(iHashCode, fVar);
            }
            n.a().c(new i(this, fVar));
            return true;
        }
        synchronized (this.f335759a) {
            for (int i16 = 0; i16 < f335758c.size(); i16++) {
                int iKeyAt = f335758c.keyAt(i16);
                if (f335758c.get(iKeyAt) != null && ((f) f335758c.get(iKeyAt)).getClass().getName().equals(fVar.getClass().getName())) {
                    gd5.h.f("Soter.SoterTaskManager", "soter: already such type of task. abandon add task", new Object[0]);
                    eVar.f237616a = 1023;
                    eVar.f237617b = "add SOTER task to queue failed. check the logcat for further information";
                    fVar.b(eVar);
                    return false;
                }
            }
            f335758c.put(iHashCode, fVar);
            n.a().c(new j(this, fVar));
            return true;
        }
    }

    public void b() {
        synchronized (this.f335759a) {
            gd5.h.c("Soter.SoterTaskManager", "soter: request cancel all", new Object[0]);
            if (f335758c.size() != 0) {
                for (int i16 = 0; i16 < f335758c.size(); i16++) {
                    n.a().c(new k(this, f335758c.keyAt(i16)));
                }
            }
            f335758c.clear();
        }
    }

    public void d() {
        synchronized (this.f335759a) {
            gd5.h.c("Soter.SoterTaskManager", "soter: request publish cancellation", new Object[0]);
            if (f335758c.size() != 0) {
                for (int i16 = 0; i16 < f335758c.size(); i16++) {
                    n.a().c(new l(this, f335758c.keyAt(i16)));
                }
            }
        }
    }

    public void e(f fVar) {
        Object[] objArr = new Object[1];
        objArr[0] = fVar != null ? Integer.valueOf(fVar.hashCode()) : "null";
        gd5.h.c("Soter.SoterTaskManager", "soter: removing task: %d", objArr);
        if (fVar == null) {
            gd5.h.b("Soter.SoterTaskManager", "soter: task is null", new Object[0]);
            return;
        }
        synchronized (this.f335759a) {
            if (f335758c.get(fVar.hashCode()) == null) {
                gd5.h.c("Soter.SoterTaskManager", "soter: no such task: %d. maybe this task did not pass preExecute", Integer.valueOf(fVar.hashCode()));
            } else {
                f335758c.remove(fVar.hashCode());
            }
        }
    }
}
