package ka1;

import com.tencent.mars.cdn.CronetLogic;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ia1.b0;

/* loaded from: classes8.dex */
public class a extends de5.b {

    /* renamed from: e */
    public final /* synthetic */ e f287911e;

    public a(e eVar) {
        this.f287911e = eVar;
    }

    @Override // de5.g
    public String getKey() {
        return "AppBrandNetworkUploadWorker#TimerTask";
    }

    @Override // java.lang.Runnable
    public void run() {
        e eVar = this.f287911e;
        m2.e("MicroMsg.AppBrandNetworkUploadWorker", "call cronet time out taskid:%s,timeout:%d,url:%s", eVar.f287935w, Integer.valueOf(eVar.f287931s), this.f287911e.f287925m);
        if (this.f287911e.f287923h) {
            m2.e("MicroMsg.AppBrandNetworkUploadWorker", "call cronet time out already callback", null);
        } else {
            this.f287911e.f287923h = true;
            e eVar2 = this.f287911e;
            ((b0) eVar2.f287921f).a(eVar2.f287927o, eVar2.f287925m, "fail:time out", 5);
        }
        ((q91.c) ((com.tencent.mm.plugin.appbrand.profile.a) uc.f.d(com.tencent.mm.plugin.appbrand.profile.a.class, true))).c(1791L, 6L, 1L, false);
        if (x8.K0(this.f287911e.f287937y)) {
            return;
        }
        CronetLogic.cancelCronetTask(this.f287911e.f287937y);
    }
}
