package com.tencent.mm.plugin.card.ui;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes.dex */
public class r implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardDetailUI f89763d;

    public r(CardDetailUI cardDetailUI) {
        this.f89763d = cardDetailUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        AppCompatActivity context = this.f89763d.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
    }
}
