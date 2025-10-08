package com.tencent.mm.plugin.fav.ui;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes13.dex */
public class ma implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ oa f95605d;

    public ma(oa oaVar) {
        this.f95605d = oaVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        oa oaVar = this.f95605d;
        FavoriteIndexUI favoriteIndexUI = oaVar.f95638a;
        AppCompatActivity context = favoriteIndexUI.getContext();
        FavoriteIndexUI favoriteIndexUI2 = oaVar.f95638a;
        FavoriteIndexUI.e7(favoriteIndexUI, context, 4105, favoriteIndexUI2.P, favoriteIndexUI2.W);
    }
}
