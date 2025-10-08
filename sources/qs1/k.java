package qs1;

import android.view.View;
import com.tencent.mm.plugin.downloader.model.CloudGameAppInfoWrapper;
import com.tencent.mm.plugin.downloader.ui.GameCloudAppDownloadUI;
import com.tencent.mm.ui.widget.dialog.o3;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameCloudAppDownloadUI f339483d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CloudGameAppInfoWrapper f339484e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o3 f339485f;

    public k(GameCloudAppDownloadUI gameCloudAppDownloadUI, CloudGameAppInfoWrapper cloudGameAppInfoWrapper, o3 o3Var) {
        this.f339483d = gameCloudAppDownloadUI;
        this.f339484e = cloudGameAppInfoWrapper;
        this.f339485f = o3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/downloader/ui/GameCloudAppDownloadUI$initDialog$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        CloudGameAppInfoWrapper cloudGameAppInfoWrapper = this.f339484e;
        GameCloudAppDownloadUI.M6(this.f339483d, cloudGameAppInfoWrapper.f91572g, cloudGameAppInfoWrapper.f91571f, cloudGameAppInfoWrapper.f91570e, true);
        this.f339485f.z();
        rs1.s.f348964a.c(4L, cloudGameAppInfoWrapper.f91570e, cloudGameAppInfoWrapper.f91573h.f91556f, cloudGameAppInfoWrapper.f91571f);
        ie0.a.h(this, "com/tencent/mm/plugin/downloader/ui/GameCloudAppDownloadUI$initDialog$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
