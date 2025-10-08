package sm3;

import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes10.dex */
public final class i implements mm3.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f357503a;

    public i(l lVar) {
        this.f357503a = lVar;
    }

    @Override // mm3.f
    public final void a() {
        m2.j("MicroMsg.Rtos.RtosServiceImpl", "serviceConnectionCallback onServiceConnected", null);
        l lVar = this.f357503a;
        lVar.getClass();
        m2.j("MicroMsg.Rtos.RtosServiceImpl", "startRtosService init", null);
        lVar.f357509g.f338136a = 61;
        g0.INSTANCE.y(1904, 61);
        d0.d(z9.f182653e, new IPCInteger(0), om3.j.class, new j(lVar));
    }
}
