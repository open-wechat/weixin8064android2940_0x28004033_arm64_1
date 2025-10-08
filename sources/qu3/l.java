package qu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes.dex */
public final class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.p f340332d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f340333e;

    public l(di5.p pVar, String str) {
        this.f340332d = pVar;
        this.f340333e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdDownloadResourceHelper$downloadVideoForAdResource$1");
        di5.p pVar = this.f340332d;
        if (pVar != null) {
            pVar.invoke(this.f340333e, Boolean.TRUE);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdDownloadResourceHelper$downloadVideoForAdResource$1");
    }
}
