package qs1;

import android.view.View;
import com.tencent.mm.plugin.downloader.model.CloudGameAppInfoWrapper;
import com.tencent.mm.plugin.downloader.ui.GameCloudAppDownloadUI;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class u implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameCloudAppDownloadUI f339498d;

    public u(GameCloudAppDownloadUI gameCloudAppDownloadUI) {
        this.f339498d = gameCloudAppDownloadUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/downloader/ui/GameCloudAppDownloadUI$mDownloadListener$1$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        GameCloudAppDownloadUI gameCloudAppDownloadUI = this.f339498d;
        CloudGameAppInfoWrapper cloudGameAppInfoWrapper = gameCloudAppDownloadUI.f91861h;
        if (cloudGameAppInfoWrapper == null) {
            kotlin.jvm.internal.o.o("mAppInfoWrapper");
            throw null;
        }
        GameCloudAppDownloadUI.K6(gameCloudAppDownloadUI, cloudGameAppInfoWrapper.f91573h);
        ie0.a.h(this, "com/tencent/mm/plugin/downloader/ui/GameCloudAppDownloadUI$mDownloadListener$1$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
