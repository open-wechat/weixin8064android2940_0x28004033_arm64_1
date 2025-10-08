package com.tencent.mm.plugin.fav.ui.detail;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import vz1.u2;
import vz1.v2;
import vz1.y2;
import wq4.cl0;
import wq4.zk0;

/* loaded from: classes4.dex */
public class p implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavoriteFileDetailUI f95177d;

    public p(FavoriteFileDetailUI favoriteFileDetailUI) {
        this.f95177d = favoriteFileDetailUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/detail/FavoriteFileDetailUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        u2 u2Var = u2.EnterCompleteVideo;
        FavoriteFileDetailUI favoriteFileDetailUI = this.f95177d;
        y2.b(u2Var, favoriteFileDetailUI.F);
        zk0 zk0Var = favoriteFileDetailUI.G;
        cl0 cl0Var = zk0Var.F1;
        String strU = vz1.o1.U(zk0Var);
        Intent intent = new Intent();
        intent.putExtra("KFromTimeLine", false);
        intent.putExtra("KStremVideoUrl", cl0Var.f396531d);
        intent.putExtra("StreamWording", cl0Var.f396533f);
        intent.putExtra("StremWebUrl", cl0Var.f396534g);
        intent.putExtra("KBlockFav", true);
        intent.putExtra("KThumUrl", cl0Var.f396536i);
        intent.putExtra("KThumbPath", strU);
        intent.putExtra("KMediaId", "fakeid_" + favoriteFileDetailUI.F.field_id);
        intent.putExtra("KMediaVideoTime", cl0Var.f396532e);
        intent.putExtra("KMediaTitle", favoriteFileDetailUI.G.f416077d);
        intent.putExtra("KSta_StremVideoAduxInfo", cl0Var.f396537m);
        intent.putExtra("KSta_StremVideoPublishId", cl0Var.f396538n);
        intent.putExtra("KSta_SourceType", 1);
        intent.putExtra("KSta_Scene", v2.Fav.f387454d);
        intent.putExtra("KSta_FromUserName", favoriteFileDetailUI.F.field_fromUser);
        intent.putExtra("KSta_FavID", favoriteFileDetailUI.F.field_id);
        intent.putExtra("KSta_SnsStatExtStr", favoriteFileDetailUI.G.I1);
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_ad_landing_page_new_stream_video, 1) > 0) {
            oq4.l.j(favoriteFileDetailUI, "sns", ".ui.SnsAdStreamVideoPlayUI", intent, null);
            m2.j("MicroMsg.FavoriteFileDetailUI", "use new stream video play UI", null);
        } else {
            oq4.l.j(favoriteFileDetailUI, "sns", ".ui.VideoAdPlayerUI", intent, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/detail/FavoriteFileDetailUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
