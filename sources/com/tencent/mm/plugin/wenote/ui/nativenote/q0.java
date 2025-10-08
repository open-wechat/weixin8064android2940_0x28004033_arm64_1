package com.tencent.mm.plugin.wenote.ui.nativenote;

import android.app.ProgressDialog;

/* loaded from: classes13.dex */
public class q0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NoteEditorUI f178050d;

    public q0(NoteEditorUI noteEditorUI) {
        this.f178050d = noteEditorUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        NoteEditorUI noteEditorUI = this.f178050d;
        ProgressDialog progressDialog = noteEditorUI.N;
        if (progressDialog != null) {
            progressDialog.dismiss();
            noteEditorUI.N = null;
        }
    }
}
