package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.autogen.events.SnsImageDownloadedEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import dl.wv;

/* loaded from: classes.dex */
public class a0 implements h0 {
    public a0(m0 m0Var) {
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onImageFinish(final String str, int i16, final boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.model.DownloadManager$1");
        zq.g.b(j0.class, new zq.o() { // from class: com.tencent.mm.plugin.sns.model.a0$$c
            @Override // zq.o
            public final boolean a(zq.n nVar) {
                SnsMethodCalculate.markStartTimeMs("lambda$onImageFinish$1", "com.tencent.mm.plugin.sns.model.DownloadManager$1");
                ((sw3.e) ((j0) nVar)).getClass();
                SnsMethodCalculate.markStartTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.fts.FTSSnsImageDownloadLogic");
                Boolean boolValueOf = Boolean.valueOf(z16);
                String str2 = str;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSSnsImageDownloadLogic", "[%s][media:%s]onImageFinish isOk=%s", "[image-flow]", str2, boolValueOf);
                SnsImageDownloadedEvent snsImageDownloadedEvent = new SnsImageDownloadedEvent();
                wv wvVar = snsImageDownloadedEvent.f52156g;
                wvVar.f214502a = 5;
                wvVar.f214504c = str2;
                wvVar.f214505d = f6.d(l4.ga(), str2) + pw3.x0.M(str2);
                snsImageDownloadedEvent.e();
                SnsMethodCalculate.markEndTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.fts.FTSSnsImageDownloadLogic");
                SnsMethodCalculate.markEndTimeMs("lambda$onImageFinish$1", "com.tencent.mm.plugin.sns.model.DownloadManager$1");
                return false;
            }
        });
        SnsMethodCalculate.markEndTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.model.DownloadManager$1");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onSetbg() {
        SnsMethodCalculate.markStartTimeMs("onSetbg", "com.tencent.mm.plugin.sns.model.DownloadManager$1");
        zq.g.b(j0.class, new a0$$b());
        SnsMethodCalculate.markEndTimeMs("onSetbg", "com.tencent.mm.plugin.sns.model.DownloadManager$1");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onSightFinish(final String str, final boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onSightFinish", "com.tencent.mm.plugin.sns.model.DownloadManager$1");
        zq.g.b(j0.class, new zq.o(str, z16) { // from class: com.tencent.mm.plugin.sns.model.a0$$a
            @Override // zq.o
            public final boolean a(zq.n nVar) {
                SnsMethodCalculate.markStartTimeMs("lambda$onSightFinish$3", "com.tencent.mm.plugin.sns.model.DownloadManager$1");
                ((sw3.e) ((j0) nVar)).getClass();
                SnsMethodCalculate.markStartTimeMs("onSightFinish", "com.tencent.mm.plugin.sns.fts.FTSSnsImageDownloadLogic");
                SnsMethodCalculate.markEndTimeMs("onSightFinish", "com.tencent.mm.plugin.sns.fts.FTSSnsImageDownloadLogic");
                SnsMethodCalculate.markEndTimeMs("lambda$onSightFinish$3", "com.tencent.mm.plugin.sns.model.DownloadManager$1");
                return false;
            }
        });
        SnsMethodCalculate.markEndTimeMs("onSightFinish", "com.tencent.mm.plugin.sns.model.DownloadManager$1");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onThumbFinish(final String str) {
        SnsMethodCalculate.markStartTimeMs("onThumbFinish", "com.tencent.mm.plugin.sns.model.DownloadManager$1");
        zq.g.b(j0.class, new zq.o() { // from class: com.tencent.mm.plugin.sns.model.a0$$d
            @Override // zq.o
            public final boolean a(zq.n nVar) {
                SnsMethodCalculate.markStartTimeMs("lambda$onThumbFinish$0", "com.tencent.mm.plugin.sns.model.DownloadManager$1");
                ((sw3.e) ((j0) nVar)).getClass();
                SnsMethodCalculate.markStartTimeMs("onThumbFinish", "com.tencent.mm.plugin.sns.fts.FTSSnsImageDownloadLogic");
                String str2 = str;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSSnsImageDownloadLogic", "[%s][media:%s]onThumbFinish ", "[image-flow]", str2);
                SnsImageDownloadedEvent snsImageDownloadedEvent = new SnsImageDownloadedEvent();
                wv wvVar = snsImageDownloadedEvent.f52156g;
                wvVar.f214502a = 2;
                wvVar.f214504c = str2;
                wvVar.f214505d = f6.d(l4.ga(), str2) + pw3.x0.X(str2);
                snsImageDownloadedEvent.e();
                SnsMethodCalculate.markEndTimeMs("onThumbFinish", "com.tencent.mm.plugin.sns.fts.FTSSnsImageDownloadLogic");
                SnsMethodCalculate.markEndTimeMs("lambda$onThumbFinish$0", "com.tencent.mm.plugin.sns.model.DownloadManager$1");
                return false;
            }
        });
        SnsMethodCalculate.markEndTimeMs("onThumbFinish", "com.tencent.mm.plugin.sns.model.DownloadManager$1");
    }
}
