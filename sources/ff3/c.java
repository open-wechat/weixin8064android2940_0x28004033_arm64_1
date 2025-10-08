package ff3;

import bv4.n0;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tenpay.tsm.TSMException;
import gl.l1;
import lt4.d0;
import lt4.h0;
import ug0.o;
import we3.n;

/* loaded from: classes7.dex */
public final class c extends ug0.g {

    /* renamed from: f */
    public final int f228696f;

    /* renamed from: g */
    public final int f228697g;

    /* renamed from: h */
    public final int f228698h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(o plugin) {
        super(plugin);
        kotlin.jvm.internal.o.g(plugin, "plugin");
        this.f228696f = -10041;
        this.f228697g = -5103059;
        this.f228698h = TSMException.ERR_ARG_IN;
    }

    public final void I3(String msgId) {
        kotlin.jvm.internal.o.g(msgId, "msgId");
        n nVar = (n) n0.c(n.class);
        nVar.requireAccountInitialized();
        nVar.A.P3(msgId, 5);
        m2.j("MicroMsg.C2CPreDownloadPLC", "c2c pre download: downloaded by other way, msgSvrId_type:".concat(msgId), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void J3(com.tencent.mm.storage.i8 r32) {
        /*
            Method dump skipped, instructions count: 1913
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ff3.c.J3(com.tencent.mm.storage.i8):void");
    }

    public final void K3(i8 msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        n nVar = (n) n0.c(n.class);
        nVar.requireAccountInitialized();
        jf3.b bVar = nVar.A;
        long msgId = msg.getMsgId();
        bVar.getClass();
        h0 h0VarI = l1.f250688w.i(Long.valueOf(msgId));
        d0 d0VarI = l1.f250686u.i();
        d0VarI.f300464c = "MicroMsg.C2CPreDownloadStorage";
        d0VarI.f300465d = h0VarI;
        for (jf3.a aVar : d0VarI.a().k(bVar.f182664g.L2(), jf3.a.class)) {
            n nVar2 = (n) n0.c(n.class);
            nVar2.requireAccountInitialized();
            nVar2.B.d(msg.getMsgId(), aVar.K0(), msg.P0());
            n nVar3 = (n) n0.c(n.class);
            nVar3.requireAccountInitialized();
            jf3.b bVar2 = nVar3.A;
            String strJ0 = aVar.J0();
            kotlin.jvm.internal.o.f(strJ0, "getMsgItemId(...)");
            bVar2.L3(strJ0);
        }
    }

    public final void L3() {
        n nVar = (n) n0.c(n.class);
        nVar.requireAccountInitialized();
        gf3.j jVar = nVar.B;
        kotlin.jvm.internal.o.f(jVar, "getC2CMsgPreDownloader(...)");
        jVar.h(false);
    }

    public final void M3(String msgItemId) {
        n nVar = (n) n0.c(n.class);
        nVar.requireAccountInitialized();
        gf3.j jVar = nVar.B;
        jVar.getClass();
        kotlin.jvm.internal.o.g(msgItemId, "msgItemId");
        us4.i.d((LifecycleScope) ((oh5.n) jVar.f238020h).getValue(), null, new gf3.g(msgItemId, jVar, null), 1, null);
    }
}
