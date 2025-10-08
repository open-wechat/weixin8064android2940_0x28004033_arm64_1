package ts3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import tw4.g4;
import tw4.o4;

/* loaded from: classes4.dex */
public final class e implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public static final e f366858d = new e();

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        SnsMethodCalculate.markStartTimeMs("onCreateMMMenu", "com.tencent.mm.plugin.sns.ad.landingpage.helper.download.DownloadDialogHelper$showRetentionDialogInner$sheet$1$1");
        if (g4Var != null) {
            g4Var.add(0, 1, 0, R.string.j8d);
            g4Var.add(0, 2, 0, R.string.j8f);
            g4Var.add(0, 3, 0, R.string.j8e);
        }
        SnsMethodCalculate.markEndTimeMs("onCreateMMMenu", "com.tencent.mm.plugin.sns.ad.landingpage.helper.download.DownloadDialogHelper$showRetentionDialogInner$sheet$1$1");
    }
}
