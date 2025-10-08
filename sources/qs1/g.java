package qs1;

import android.view.View;
import com.tencent.mm.plugin.downloader.model.CloudGameAppInfoWrapper;
import com.tencent.mm.plugin.downloader.ui.GameCloudAppDownloadUI;
import com.tencent.mm.ui.widget.dialog.o3;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameCloudAppDownloadUI f339473d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CloudGameAppInfoWrapper f339474e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o3 f339475f;

    public g(GameCloudAppDownloadUI gameCloudAppDownloadUI, CloudGameAppInfoWrapper cloudGameAppInfoWrapper, o3 o3Var) {
        this.f339473d = gameCloudAppDownloadUI;
        this.f339474e = cloudGameAppInfoWrapper;
        this.f339475f = o3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/downloader/ui/GameCloudAppDownloadUI$initDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        CloudGameAppInfoWrapper cloudGameAppInfoWrapper = this.f339474e;
        GameCloudAppDownloadUI.M6(this.f339473d, cloudGameAppInfoWrapper.f91572g, cloudGameAppInfoWrapper.f91571f, cloudGameAppInfoWrapper.f91570e, true);
        this.f339475f.z();
        rs1.s.f348964a.c(4L, cloudGameAppInfoWrapper.f91570e, cloudGameAppInfoWrapper.f91573h.f91556f, cloudGameAppInfoWrapper.f91571f);
        ie0.a.h(this, "com/tencent/mm/plugin/downloader/ui/GameCloudAppDownloadUI$initDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
