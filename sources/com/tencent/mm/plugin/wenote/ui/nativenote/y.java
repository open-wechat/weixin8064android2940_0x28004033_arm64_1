package com.tencent.mm.plugin.wenote.ui.nativenote;

import android.app.ProgressDialog;
import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class y implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NoteEditorUI f178095d;

    public y(NoteEditorUI noteEditorUI) {
        this.f178095d = noteEditorUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        NoteEditorUI noteEditorUI = this.f178095d;
        ProgressDialog progressDialog = noteEditorUI.N;
        if (progressDialog != null) {
            progressDialog.dismiss();
            noteEditorUI.N = null;
        }
    }
}
