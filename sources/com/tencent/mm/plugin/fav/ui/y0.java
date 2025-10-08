package com.tencent.mm.plugin.fav.ui;

import android.content.DialogInterface;
import com.tencent.mm.R;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes13.dex */
public class y0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ z0 f95932d;

    public y0(z0 z0Var) {
        this.f95932d = z0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        z0 z0Var = this.f95932d;
        long jL = z0Var.f95958a.f94768f.l();
        FavCleanUI favCleanUI = z0Var.f95958a;
        List listJ = favCleanUI.f94768f.j(true);
        favCleanUI.f94775p.f442e += jL;
        com.tencent.mm.sdk.platformtools.r4 r4Var = vz1.o1.f387406a;
        vz1.o1.z0(((Long) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERFINO_FAV_USED_CAPACITY_LONG, 0L)).longValue() - jL);
        if (listJ.isEmpty()) {
            return;
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        LinkedList linkedList = (LinkedList) listJ;
        g0Var.c(14110, Integer.valueOf(favCleanUI.f94778s), Integer.valueOf(linkedList.size()), Integer.valueOf((int) ((jL * 1.0d) / 1024.0d)));
        rg0.j1.e().j(new x0(this, listJ, tw4.e1.P(favCleanUI.getContext(), "", favCleanUI.getString(R.string.c_l), true, false, null)));
        g0Var.c(11125, Integer.valueOf(linkedList.size()), 3);
    }
}
