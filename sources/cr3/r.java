package cr3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.sns.ad.download.DownloadHelper;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

/* loaded from: classes4.dex */
public final class r implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DownloadHelper f205619d;

    public r(DownloadHelper downloadHelper) {
        this.f205619d = downloadHelper;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        SnsMethodCalculate.markStartTimeMs("onDismiss", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doExternalClick$1$2");
        DownloadHelper downloadHelper = this.f205619d;
        downloadHelper.getClass();
        SnsMethodCalculate.markStartTimeMs("getScope", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        x0 x0Var = downloadHelper.f152898o;
        SnsMethodCalculate.markEndTimeMs("getScope", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        if (x0Var != null) {
            y0.c(x0Var, null);
        }
        SnsMethodCalculate.markEndTimeMs("onDismiss", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doExternalClick$1$2");
    }
}
