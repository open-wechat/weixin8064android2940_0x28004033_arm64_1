package qs1;

import android.view.View;
import com.tencent.mm.plugin.downloader.model.CloudGameAppInfoWrapper;
import com.tencent.mm.plugin.downloader.ui.GameCloudAppDownloadUI;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f339469d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ os1.a f339470e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ CloudGameAppInfoWrapper f339471f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ GameCloudAppDownloadUI f339472g;

    public f(boolean z16, os1.a aVar, CloudGameAppInfoWrapper cloudGameAppInfoWrapper, GameCloudAppDownloadUI gameCloudAppDownloadUI) {
        this.f339469d = z16;
        this.f339470e = aVar;
        this.f339471f = cloudGameAppInfoWrapper;
        this.f339472g = gameCloudAppDownloadUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/downloader/ui/GameCloudAppDownloadUI$initDialog$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean z16 = this.f339469d;
        rs1.s sVar = rs1.s.f348964a;
        GameCloudAppDownloadUI gameCloudAppDownloadUI = this.f339472g;
        CloudGameAppInfoWrapper cloudGameAppInfoWrapper = this.f339471f;
        if (z16) {
            os1.a aVar = this.f339470e;
            if (aVar != null) {
                rs1.l.a(aVar.field_downloadId, false, null);
                sVar.c(44L, cloudGameAppInfoWrapper.f91570e, cloudGameAppInfoWrapper.f91573h.f91556f, cloudGameAppInfoWrapper.f91571f);
            }
        } else {
            GameCloudAppDownloadUI.K6(gameCloudAppDownloadUI, cloudGameAppInfoWrapper.f91573h);
            sVar.c(23L, cloudGameAppInfoWrapper.f91570e, cloudGameAppInfoWrapper.f91573h.f91556f, cloudGameAppInfoWrapper.f91571f);
        }
        GameCloudAppDownloadUI.M6(gameCloudAppDownloadUI, cloudGameAppInfoWrapper.f91572g, cloudGameAppInfoWrapper.f91571f, cloudGameAppInfoWrapper.f91570e, false);
        ie0.a.h(this, "com/tencent/mm/plugin/downloader/ui/GameCloudAppDownloadUI$initDialog$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
