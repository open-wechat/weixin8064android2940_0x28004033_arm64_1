package qs1;

import com.tencent.mm.plugin.downloader.model.CloudGameAppInfoWrapper;
import com.tencent.mm.plugin.downloader.ui.GameCloudAppDownloadUI;
import com.tencent.mm.ui.widget.dialog.m3;

/* loaded from: classes9.dex */
public final class d0 implements m3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GameCloudAppDownloadUI f339466a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CloudGameAppInfoWrapper f339467b;

    public d0(GameCloudAppDownloadUI gameCloudAppDownloadUI, CloudGameAppInfoWrapper cloudGameAppInfoWrapper) {
        this.f339466a = gameCloudAppDownloadUI;
        this.f339467b = cloudGameAppInfoWrapper;
    }

    @Override // com.tencent.mm.ui.widget.dialog.m3
    public final void dismiss() {
        CloudGameAppInfoWrapper cloudGameAppInfoWrapper = this.f339467b;
        int i16 = cloudGameAppInfoWrapper.f91572g;
        String str = cloudGameAppInfoWrapper.f91571f;
        String str2 = cloudGameAppInfoWrapper.f91570e;
        GameCloudAppDownloadUI gameCloudAppDownloadUI = this.f339466a;
        GameCloudAppDownloadUI.M6(gameCloudAppDownloadUI, i16, str, str2, true);
        gameCloudAppDownloadUI.finish();
    }
}
