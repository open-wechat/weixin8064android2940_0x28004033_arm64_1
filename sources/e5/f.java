package e5;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes11.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f218579d;

    public f(j jVar) {
        this.f218579d = jVar;
    }

    public final Set a() {
        HashSet hashSet = new HashSet();
        Cursor cursorG = this.f218579d.f218588c.g(new i5.a("SELECT * FROM room_table_modification_log WHERE invalidated = 1;"), null);
        while (cursorG.moveToNext()) {
            try {
                hashSet.add(Integer.valueOf(cursorG.getInt(0)));
            } catch (Throwable th6) {
                cursorG.close();
                throw th6;
            }
        }
        cursorG.close();
        if (!hashSet.isEmpty()) {
            ((j5.i) this.f218579d.f218591f).a();
        }
        return hashSet;
    }

    @Override // java.lang.Runnable
    public void run() {
        ReentrantReadWriteLock.ReadLock lock = this.f218579d.f218588c.f218620h.readLock();
        Set setA = null;
        try {
            try {
                lock.lock();
            } finally {
                lock.unlock();
            }
        } catch (SQLiteException | IllegalStateException unused) {
        }
        if (this.f218579d.a()) {
            if (this.f218579d.f218589d.compareAndSet(true, false)) {
                if (((j5.c) this.f218579d.f218588c.f218615c.R()).f276855d.inTransaction()) {
                    return;
                }
                q qVar = this.f218579d.f218588c;
                if (qVar.f218618f) {
                    j5.c cVar = (j5.c) qVar.f218615c.R();
                    cVar.a();
                    try {
                        setA = a();
                        cVar.j();
                        cVar.b();
                    } catch (Throwable th6) {
                        cVar.b();
                        throw th6;
                    }
                } else {
                    setA = a();
                }
                if (setA == null || setA.isEmpty()) {
                    return;
                }
                synchronized (this.f218579d.f218593h) {
                    n0.f fVar = (n0.f) this.f218579d.f218593h.iterator();
                    if (fVar.hasNext()) {
                        ((i) ((Map.Entry) fVar.next()).getValue()).getClass();
                        throw null;
                    }
                }
            }
        }
    }
}
