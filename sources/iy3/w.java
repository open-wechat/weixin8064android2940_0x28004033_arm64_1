package iy3;

import com.tencent.mm.plugin.sns.model.d6;
import com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsAlbumUI f275151d;

    public w(SnsAlbumUI snsAlbumUI) {
        this.f275151d = snsAlbumUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI$6");
        int i16 = SnsAlbumUI.f158017r;
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI");
        SnsAlbumUI snsAlbumUI = this.f275151d;
        boolean z16 = snsAlbumUI.f158025n;
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI");
        if (z16) {
            m2.s("MicroMsg.SnsAlbumUI", "too fast that it finish", null);
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI$6");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI");
        d6 d6Var = snsAlbumUI.f158026o;
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI");
        d6Var.w(10, SnsAlbumUI.O(snsAlbumUI), snsAlbumUI);
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI");
        d6 d6Var2 = snsAlbumUI.f158026o;
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI");
        String strO = SnsAlbumUI.O(snsAlbumUI);
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI");
        int i17 = snsAlbumUI.f158024m;
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI");
        d6Var2.e(10, strO, false, true, i17);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI$6");
    }
}
