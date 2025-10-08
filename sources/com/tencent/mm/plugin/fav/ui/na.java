package com.tencent.mm.plugin.fav.ui;

import android.content.DialogInterface;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes13.dex */
public class na implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ oa f95620d;

    public na(oa oaVar) {
        this.f95620d = oaVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        oa oaVar = this.f95620d;
        List listJ = oaVar.f95638a.P.j(true);
        ob.a(oaVar.f95638a.getContext(), listJ, null, 28);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11125, Integer.valueOf(((LinkedList) listJ).size()), 3);
        FavoriteIndexUI favoriteIndexUI = oaVar.f95638a;
        if (favoriteIndexUI.P.f94919q) {
            favoriteIndexUI.h7();
        }
    }
}
