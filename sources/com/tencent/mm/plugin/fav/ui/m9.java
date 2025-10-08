package com.tencent.mm.plugin.fav.ui;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public final class m9 implements tw4.n4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r9 f95603a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f95604b;

    public m9(r9 r9Var, int i16) {
        this.f95603a = r9Var;
        this.f95604b = i16;
    }

    @Override // tw4.n4
    public final void a(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        vz1.l2 l2Var = new vz1.l2();
        r9 r9Var = this.f95603a;
        com.tencent.mm.plugin.fav.ui.adapter.c cVar = r9Var.f95722m;
        if (cVar == null) {
            kotlin.jvm.internal.o.o("mResultAdapter");
            throw null;
        }
        vz1.d2 item = cVar.getItem(this.f95604b - r9Var.E3().getHeaderViewsCount());
        boolean zC = l2Var.c(item);
        if (!zC) {
            g4Var.c(0, 3, 0, r9Var.getContext().getResources().getString(R.string.ccj), R.raw.icons_filled_share);
        }
        if (zC && vz1.o1.g0(item)) {
            g4Var.c(0, 3, 0, r9Var.getContext().getResources().getString(R.string.ccj), R.raw.icons_filled_share);
        }
        g4Var.c(0, 2, 0, r9Var.getContext().getResources().getString(R.string.f47136ca4), R.raw.tag_filled);
        g4Var.c(0, 0, 0, r9Var.getContext().getResources().getString(R.string.c_f), R.raw.icons_filled_delete);
        if (item.f387299u1) {
            int i16 = item.f387300v1.field_type;
            if (i16 == 14) {
                g4Var.c(0, 5, 0, r9Var.getContext().getResources().getString(R.string.caz), R.raw.icons_filled_chats);
            } else if (i16 != 18) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FavSearchManager", "itemInfo exist detail but no note or record, error!", null);
            } else {
                g4Var.c(0, 5, 0, r9Var.getContext().getResources().getString(R.string.caz), R.raw.note_filled);
            }
        }
        g4Var.c(0, 1, 0, r9Var.getContext().getResources().getString(R.string.cbi), R.raw.icons_filled_multiple_choice);
    }
}
