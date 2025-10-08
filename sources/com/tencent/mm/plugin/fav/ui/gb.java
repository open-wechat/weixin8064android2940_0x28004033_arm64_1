package com.tencent.mm.plugin.fav.ui;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.repairer.config.global.RepairerConfigGlobalFavDebug;

/* loaded from: classes13.dex */
public class gb implements tw4.n4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f95469a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f95470b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FavoriteIndexUI f95471c;

    public gb(FavoriteIndexUI favoriteIndexUI, int i16, long j16) {
        this.f95471c = favoriteIndexUI;
        this.f95469a = i16;
        this.f95470b = j16;
    }

    @Override // tw4.n4
    public void a(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        vz1.l2 l2Var = new vz1.l2();
        FavoriteIndexUI favoriteIndexUI = this.f95471c;
        com.tencent.mm.plugin.fav.ui.adapter.c cVar = favoriteIndexUI.P;
        int headerViewsCount = favoriteIndexUI.f94732i.getHeaderViewsCount();
        int i16 = this.f95469a;
        vz1.d2 item = cVar.getItem(i16 - headerViewsCount);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteIndexUI", "[OnCreateContextMMMenu] pos = " + i16 + ", id = " + this.f95470b + ", fav id = " + item.field_id, null);
        boolean zC = l2Var.c(item);
        if (!zC) {
            g4Var.c(0, 3, 0, favoriteIndexUI.getContext().getResources().getString(R.string.ccj), R.raw.icons_filled_share);
        }
        if (zC && vz1.o1.g0(item)) {
            g4Var.c(0, 3, 0, favoriteIndexUI.getContext().getResources().getString(R.string.ccj), R.raw.icons_filled_share);
        }
        g4Var.c(0, 2, 0, favoriteIndexUI.getContext().getResources().getString(R.string.f47136ca4), R.raw.tag_filled);
        g4Var.c(0, 0, 0, favoriteIndexUI.getContext().getResources().getString(R.string.c_f), R.raw.icons_filled_delete);
        g4Var.c(0, 1, 0, favoriteIndexUI.getContext().getResources().getString(R.string.cbi), R.raw.icons_filled_multiple_choice);
        if (v55.c1.f378898a.g(new RepairerConfigGlobalFavDebug()) == 1) {
            g4Var.add(0, 5, 0, R.string.c9v);
        }
        if (item.f387299u1) {
            int i17 = item.f387300v1.field_type;
            if (i17 == 18) {
                g4Var.c(0, 6, 0, is4.a.r(favoriteIndexUI, R.string.caz), R.raw.note_filled);
            } else if (i17 == 14) {
                g4Var.c(0, 6, 0, is4.a.r(favoriteIndexUI, R.string.caz), R.raw.icons_filled_chats);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FavoriteIndexUI", "itemInfo exist detail but no note or record, error!", null);
            }
        }
    }
}
