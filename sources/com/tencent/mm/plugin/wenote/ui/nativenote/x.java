package com.tencent.mm.plugin.wenote.ui.nativenote;

import android.app.Dialog;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Dialog f178092d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ NoteEditorUI f178093e;

    public x(NoteEditorUI noteEditorUI, Dialog dialog) {
        this.f178093e = noteEditorUI;
        this.f178092d = dialog;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f178092d.dismiss();
        NoteEditorUI noteEditorUI = this.f178093e;
        com.tencent.mm.ui.widget.snackbar.j.b(noteEditorUI.getString(R.string.f_p), null, noteEditorUI, null, null);
    }
}
