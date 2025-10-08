package ts3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import tw4.g4;
import tw4.o4;

/* loaded from: classes4.dex */
public final class b implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public static final b f366855d = new b();

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        SnsMethodCalculate.markStartTimeMs("onCreateMMMenu", "com.tencent.mm.plugin.sns.ad.landingpage.helper.download.DownloadDialogHelper$showDeletionDialogInner$sheet$1$1");
        if (g4Var != null) {
            g4Var.add(0, 1, 0, R.string.j6u);
        }
        SnsMethodCalculate.markEndTimeMs("onCreateMMMenu", "com.tencent.mm.plugin.sns.ad.landingpage.helper.download.DownloadDialogHelper$showDeletionDialogInner$sheet$1$1");
    }
}
