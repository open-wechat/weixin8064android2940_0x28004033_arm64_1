package m53;

import com.tencent.mm.sdk.platformtools.m2;
import gf5.po;
import urgen.ur_54A4.UR_76CA;
import wq4.lk2;

/* loaded from: classes2.dex */
public final class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f302713d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n53.s f302714e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ lk2 f302715f;

    public o(q qVar, n53.s sVar, lk2 lk2Var) {
        this.f302713d = qVar;
        this.f302714e = sVar;
        this.f302715f = lk2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        po poVar;
        q qVar = this.f302713d;
        qVar.getClass();
        lk2 lk2Var = this.f302715f;
        if (lk2Var == null) {
            poVar = null;
        } else {
            try {
                poVar = new po();
                poVar.parseFrom(lk2Var.toByteArray());
            } catch (Exception e16) {
                m2.n("MicroMsg.LongVideoFeedsPrefetchService", e16, "LongVideo-Trace, doCheckPrefetch ex:", new Object[0]);
            }
        }
        StringBuilder sb6 = new StringBuilder("LongVideo-Trace, real call prefetch redDotCtrlInfo:[business_type:");
        sb6.append(lk2Var != null ? Integer.valueOf(lk2Var.f404153z) : null);
        sb6.append(", uuid:");
        sb6.append(lk2Var != null ? lk2Var.f404151x : null);
        sb6.append(']');
        m2.j("MicroMsg.LongVideoFeedsPrefetchService", sb6.toString(), null);
        j jVar = new j(lk2Var, qVar);
        n53.u uVar = (n53.u) this.f302714e;
        uVar.getClass();
        byte[] byteArray = poVar != null ? poVar.toByteArray() : null;
        n53.q qVar2 = new n53.q();
        qVar2.f308981d = jVar;
        UR_76CA.UR_98BD(uVar.getCppPointer(), byteArray, qVar2);
    }
}
