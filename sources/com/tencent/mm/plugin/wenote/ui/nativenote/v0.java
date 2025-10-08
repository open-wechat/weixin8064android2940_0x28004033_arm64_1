package com.tencent.mm.plugin.wenote.ui.nativenote;

import android.content.DialogInterface;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes13.dex */
public class v0 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NoteEditorUI f178064d;

    public v0(NoteEditorUI noteEditorUI) {
        this.f178064d = noteEditorUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        NoteEditorUI noteEditorUI = this.f178064d;
        r3 r3Var = noteEditorUI.O1;
        if (r3Var != null) {
            r3Var.dismiss();
            noteEditorUI.O1 = null;
        }
    }
}
