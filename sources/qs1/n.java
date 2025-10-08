package qs1;

import android.view.View;
import com.tencent.mm.plugin.downloader.model.CloudGameAppInfoWrapper;
import com.tencent.mm.plugin.downloader.ui.GameCloudAppDownloadUI;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class n implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameCloudAppDownloadUI f339490d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CloudGameAppInfoWrapper f339491e;

    public n(GameCloudAppDownloadUI gameCloudAppDownloadUI, CloudGameAppInfoWrapper cloudGameAppInfoWrapper) {
        this.f339490d = gameCloudAppDownloadUI;
        this.f339491e = cloudGameAppInfoWrapper;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/downloader/ui/GameCloudAppDownloadUI$initDialog$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String str = this.f339491e.f91573h.f91563p;
        GameCloudAppDownloadUI gameCloudAppDownloadUI = this.f339490d;
        GameCloudAppDownloadUI.L6(gameCloudAppDownloadUI, gameCloudAppDownloadUI, str);
        ie0.a.h(this, "com/tencent/mm/plugin/downloader/ui/GameCloudAppDownloadUI$initDialog$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
