package com.tencent.mm.plugin.wenote.ui.nativenote;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes.dex */
public class s0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NoteEditorUI f178057d;

    public s0(NoteEditorUI noteEditorUI) {
        this.f178057d = noteEditorUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        AppCompatActivity context = this.f178057d.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
    }
}
