package ki3;

import android.view.View;
import com.tencent.mm.plugin.recordvideo.plugin.parent.WebviewScreenShotPluginLayout;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class g2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q2 f290059d;

    public g2(q2 q2Var) {
        this.f290059d = q2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/EditWebViewScreenshotPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WebviewScreenShotPluginLayout webviewScreenShotPluginLayout = (WebviewScreenShotPluginLayout) this.f290059d.f290205e;
        webviewScreenShotPluginLayout.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EditPhotoPluginLayout", "do Retransmit", null);
        webviewScreenShotPluginLayout.editPhotoWrapper.a(true, new ui3.k2(webviewScreenShotPluginLayout));
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/EditWebViewScreenshotPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
