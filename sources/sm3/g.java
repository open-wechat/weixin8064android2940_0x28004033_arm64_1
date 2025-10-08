package sm3;

import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class g implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f357501d;

    public g(l lVar) {
        this.f357501d = lVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) throws Throwable {
        int i16 = ((IPCInteger) obj).f64404d;
        m2.j("MicroMsg.Rtos.RtosServiceImpl", "errorCode " + i16, null);
        l lVar = this.f357501d;
        lVar.f357509g.f338139d = i16;
        if (i16 == 1) {
            lVar.ya();
        }
        lVar.sa(lVar.f357509g);
        m2.j("MicroMsg.Rtos.RtosServiceImpl", "HandleStartUpCheck end", null);
    }
}
