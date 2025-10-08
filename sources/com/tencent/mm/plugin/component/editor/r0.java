package com.tencent.mm.plugin.component.editor;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes3.dex */
public class r0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorUI f91207d;

    public r0(EditorUI editorUI) {
        this.f91207d = editorUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        AppCompatActivity context = this.f91207d.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
    }
}
