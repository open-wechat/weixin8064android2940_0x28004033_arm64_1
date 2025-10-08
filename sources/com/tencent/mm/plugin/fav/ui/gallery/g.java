package com.tencent.mm.plugin.fav.ui.gallery;

import android.view.View;
import com.tencent.mm.plugin.fav.ui.widget.FavVideoView;
import com.tencent.mm.ui.tools.m4;
import com.tencent.mm.vfs.w6;
import java.util.List;

/* loaded from: classes13.dex */
public class g implements m4 {

    /* renamed from: a */
    public final /* synthetic */ FavMediaGalleryUI f95369a;

    public g(FavMediaGalleryUI favMediaGalleryUI) {
        this.f95369a = favMediaGalleryUI;
    }

    @Override // com.tencent.mm.ui.tools.m4
    public void a() {
        FavMediaGalleryUI favMediaGalleryUI = this.f95369a;
        c item = favMediaGalleryUI.f95312h.getItem(favMediaGalleryUI.f95309e);
        if (item != null && item.l() == 0 && item.k() != 2 && w6.k(item.j())) {
            List<View> list = (List) favMediaGalleryUI.f95317p.get(item.j());
            if (list != null && list.size() > 0) {
                for (View view : list) {
                    if (view instanceof FavVideoView) {
                        ((FavVideoView) view).a();
                    }
                }
                return;
            }
        }
        if (!favMediaGalleryUI.L6() || favMediaGalleryUI.f95323v.f95921d == 1) {
            return;
        }
        favMediaGalleryUI.K6();
    }
}
