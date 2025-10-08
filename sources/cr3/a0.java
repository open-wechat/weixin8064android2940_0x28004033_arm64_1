package cr3;

import com.tencent.mm.plugin.sns.ad.download.DownloadHelper;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DownloadHelper f205558d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(DownloadHelper downloadHelper) {
        super(0);
        this.f205558d = downloadHelper;
    }

    @Override // di5.a
    public Object invoke() {
        Integer numE;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$mDownloadCallback$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$mDownloadCallback$2");
        DownloadHelper downloadHelper = this.f205558d;
        WeakReference weakReference = new WeakReference(downloadHelper);
        jr3.a aVarE = DownloadHelper.e(downloadHelper);
        o oVar = new o(weakReference, (aVarE == null || (numE = aVarE.e()) == null) ? 0 : numE.intValue());
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$mDownloadCallback$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$mDownloadCallback$2");
        return oVar;
    }
}
