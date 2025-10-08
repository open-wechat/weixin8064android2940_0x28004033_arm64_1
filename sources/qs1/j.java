package qs1;

import android.view.View;
import com.tencent.mm.plugin.downloader.model.CloudGameAppInfoWrapper;
import com.tencent.mm.plugin.downloader.ui.GameCloudAppDownloadUI;
import com.tencent.mm.ui.widget.dialog.o3;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameCloudAppDownloadUI f339480d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CloudGameAppInfoWrapper f339481e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o3 f339482f;

    public j(GameCloudAppDownloadUI gameCloudAppDownloadUI, CloudGameAppInfoWrapper cloudGameAppInfoWrapper, o3 o3Var) {
        this.f339480d = gameCloudAppDownloadUI;
        this.f339481e = cloudGameAppInfoWrapper;
        this.f339482f = o3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/downloader/ui/GameCloudAppDownloadUI$initDialog$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        GameCloudAppDownloadUI gameCloudAppDownloadUI = this.f339480d;
        gameCloudAppDownloadUI.f91859f = true;
        CloudGameAppInfoWrapper cloudGameAppInfoWrapper = this.f339481e;
        GameCloudAppDownloadUI.M6(gameCloudAppDownloadUI, cloudGameAppInfoWrapper.f91572g, cloudGameAppInfoWrapper.f91571f, cloudGameAppInfoWrapper.f91570e, false);
        this.f339482f.z();
        GameCloudAppDownloadUI.L6(gameCloudAppDownloadUI, gameCloudAppDownloadUI, cloudGameAppInfoWrapper.f91569d);
        rs1.s.f348964a.c(40L, cloudGameAppInfoWrapper.f91570e, cloudGameAppInfoWrapper.f91573h.f91556f, cloudGameAppInfoWrapper.f91571f);
        ie0.a.h(this, "com/tencent/mm/plugin/downloader/ui/GameCloudAppDownloadUI$initDialog$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
