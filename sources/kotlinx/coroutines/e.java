package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class e {

    /* renamed from: b */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f292825b = AtomicIntegerFieldUpdater.newUpdater(e.class, "notCompletedCount");

    /* renamed from: a */
    public final e1[] f292826a;
    volatile /* synthetic */ int notCompletedCount;

    public e(e1[] e1VarArr) {
        this.f292826a = e1VarArr;
        this.notCompletedCount = e1VarArr.length;
    }

    public final Object a(Continuation continuation) {
        r rVar = new r(uh5.f.b(continuation), 1);
        rVar.j();
        Object[] objArr = this.f292826a;
        int length = objArr.length;
        c[] cVarArr = new c[length];
        for (int i16 = 0; i16 < length; i16++) {
            Object obj = objArr[i16];
            ((b3) obj).c0();
            c cVar = new c(this, rVar);
            cVar.f292800i = ((b3) obj).N(cVar);
            cVarArr[i16] = cVar;
        }
        d dVar = new d(this, cVarArr);
        for (int i17 = 0; i17 < length; i17++) {
            cVarArr[i17].x(dVar);
        }
        if (rVar.n()) {
            dVar.d();
        } else {
            rVar.l(dVar);
        }
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }
}
