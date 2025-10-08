package com.tencent.mm.plugin.fav.ui;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class hb implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ jb f95503d;

    public hb(jb jbVar) {
        this.f95503d = jbVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        jb jbVar = this.f95503d;
        if (jbVar.f95534d < jbVar.f95536f.f94732i.getHeaderViewsCount()) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteIndexUI", "do delete, long click info is %s", Integer.valueOf(jbVar.f95534d));
        FavoriteIndexUI favoriteIndexUI = jbVar.f95536f;
        vz1.o1.l(favoriteIndexUI.P.getItem(jbVar.f95534d - favoriteIndexUI.f94732i.getHeaderViewsCount()), null, 1);
    }
}
