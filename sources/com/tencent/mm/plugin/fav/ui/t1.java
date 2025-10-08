package com.tencent.mm.plugin.fav.ui;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes13.dex */
public class t1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u1 f95768d;

    public t1(u1 u1Var) {
        this.f95768d = u1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        u1 u1Var = this.f95768d;
        AppCompatActivity context = u1Var.f95797f.getContext();
        FavFilterUI favFilterUI = u1Var.f95797f;
        ob.g(context, 4106, favFilterUI.f94792p, favFilterUI.D);
        u1Var.f95797f.Q6(3, u1Var.f95795d, false);
    }
}
