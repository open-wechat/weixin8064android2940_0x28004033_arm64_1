package cr3;

import android.content.Context;
import com.tencent.mm.plugin.sns.ad.download.DownloadHelper;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DownloadHelper f205662d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(DownloadHelper downloadHelper) {
        super(0);
        this.f205662d = downloadHelper;
    }

    @Override // di5.a
    public Object invoke() {
        Object gVar;
        Integer numE;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$mAdDownloadAppHalfScreenHelper$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$mAdDownloadAppHalfScreenHelper$2");
        DownloadHelper downloadHelper = this.f205662d;
        jr3.a aVarE = DownloadHelper.e(downloadHelper);
        if ((aVarE == null || (numE = aVarE.e()) == null || numE.intValue() != 4) ? false : true) {
            Context contextI = downloadHelper.i();
            SnsMethodCalculate.markStartTimeMs("getMHalfScreenListener", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
            SnsMethodCalculate.markEndTimeMs("getMHalfScreenListener", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
            gVar = new ir3.k(contextI, downloadHelper.f152892f);
        } else {
            gVar = new ir3.g(downloadHelper.i());
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$mAdDownloadAppHalfScreenHelper$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$mAdDownloadAppHalfScreenHelper$2");
        return gVar;
    }
}
