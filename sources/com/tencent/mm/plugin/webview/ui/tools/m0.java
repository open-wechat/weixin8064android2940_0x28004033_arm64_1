package com.tencent.mm.plugin.webview.ui.tools;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes.dex */
public class m0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ OpenFileChooserUI f175618d;

    public m0(OpenFileChooserUI openFileChooserUI) {
        this.f175618d = openFileChooserUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        AppCompatActivity context = this.f175618d.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
    }
}
