package com.tencent.mm.plugin.wenote.ui.nativenote;

import com.tencent.mm.pluginsdk.ui.chat.t9;

/* loaded from: classes13.dex */
public class e1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NoteEditorUI f177991d;

    public e1(NoteEditorUI noteEditorUI) {
        this.f177991d = noteEditorUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        NoteEditorUI noteEditorUI = this.f177991d;
        t9 t9Var = noteEditorUI.H1;
        if (t9Var != null) {
            t9Var.f();
            noteEditorUI.H1.setVisibility(8);
        }
    }
}
