package h74;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes15.dex */
public final class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f259703d;

    public n(o oVar) {
        this.f259703d = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.j("MicroMsg.AudioRecorderImpl", "stop", null);
        o oVar = this.f259703d;
        if (oVar.f259709i) {
            wk.w wVar = oVar.f259714q;
            if (!((wVar == null || wVar.l()) ? false : true)) {
                oVar.f259709i = false;
                oVar.f259713p.b(new byte[2], 2);
                oVar.f259714q = null;
                return;
            }
        }
        m2.s("MicroMsg.AudioRecorderImpl", "not isRunning or MMPcmRecorder stop error", null);
    }
}
