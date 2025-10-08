package iy3;

import com.tencent.mm.plugin.sns.model.d6;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes4.dex */
public class v extends q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsAlbumUI f275150d;

    public v(SnsAlbumUI snsAlbumUI) {
        this.f275150d = snsAlbumUI;
    }

    @Override // iy3.q
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onLoadMore", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI$5");
        int i16 = SnsAlbumUI.f158017r;
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI");
        SnsAlbumUI snsAlbumUI = this.f275150d;
        d6 d6Var = snsAlbumUI.f158026o;
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI");
        String strO = SnsAlbumUI.O(snsAlbumUI);
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI");
        int i17 = snsAlbumUI.f158024m;
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI");
        d6Var.f(10, strO, false, true, i17);
        q3 q3VarSd = l4.sd();
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI");
        Runnable runnable = snsAlbumUI.f158028q;
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI");
        q3VarSd.postDelayed(runnable, 3000L);
        SnsMethodCalculate.markEndTimeMs("onLoadMore", "com.tencent.mm.plugin.sns.ui.album.SnsAlbumUI$5");
    }
}
