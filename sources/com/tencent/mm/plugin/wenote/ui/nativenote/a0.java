package com.tencent.mm.plugin.wenote.ui.nativenote;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NoteEditorUI f177974d;

    public a0(NoteEditorUI noteEditorUI) {
        this.f177974d = noteEditorUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        NoteEditorUI noteEditorUI = this.f177974d;
        co.a.makeText(noteEditorUI, noteEditorUI.getString(R.string.j3v), 0).show();
    }
}
