package com.tencent.mm.plugin.fav.ui;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.repairer.config.global.RepairerConfigGlobalFavDebug;
import wq4.zk0;

/* loaded from: classes13.dex */
public class p1 implements View.OnCreateContextMenuListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f95643d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FavFilterUI f95644e;

    public p1(FavFilterUI favFilterUI, int i16) {
        this.f95644e = favFilterUI;
        this.f95643d = i16;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        vz1.l2 l2Var = new vz1.l2();
        FavFilterUI favFilterUI = this.f95644e;
        vz1.d2 item = favFilterUI.f94792p.getItem((this.f95643d - favFilterUI.f94793q.getHeaderViewsCount()) - 1);
        boolean zC = l2Var.c(item);
        if (!zC) {
            contextMenu.add(0, 3, 0, R.string.ccj);
        }
        if (zC && vz1.o1.g0(item)) {
            contextMenu.add(0, 3, 0, R.string.ccj);
        }
        if (item.field_type == 8) {
            zk0 zk0VarG = vz1.o1.G(item);
            if (vz1.o1.d0(zk0VarG) && !com.tencent.mm.sdk.platformtools.y1.c(vz1.o1.x(zk0VarG))) {
                contextMenu.add(0, 4, 0, R.string.cbt);
            }
        }
        contextMenu.add(0, 2, 0, R.string.f47136ca4);
        if (item.f387299u1) {
            contextMenu.add(0, 5, 0, R.string.caz);
        }
        contextMenu.add(0, 0, 0, R.string.c_f);
        if (favFilterUI.f94785f == 22) {
            contextMenu.add(0, 6, 0, R.string.cch);
        }
        contextMenu.add(0, 1, 0, R.string.cbi);
        if (v55.c1.f378898a.g(new RepairerConfigGlobalFavDebug()) == 1) {
            contextMenu.add(0, 7, 0, R.string.c9v);
        }
    }
}
