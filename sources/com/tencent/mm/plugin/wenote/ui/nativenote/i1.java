package com.tencent.mm.plugin.wenote.ui.nativenote;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class i1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NoteEditorUI f178016d;

    public i1(NoteEditorUI noteEditorUI) {
        this.f178016d = noteEditorUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f178016d.q7(false);
    }
}
