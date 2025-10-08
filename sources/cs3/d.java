package cs3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class d implements ts1.b {

    /* renamed from: a, reason: collision with root package name */
    public static final d f205754a = new d();

    @Override // ts1.b
    public final void a(ts1.a aVar, long j16) {
        SnsMethodCalculate.markStartTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.AddDownloadTaskStraight$startDownload$1");
        com.tencent.mm.sdk.platformtools.m2.j("SnsAdJs.Download", "download id is " + j16 + ", result = " + aVar, null);
        SnsMethodCalculate.markEndTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.AddDownloadTaskStraight$startDownload$1");
    }
}
