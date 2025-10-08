package ki3;

import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.WebviewFullSnapshotActionReportStruct;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.plugin.parent.WebviewScreenShotPluginLayout;
import java.util.ArrayList;
import vj.q9;
import vj.y7;

/* loaded from: classes13.dex */
public final class h2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q2 f290076d;

    public h2(q2 q2Var) {
        this.f290076d = q2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/EditWebViewScreenshotPlugin$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WebviewScreenShotPluginLayout webviewScreenShotPluginLayout = (WebviewScreenShotPluginLayout) this.f290076d.f290205e;
        webviewScreenShotPluginLayout.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EditPhotoPluginLayout", "report Favorite", null);
        WebviewFullSnapshotActionReportStruct webviewFullSnapshotActionReportStruct = new WebviewFullSnapshotActionReportStruct();
        webviewFullSnapshotActionReportStruct.f60044e = 4L;
        webviewFullSnapshotActionReportStruct.f60046g = 1L;
        b2 b2Var = webviewScreenShotPluginLayout.editPhotoWrapper;
        q9 q9Var = b2Var.f289957i;
        y7 y7VarB = q9Var != null ? q9Var.b() : null;
        kotlin.jvm.internal.o.d(y7VarB);
        webviewFullSnapshotActionReportStruct.f60045f = (((fs4.n) y7VarB).g() && b2Var.b()) ? 1L : 0L;
        RecordConfigProvider recordConfigProvider = webviewScreenShotPluginLayout.configProvider;
        webviewFullSnapshotActionReportStruct.p(recordConfigProvider != null ? recordConfigProvider.W : null);
        webviewFullSnapshotActionReportStruct.k();
        b2Var.a(true, new ui3.j2(webviewScreenShotPluginLayout));
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/EditWebViewScreenshotPlugin$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
