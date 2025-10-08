package bt1;

import android.content.Context;
import androidx.lifecycle.c1;
import ql3.f;
import rd5.t0;
import rg0.j1;
import ug0.g;
import ug0.h;
import ug0.k;
import ug0.o;

/* loaded from: classes9.dex */
public final class b extends g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(o service) {
        super(service);
        kotlin.jvm.internal.o.g(service, "service");
    }

    @Override // ug0.g
    public void D3(Context context) {
        c1 c1VarA;
        kotlin.jvm.internal.o.g(context, "context");
        synchronized (k.f372755i) {
            j1.b().c();
            if (!k.class.isAssignableFrom(dt1.b.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(j1.b().f345549g, new h()).a(dt1.b.class);
        }
        dt1.b bVar = (dt1.b) c1VarA;
        bVar.getClass();
        bVar.B3(j1.u().h() + "DupCheck-1.db");
        ((t0) t0.f344539d).h(new a(this), "DupCheckDeleteOld");
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final lx.b I3(java.lang.String r28, long r29, java.lang.String r31, byte[] r32) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 434
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: bt1.b.I3(java.lang.String, long, java.lang.String, byte[]):lx.b");
    }

    public final void J3(long j16) {
        f.INSTANCE.idkeyStat(1957L, j16, 1L, false);
    }

    public final void K3(long j16, long j17, long j18) {
        f.INSTANCE.k(1957, 1957, (int) j16, (int) j17, 1, (int) j18, false);
    }
}
