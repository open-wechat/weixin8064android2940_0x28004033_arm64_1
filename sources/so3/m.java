package so3;

import androidx.lifecycle.c1;
import com.tencent.mm.sdk.platformtools.m2;
import gl.t9;
import lt4.i0;
import nt0.kc;
import oh5.f0;
import rg0.j1;

/* loaded from: classes4.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ r f357742d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(r rVar) {
        super(0);
        this.f357742d = rVar;
    }

    @Override // di5.a
    public Object invoke() {
        c1 c1VarA;
        long jC = kc.c();
        synchronized (ug0.k.f372755i) {
            j1.b().c();
            if (!ug0.k.class.isAssignableFrom(to3.a.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(j1.b().f345549g, new ug0.h()).a(to3.a.class);
        }
        to3.d dVar = (to3.d) ((to3.a) c1VarA).C3(to3.d.class);
        i0 i0Var = t9.f252673o;
        i0Var.getClass();
        lt4.a aVar = t9.f252674p;
        String value = String.valueOf(kc.c());
        aVar.getClass();
        kotlin.jvm.internal.o.g(value, "value");
        String column = aVar.z();
        kotlin.jvm.internal.o.g(column, "column");
        lt4.l lVar = lt4.l.f300496h;
        String tag = dVar.f366429h;
        kotlin.jvm.internal.o.g(tag, "tag");
        if (i0Var instanceof lt4.v) {
            throw new IllegalArgumentException("Not support multi table delete");
        }
        String table = i0Var.f300486a;
        String str = column + ' ' + lVar + " ?";
        String[] strArr = {value};
        kotlin.jvm.internal.o.g(table, "table");
        ht4.i0 i0VarL2 = dVar.f182664g.L2();
        m2.j(tag, "cleanExpireData result:" + ((i0VarL2 != null ? i0VarL2.delete(table, str, strArr) : -1) > 0), null);
        m2.j(this.f357742d.f357755d, "cleanExpireData cost:" + (kc.c() - jC), null);
        return f0.f319900a;
    }
}
