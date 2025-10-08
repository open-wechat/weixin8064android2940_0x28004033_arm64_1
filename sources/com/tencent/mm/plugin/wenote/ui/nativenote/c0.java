package com.tencent.mm.plugin.wenote.ui.nativenote;

import android.app.ProgressDialog;
import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class c0 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NoteEditorUI f177984d;

    public c0(NoteEditorUI noteEditorUI) {
        this.f177984d = noteEditorUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        NoteEditorUI noteEditorUI = this.f177984d;
        ProgressDialog progressDialog = noteEditorUI.N;
        if (progressDialog != null) {
            progressDialog.dismiss();
            noteEditorUI.N = null;
        }
    }
}
