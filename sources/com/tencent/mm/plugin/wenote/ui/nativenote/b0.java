package com.tencent.mm.plugin.wenote.ui.nativenote;

import android.app.Dialog;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Dialog f177981d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ NoteEditorUI f177982e;

    public b0(NoteEditorUI noteEditorUI, Dialog dialog) {
        this.f177982e = noteEditorUI;
        this.f177981d = dialog;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f177981d.dismiss();
        NoteEditorUI noteEditorUI = this.f177982e;
        com.tencent.mm.ui.widget.snackbar.j.b(noteEditorUI.getString(R.string.f_p), null, noteEditorUI, null, null);
    }
}
