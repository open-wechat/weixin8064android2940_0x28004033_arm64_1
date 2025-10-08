package com.tencent.mm.plugin.fav.ui;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.component.api.jumper.UICustomParam;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes13.dex */
public class n3 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavImgGalleryUI f95613d;

    public n3(FavImgGalleryUI favImgGalleryUI) {
        this.f95613d = favImgGalleryUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        FavImgGalleryUI favImgGalleryUI = this.f95613d;
        com.tencent.mm.plugin.fav.ui.gallery.c item = favImgGalleryUI.f94815g.getItem(favImgGalleryUI.f94813e);
        if (item == null) {
            return;
        }
        String strJ = item.j();
        if (!com.tencent.mm.vfs.w6.k(strJ)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavImgGalleryUI", "file not exists", null);
            return;
        }
        int itemId = menuItem.getItemId();
        if (itemId == 0) {
            vz1.f2.d(favImgGalleryUI.f94826u, 1, 0, -1);
            if (!com.tencent.mm.sdk.platformtools.y1.c(strJ)) {
                vz1.o1.A0(strJ, favImgGalleryUI, item.t());
                return;
            }
            Intent intent = new Intent();
            intent.putExtra("Select_Conv_Type", 3);
            intent.putExtra("select_is_ret", true);
            oq4.l.v(favImgGalleryUI, ".ui.transmit.SelectConversationUI", intent, 1);
            return;
        }
        if (itemId == 1) {
            vz1.o1.B0(strJ, favImgGalleryUI);
            vz1.f2.d(favImgGalleryUI.f94826u, 0, 0, -1);
            return;
        }
        if (itemId == 2) {
            String string = favImgGalleryUI.getString(R.string.ccq);
            String strT = item.t();
            if (com.tencent.mm.sdk.platformtools.x8.K0(strJ)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavImgGalleryUI", "save image fail, path is null", null);
                return;
            }
            ((m70.g) ((n70.b0) bv4.n0.c(n70.b0.class))).aa(favImgGalleryUI, strJ, new q3(favImgGalleryUI, strT, string));
            return;
        }
        if (itemId == 4) {
            if (com.tencent.mm.sdk.platformtools.i9.ContextTranslate.k(favImgGalleryUI.getContext(), null)) {
                favImgGalleryUI.f94823r.a();
                return;
            }
            return;
        }
        if (itemId != 5) {
            return;
        }
        String strO2 = favImgGalleryUI.o2();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavImgGalleryUI", "edit image path:%s msgId:%s", strO2, 0L);
        RecordConfigProvider recordConfigProviderB = RecordConfigProvider.b(strO2, "");
        recordConfigProviderB.F = 0;
        UICustomParam uICustomParam = new UICustomParam((go.a) null);
        Map map = uICustomParam.f61692h;
        Boolean bool = Boolean.TRUE;
        HashMap map2 = (HashMap) map;
        map2.put("plugin_filter", bool);
        map2.put("plugin_poi", bool);
        map2.put("plugin_tip", bool);
        map2.put("plugin_menu", bool);
        recordConfigProviderB.f146463o = uICustomParam;
        gi3.i.f247264a.f(favImgGalleryUI.getContext(), 4369, R.anim.f34723e0, -1, recordConfigProviderB, 1, 2);
    }
}
