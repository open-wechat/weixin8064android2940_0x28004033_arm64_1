package com.tencent.mm.plugin.wenote.ui.nativenote;

import java.util.TimerTask;

/* loaded from: classes6.dex */
public class d1 extends TimerTask {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NoteEditorUI f177989d;

    public d1(NoteEditorUI noteEditorUI) {
        this.f177989d = noteEditorUI;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        int i16 = NoteEditorUI.X1;
        NoteEditorUI noteEditorUI = this.f177989d;
        noteEditorUI.getClass();
        noteEditorUI.runOnUiThread(new c1(noteEditorUI));
    }
}
