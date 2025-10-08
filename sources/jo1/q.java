package jo1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.database.SQLiteDatabaseCorruptException;
import com.tencent.wcdb.support.CancellationSignal;
import vl1.x;

/* loaded from: classes10.dex */
public class q extends n {

    /* renamed from: f */
    public final /* synthetic */ u f281599f;

    public q(u uVar) {
        this.f281599f = uVar;
    }

    @Override // jo1.n
    public Object b(CancellationSignal cancellationSignal, boolean z16) {
        System.currentTimeMillis();
        this.f281599f.getClass();
        s sVar = new s();
        xu4.f.p();
        try {
            try {
                x xVar = x.f384279a;
                xVar.w(true, cancellationSignal);
                xVar.r(new p(this, sVar), cancellationSignal);
            } catch (SQLiteDatabaseCorruptException e16) {
                m2.e("MicroMsg.SubCoreClean", "doCalcResult, DB CorruptException: " + e16.getMessage(), null);
            }
            return sVar;
        } finally {
            xu4.f.u();
        }
    }
}
