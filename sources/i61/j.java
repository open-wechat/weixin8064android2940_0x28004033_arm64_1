package i61;

import com.tencent.mm.plugin.cloudvoip.cloudvoice.service.o2;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class j implements b41.h {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f267221d;

    public j(s sVar, com.tencent.mm.plugin.appbrand.service.c0 c0Var) {
        this.f267221d = c0Var;
    }

    @Override // b41.h
    public void a(b41.c cVar) {
        m2.j("MicroMsg.OpenVoice.JsApiCloudVoiceJoinVoIPChat", "onStatusChange", null);
        if (cVar instanceof b41.a) {
            m2.j("MicroMsg.OpenVoice.JsApiCloudVoiceJoinVoIPChat", "onStatusChange:%s", ((b41.a) cVar).f11845a);
            ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).getClass();
            o2.INSTANCE.j(null, vw.g.ReasonInCommingCall);
        }
    }

    @Override // b41.h
    public androidx.lifecycle.y getLifecycleOwner() {
        return this.f267221d.I0().N;
    }
}
