package pg1;

import com.tencent.mm.autogen.events.BackupResetAccUinEvent;
import com.tencent.mm.autogen.events.CleanWxFileIndexEvent;
import com.tencent.mm.autogen.events.ShouldRescanMessagesEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import nt0.n8;
import rg0.j1;

/* loaded from: classes7.dex */
public class g implements v3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f326992a;

    public g(h hVar) {
        this.f326992a = hVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.v3
    public boolean a() {
        m2.j("MicroMsg.BakOldTempDbModel", "bakoldRecoverFromTempDb doInBackground start", null);
        m2.b();
        h hVar = this.f326992a;
        k kVar = hVar.f326994e;
        k kVar2 = k.f327002e;
        kVar.getClass();
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        n8.b().getClass();
        j1.i();
        j1.u().b(null);
        w6.c(j1.u().f() + ".tem", j1.u().f());
        w6.c(j1.u().g() + ".tem", j1.u().g());
        w6.c(j1.u().g() + ".tem-journal", j1.u().g() + "-journal");
        w6.c(j1.u().g() + ".tem-wal", j1.u().g() + "-wal");
        new CleanWxFileIndexEvent().e();
        rg0.m mVarB = j1.b();
        synchronized (mVarB.f345545c) {
            mVarB.z();
        }
        j1.b().p();
        k.d();
        new BackupResetAccUinEvent().e();
        m2.j("MicroMsg.BakOldTempDbModel", "bakoldRecoverFromTempDbImp finish cost time[%d]", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        w6.f(kg1.a.b());
        d dVarF = hVar.f326994e.f();
        dVarF.f326986b.post(new b(dVarF));
        m2.j("MicroMsg.BakOldTempDbModel", "bakoldRecoverFromTempDb doInBackground end", null);
        m2.b();
        return true;
    }

    @Override // com.tencent.mm.sdk.platformtools.v3
    public boolean b() {
        m2.j("MicroMsg.BakOldTempDbModel", "bakoldRecoverFromTempDb onPostExecute", null);
        this.f326992a.f326993d.run();
        new ShouldRescanMessagesEvent().e();
        return false;
    }

    public String toString() {
        return super.toString() + "|bakoldRecoverFromTempDb";
    }
}
