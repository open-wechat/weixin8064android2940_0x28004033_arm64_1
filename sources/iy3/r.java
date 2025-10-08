package iy3;

import com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class r implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SnsAlbumUI f275146d;

    public r(SnsAlbumUI snsAlbumUI) {
        this.f275146d = snsAlbumUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI$1");
        int i16 = SnsAlbumUI.f158017r;
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI");
        SnsAlbumUI snsAlbumUI = this.f275146d;
        i iVar = snsAlbumUI.f158021g;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI");
        if (iVar != null) {
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI");
            i iVar2 = snsAlbumUI.f158021g;
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI");
            iVar2.x();
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI");
            i iVar3 = snsAlbumUI.f158021g;
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI");
            iVar3.y("");
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI$1");
    }
}
