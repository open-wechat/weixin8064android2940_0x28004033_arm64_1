package t90;

import com.tencent.mm.autogen.events.SnsImageDownloadedEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.storage.w6;
import dl.wv;

/* loaded from: classes4.dex */
public class u5 extends com.tencent.mm.sdk.event.n {
    public u5() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.SnsImageDownloadListener");
        SnsImageDownloadedEvent snsImageDownloadedEvent = (SnsImageDownloadedEvent) iEvent;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.SnsImageDownloadListener");
        if (snsImageDownloadedEvent instanceof SnsImageDownloadedEvent) {
            wv wvVar = snsImageDownloadedEvent.f52156g;
            int i16 = wvVar.f214502a;
            w6 w6Var = w6.f183867m;
            if (i16 == 1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsImageDownloadListener", "[%s][media:%s]start do download ", "[image-flow]", wvVar.f214503b.f408099d);
                pw3.q0 q0Var = new pw3.q0(wvVar.f214503b);
                q0Var.d(1);
                q0Var.e(wvVar.f214503b.f408099d);
                if (wvVar.f214503b.f408100e == 6) {
                    com.tencent.mm.plugin.sns.model.l4.Zb().d(wvVar.f214503b, 5, q0Var, w6Var);
                } else {
                    com.tencent.mm.plugin.sns.model.l4.Zb().d(wvVar.f214503b, 1, q0Var, w6Var);
                }
            } else if (i16 == 3) {
                String str = com.tencent.mm.plugin.sns.model.f6.d(com.tencent.mm.plugin.sns.model.l4.ga(), wvVar.f214504c) + pw3.x0.X(wvVar.f214504c);
                wvVar.f214505d = str;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsImageDownloadListener", "[%s][media:%s]GENERATE_PATH:%s", "[image-flow]", wvVar.f214504c, str);
            } else if (i16 == 4) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsImageDownloadListener", "[%s][media:%s]start do download big img", "[image-flow]", wvVar.f214503b.f408099d);
                pw3.q0 q0Var2 = new pw3.q0(wvVar.f214503b);
                q0Var2.d(3);
                q0Var2.e(wvVar.f214503b.f408099d);
                if (wvVar.f214503b.f408100e == 6) {
                    com.tencent.mm.plugin.sns.model.l4.Zb().d(wvVar.f214503b, 4, null, w6Var);
                } else {
                    com.tencent.mm.plugin.sns.model.l4.Zb().d(wvVar.f214503b, 2, q0Var2, w6Var);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.SnsImageDownloadListener");
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.SnsImageDownloadListener");
        return false;
    }
}
