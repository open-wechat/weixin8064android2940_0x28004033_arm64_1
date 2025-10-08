package com.tencent.mm.plugin.textstatus.ui;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes.dex */
public final class q9 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusEditActivity f164269d;

    public q9(TextStatusEditActivity textStatusEditActivity) {
        this.f164269d = textStatusEditActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        AppCompatActivity context = this.f164269d.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
    }
}
