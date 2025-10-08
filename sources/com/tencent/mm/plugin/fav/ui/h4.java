package com.tencent.mm.plugin.fav.ui;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes13.dex */
public class h4 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l4 f95491d;

    public h4(l4 l4Var) {
        this.f95491d = l4Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        l4 l4Var = this.f95491d;
        AppCompatActivity context = l4Var.f95566a.getContext();
        FavSearchUI favSearchUI = l4Var.f95566a;
        ob.g(context, 4105, favSearchUI.f94855o, favSearchUI.L);
    }
}
