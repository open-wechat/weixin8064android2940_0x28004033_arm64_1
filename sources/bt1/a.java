package bt1;

import com.tencent.mm.sdk.platformtools.m2;
import gl.k2;
import kotlin.jvm.internal.o;
import lt4.e;
import lt4.h0;
import lt4.i0;
import lt4.v;
import nt0.kc;
import xu4.a0;

/* loaded from: classes9.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f17766d;

    public a(b bVar) {
        this.f17766d = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f17766d.getClass();
        long jC = kc.c() - 2592000000L;
        i0 i0Var = k2.f250501n;
        i0Var.getClass();
        h0 h0VarX = k2.f250505r.x(Long.valueOf(jC));
        if (i0Var instanceof v) {
            throw new IllegalArgumentException("Not support multi table delete");
        }
        String table = i0Var.c();
        e eVar = (e) h0VarX;
        String strC = eVar.c();
        String[] strArrE = eVar.e();
        o.g(table, "table");
        dt1.a aVar = dt1.b.f215957m;
        ht4.i0 i0VarL2 = aVar.a().L2();
        m2.j("MicroMsg.DupCheck.DupCheckStoragePLC", "delete result: " + (i0VarL2 != null ? i0VarL2.delete(table, strC, strArrE) : -1), null);
        ht4.i0 i0VarL22 = aVar.a().L2();
        if (i0VarL22 instanceof a0) {
            m2.j("MicroMsg.DupCheck.DupCheckStoragePLC", "vacuum old check dup msg, res:" + ((a0) i0VarL22).f427745b.x(), null);
        }
    }
}
