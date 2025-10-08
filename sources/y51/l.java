package y51;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f430032d;

    public l(m mVar) {
        this.f430032d = mVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m mVar = this.f430032d;
        m2.j("MicroMsg.HCEServiceMgr", "HCEService timer check, timeLimit: %d, hasCommandNotResponded: %b", Integer.valueOf(mVar.f430033a.f430040c), Boolean.valueOf(mVar.f430033a.f430042e));
        o oVar = mVar.f430033a;
        oVar.f430044g = true;
        o.a(oVar, o.f430035l, true, oVar.f430048k);
    }
}
