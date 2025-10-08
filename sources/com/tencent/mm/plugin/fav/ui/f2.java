package com.tencent.mm.plugin.fav.ui;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes13.dex */
public class f2 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j2 f95246d;

    public f2(j2 j2Var) {
        this.f95246d = j2Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        j2 j2Var = this.f95246d;
        AppCompatActivity context = j2Var.f95525a.getContext();
        FavFilterUI favFilterUI = j2Var.f95525a;
        ob.g(context, 4105, favFilterUI.f94792p, favFilterUI.D);
        j2Var.f95525a.Q6(3, 0, false);
    }
}
