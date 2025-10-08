package ui3;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.WebviewFullSnapshotActionReportStruct;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.plugin.parent.WebviewScreenShotPluginLayout;
import vj.q9;
import vj.y7;

/* loaded from: classes13.dex */
public final class n2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebviewScreenShotPluginLayout f373162d;

    public n2(WebviewScreenShotPluginLayout webviewScreenShotPluginLayout) {
        this.f373162d = webviewScreenShotPluginLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WebviewScreenShotPluginLayout webviewScreenShotPluginLayout = this.f373162d;
        Context context = webviewScreenShotPluginLayout.getContext();
        if ((context instanceof Activity ? (Activity) context : null) != null) {
            Context context2 = webviewScreenShotPluginLayout.getContext();
            kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type android.app.Activity");
            com.tencent.mm.ui.widget.snackbar.j.b(webviewScreenShotPluginLayout.getContext().getString(R.string.f_p), null, (Activity) context2, null, null);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EditPhotoPluginLayout", "report share", null);
        WebviewFullSnapshotActionReportStruct webviewFullSnapshotActionReportStruct = new WebviewFullSnapshotActionReportStruct();
        webviewFullSnapshotActionReportStruct.f60044e = 3L;
        webviewFullSnapshotActionReportStruct.f60046g = 1L;
        q9 q9Var = webviewScreenShotPluginLayout.getEditPhotoWrapper().f289957i;
        y7 y7VarB = q9Var != null ? q9Var.b() : null;
        kotlin.jvm.internal.o.d(y7VarB);
        webviewFullSnapshotActionReportStruct.f60045f = (((fs4.n) y7VarB).g() && webviewScreenShotPluginLayout.getEditPhotoWrapper().b()) ? 1L : 0L;
        RecordConfigProvider configProvider = webviewScreenShotPluginLayout.getConfigProvider();
        webviewFullSnapshotActionReportStruct.p(configProvider != null ? configProvider.W : null);
        webviewFullSnapshotActionReportStruct.k();
    }
}
