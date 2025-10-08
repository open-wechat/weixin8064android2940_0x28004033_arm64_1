package com.tencent.mm.ui.contact;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes3.dex */
public class gc implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ VoipAddressUI f193805d;

    public gc(VoipAddressUI voipAddressUI) {
        this.f193805d = voipAddressUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        AppCompatActivity context = this.f193805d.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
    }
}
