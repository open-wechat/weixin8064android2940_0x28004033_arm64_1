package ti1;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public final class j0 implements com.tencent.mm.ipcinvoker.s {

    /* renamed from: d */
    public final /* synthetic */ co4.n f364703d;

    public j0(co4.n nVar) {
        this.f364703d = nVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        IPCBoolean data = (IPCBoolean) obj;
        kotlin.jvm.internal.o.g(data, "data");
        m2.j("MicroMsg.proc.LightPushServiceImpl", "on auto light push mode.", null);
        com.tencent.mm.booter.e eVar = (com.tencent.mm.booter.e) this.f364703d;
        eVar.getClass();
        m2.j("MicroMsg.CoreService", "on Success.", null);
        eVar.f60418b.d(eVar.f60417a);
    }

    @Override // com.tencent.mm.ipcinvoker.s
    public void b(Exception e16) {
        kotlin.jvm.internal.o.g(e16, "e");
        m2.n("MicroMsg.proc.LightPushServiceImpl", e16, "onAutoLightPushMode onCaughtInvokeException: " + e16.getMessage(), new Object[0]);
        com.tencent.mm.booter.e eVar = (com.tencent.mm.booter.e) this.f364703d;
        eVar.getClass();
        m2.j("MicroMsg.CoreService", "on Failed.", null);
        eVar.f60418b.d(eVar.f60417a);
    }

    @Override // com.tencent.mm.ipcinvoker.s
    public void d() {
        m2.j("MicroMsg.proc.LightPushServiceImpl", "onAutoLightPushMode onBridgeNotFound", null);
        com.tencent.mm.booter.e eVar = (com.tencent.mm.booter.e) this.f364703d;
        eVar.getClass();
        m2.j("MicroMsg.CoreService", "on Failed.", null);
        eVar.f60418b.d(eVar.f60417a);
    }
}
