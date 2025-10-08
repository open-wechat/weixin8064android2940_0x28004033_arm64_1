package cr3;

import com.tencent.mm.plugin.sns.ad.download.DownloadHelper;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import tw4.e1;

/* loaded from: classes4.dex */
public final class c0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ DownloadHelper f205561d;

    /* renamed from: e */
    public final /* synthetic */ String f205562e;

    public c0(DownloadHelper downloadHelper, String str) {
        this.f205561d = downloadHelper;
        this.f205562e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$showToast$1");
        e1.S(this.f205561d.i(), this.f205562e);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$showToast$1");
    }
}
