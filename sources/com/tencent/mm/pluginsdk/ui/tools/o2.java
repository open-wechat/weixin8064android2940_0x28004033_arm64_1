package com.tencent.mm.pluginsdk.ui.tools;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes3.dex */
public final class o2 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FileSelectorUI f181351d;

    public o2(FileSelectorUI fileSelectorUI) {
        this.f181351d = fileSelectorUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        AppCompatActivity context = this.f181351d.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
    }
}
