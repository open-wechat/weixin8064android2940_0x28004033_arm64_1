package com.tencent.mm.plugin.wenote.ui.nativenote;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public class r0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NoteEditorUI f178053d;

    public r0(NoteEditorUI noteEditorUI) {
        this.f178053d = noteEditorUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        NoteEditorUI noteEditorUI = this.f178053d;
        tw4.e1.r(noteEditorUI.getContext(), noteEditorUI.getString(R.string.l_y), null);
    }
}
