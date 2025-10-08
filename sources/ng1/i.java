package ng1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public class i implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f311099d;

    public i(j jVar) {
        this.f311099d = jVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        og1.c cVar = (og1.c) n1Var;
        m2.j("MicroMsg.BakPCServer", "onSceneEnd %s, %d, %d", cVar.f319461u.f336710d, Integer.valueOf(i16), Integer.valueOf(i17));
        synchronized (this.f311099d.f311100d) {
            this.f311099d.f311105i.remove(cVar.f319461u.f336710d);
            m2.j("MicroMsg.BakPCServer", "onSceneEnd left: size:%d", Integer.valueOf(this.f311099d.f311105i.size()));
            if (this.f311099d.f311105i.size() <= 10) {
                this.f311099d.f311100d.notifyAll();
            }
        }
        j jVar = this.f311099d;
        int i18 = jVar.f311109p + 1;
        jVar.f311109p = i18;
        if (i18 % 100 == 0) {
            jVar.getClass();
            System.gc();
            long jFreeMemory = Runtime.getRuntime().freeMemory() / 1000;
            long j16 = Runtime.getRuntime().totalMemory() / 1000;
            m2.j("MicroMsg.BakPCServer", "memoryInfo avail/total, dalvik[%dk, %dk, user:%dk], recoverCnt:%d", Long.valueOf(jFreeMemory), Long.valueOf(j16), Long.valueOf(j16 - jFreeMemory), Integer.valueOf(jVar.f311109p));
        }
        this.f311099d.b();
    }
}
