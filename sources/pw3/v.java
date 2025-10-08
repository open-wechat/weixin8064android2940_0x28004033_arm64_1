package pw3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f331587d;

    public v(w wVar) {
        this.f331587d = wVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper$4$2");
        w wVar = this.f331587d;
        if (a0.a(wVar.f331592c) != null) {
            a0.a(wVar.f331592c).u();
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper$4$2");
    }
}
