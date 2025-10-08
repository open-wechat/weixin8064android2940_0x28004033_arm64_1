package com.tencent.mm.plugin.fav.ui;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes13.dex */
public class s4 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t4 f95748d;

    public s4(t4 t4Var) {
        this.f95748d = t4Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        t4 t4Var = this.f95748d;
        AppCompatActivity context = t4Var.f95778f.getContext();
        FavSearchUI favSearchUI = t4Var.f95778f;
        ob.g(context, 4106, favSearchUI.f94855o, favSearchUI.L);
        t4Var.f95778f.S6(3, t4Var.f95776d);
    }
}
