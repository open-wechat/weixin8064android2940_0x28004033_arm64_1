package com.tencent.mm.plugin.card.ui;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes3.dex */
public class d4 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardShopUI f89606d;

    public d4(CardShopUI cardShopUI) {
        this.f89606d = cardShopUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        AppCompatActivity context = this.f89606d.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
    }
}
