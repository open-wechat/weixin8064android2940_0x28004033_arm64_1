package cr3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.sns.ad.download.DownloadHelper;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

/* loaded from: classes4.dex */
public final class q implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DownloadHelper f205618d;

    public q(DownloadHelper downloadHelper) {
        this.f205618d = downloadHelper;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        SnsMethodCalculate.markStartTimeMs("onCancel", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doExternalClick$1$1");
        DownloadHelper downloadHelper = this.f205618d;
        downloadHelper.getClass();
        SnsMethodCalculate.markStartTimeMs("getScope", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        x0 x0Var = downloadHelper.f152898o;
        SnsMethodCalculate.markEndTimeMs("getScope", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        if (x0Var != null) {
            y0.c(x0Var, null);
        }
        SnsMethodCalculate.markEndTimeMs("onCancel", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doExternalClick$1$1");
    }
}
