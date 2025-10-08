package cr;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i f205409d;

    public c(i iVar) {
        this.f205409d = iVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.AccountService", "onAccountPostReset is to make ContactBlackListHelper Cache", null);
        ((m70.e) ((n70.z) bv4.n0.c(n70.z.class))).getClass();
        qp4.c.a();
        qp4.c.b();
        i iVar = this.f205409d;
        iVar.getClass();
        u55.c cVar = u55.c.f370179b;
        cVar.a(u55.b.HEAVY_USER_CONTACT, new e(iVar));
        cVar.a(u55.b.HEAVY_USER_SESSION, new f(iVar));
        cVar.a(u55.b.HEAVY_USER_STORAGE, new g(iVar));
        cVar.a(u55.b.HEAVY_USER_GAME, new h(iVar));
    }
}
