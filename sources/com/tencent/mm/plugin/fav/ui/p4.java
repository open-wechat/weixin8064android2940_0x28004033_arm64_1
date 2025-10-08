package com.tencent.mm.plugin.fav.ui;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;
import wq4.zk0;

/* loaded from: classes13.dex */
public class p4 implements View.OnCreateContextMenuListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f95649d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FavSearchUI f95650e;

    public p4(FavSearchUI favSearchUI, int i16) {
        this.f95650e = favSearchUI;
        this.f95649d = i16;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        vz1.l2 l2Var = new vz1.l2();
        FavSearchUI favSearchUI = this.f95650e;
        vz1.d2 item = favSearchUI.f94855o.getItem((this.f95649d - favSearchUI.f94858r.getHeaderViewsCount()) - 1);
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
        contextMenu.add(0, 1, 0, R.string.cbi);
    }
}
