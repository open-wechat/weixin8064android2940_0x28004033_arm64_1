package qj0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.jvm.internal.o;
import rj.j;

/* loaded from: classes9.dex */
public final class b implements d {

    /* renamed from: a, reason: collision with root package name */
    public final int f337583a;

    /* renamed from: b, reason: collision with root package name */
    public final rj0.f f337584b = new rj0.f(100);

    public b(int i16, int i17) {
        this.f337583a = i16;
    }

    @Override // qj0.d
    public boolean a(pj0.d task) {
        boolean zK;
        o.g(task, "task");
        String strD = task.d();
        rj0.f fVar = this.f337584b;
        synchronized (fVar) {
            j jVar = fVar.f346458a;
            if (jVar == null) {
                throw new NullPointerException("mData == null");
            }
            zK = ((on0.f) jVar).k(strD);
        }
        if (zK) {
            long jI1 = x8.i1();
            String strD2 = task.d();
            j jVar2 = fVar.f346458a;
            if (jVar2 == null) {
                throw new NullPointerException("mData == null");
            }
            a aVar = (a) ((on0.f) jVar2).i(strD2);
            if (aVar.f337582b >= this.f337583a && jI1 - aVar.f337581a < Integer.MAX_VALUE) {
                m2.s("DefaultRetrySg", "check block by recentdown: " + task.d() + " count " + aVar.f337582b + "  time: " + (jI1 - aVar.f337581a), null);
                return false;
            }
            if (jI1 - aVar.f337581a > Integer.MAX_VALUE) {
                task.d();
                aVar = new a(this, jI1, 0);
            }
            aVar.f337582b++;
            aVar.f337581a = jI1;
            fVar.a(task.d(), aVar);
        } else {
            fVar.a(task.d(), new a(this, x8.i1(), 1));
        }
        return true;
    }
}
