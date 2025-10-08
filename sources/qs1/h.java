package qs1;

import android.view.View;
import com.tencent.mm.plugin.downloader.model.CloudGameAppInfoWrapper;
import com.tencent.mm.plugin.downloader.ui.GameCloudAppDownloadUI;
import com.tencent.mm.ui.widget.dialog.o3;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class h implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameCloudAppDownloadUI f339476d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CloudGameAppInfoWrapper f339477e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o3 f339478f;

    public h(GameCloudAppDownloadUI gameCloudAppDownloadUI, CloudGameAppInfoWrapper cloudGameAppInfoWrapper, o3 o3Var) {
        this.f339476d = gameCloudAppDownloadUI;
        this.f339477e = cloudGameAppInfoWrapper;
        this.f339478f = o3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/downloader/ui/GameCloudAppDownloadUI$initDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        CloudGameAppInfoWrapper cloudGameAppInfoWrapper = this.f339477e;
        GameCloudAppDownloadUI.M6(this.f339476d, cloudGameAppInfoWrapper.f91572g, cloudGameAppInfoWrapper.f91571f, cloudGameAppInfoWrapper.f91570e, true);
        this.f339478f.z();
        rs1.s.f348964a.c(4L, cloudGameAppInfoWrapper.f91570e, cloudGameAppInfoWrapper.f91573h.f91556f, cloudGameAppInfoWrapper.f91571f);
        ie0.a.h(this, "com/tencent/mm/plugin/downloader/ui/GameCloudAppDownloadUI$initDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
