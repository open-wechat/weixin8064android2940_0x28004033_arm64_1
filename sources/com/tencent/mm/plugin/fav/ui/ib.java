package com.tencent.mm.plugin.fav.ui;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes13.dex */
public class ib implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ jb f95521d;

    public ib(jb jbVar) {
        this.f95521d = jbVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        jb jbVar = this.f95521d;
        FavoriteIndexUI favoriteIndexUI = jbVar.f95536f;
        AppCompatActivity context = favoriteIndexUI.getContext();
        FavoriteIndexUI favoriteIndexUI2 = jbVar.f95536f;
        FavoriteIndexUI.e7(favoriteIndexUI, context, 4106, favoriteIndexUI2.P, favoriteIndexUI2.W);
    }
}
