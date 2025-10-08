package om3;

import android.os.Bundle;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class a implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f321035d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f321036e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f321037f;

    public a(Bundle bundle, int i16, com.tencent.mm.ipcinvoker.r rVar) {
        this.f321035d = bundle;
        this.f321036e = i16;
        this.f321037f = rVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public final void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.Rtos.IPCBuildDeviceSecureChannel", "errType:" + i16 + ", errCode:" + i17 + ", errMsg:" + str, null);
        n1Var.setHasCallbackToQueue(true);
        com.tencent.mm.ipcinvoker.r rVar = this.f321037f;
        int i18 = this.f321036e;
        Bundle bundle = this.f321035d;
        if (i16 != 0 || i17 != 0) {
            qx2.e.c(bundle, "code", i17);
            qx2.e.c(bundle, "taskid", i18);
            if (rVar != null) {
                rVar.a(bundle);
            }
            m2.j("MicroMsg.Rtos.IPCBuildDeviceSecureChannel", "build channel Fail", null);
            return;
        }
        pm3.c cVar = (pm3.c) n1Var;
        if (cVar.L() == null) {
            m2.s("MicroMsg.Rtos.IPCBuildDeviceSecureChannel", "ticketScene.getResp() == null", null);
        }
        qx2.e.d(bundle, "handshke", pm3.c.f328895f.a(cVar.L()));
        qx2.e.c(bundle, "code", i17);
        qx2.e.c(bundle, "taskid", i18);
        if (rVar != null) {
            rVar.a(bundle);
        }
    }
}
