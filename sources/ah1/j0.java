package ah1;

import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.p3;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import nt0.x1;

/* loaded from: classes7.dex */
public final class j0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f3399d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f3400e;

    public j0(a1 a1Var, long j16) {
        this.f3399d = a1Var;
        this.f3400e = j16;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        String strC;
        long jCurrentTimeMillis = System.currentTimeMillis();
        hh1.g gVar = new hh1.g();
        gVar.c(0L, jCurrentTimeMillis);
        Collection collectionA = hh1.i.f261624a.a();
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) collectionA).iterator();
        while (it.hasNext()) {
            p3 p3Var = (p3) it.next();
            com.tencent.wechat.aff.affroam.r rVar = new com.tencent.wechat.aff.affroam.r();
            rVar.f202563d = p3Var.l1();
            String strL1 = p3Var.l1();
            kotlin.jvm.internal.o.f(strL1, "getUsername(...)");
            p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
            if (d3.E4(strL1)) {
                ((o53.a) u0Var).getClass();
                strC = x1.d(strL1, strL1);
                kotlin.jvm.internal.o.d(strC);
            } else {
                ((o53.a) u0Var).getClass();
                strC = x1.c(strL1);
                kotlin.jvm.internal.o.d(strC);
            }
            rVar.f202564e = strC;
            rVar.f202565f = p3Var.F0();
            String strL12 = p3Var.l1();
            kotlin.jvm.internal.o.f(strL12, "getUsername(...)");
            rVar.f202566g = ((Number) gVar.b(strL12, 0L, jCurrentTimeMillis).f319915d).longValue();
            arrayList.add(rVar);
        }
        com.tencent.wechat.aff.affroam.g0 g0Var = this.f3399d.f3310b;
        if (g0Var != null) {
            g0Var.b0(this.f3400e, arrayList);
        }
    }
}
