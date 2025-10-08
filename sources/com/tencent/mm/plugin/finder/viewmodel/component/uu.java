package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes3.dex */
public final class uu implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ av f128043d;

    public uu(av avVar) {
        this.f128043d = avVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        AppCompatActivity activity = this.f128043d.getActivity();
        ((g70.f) jVar).getClass();
        pp4.u.g(activity);
    }
}
