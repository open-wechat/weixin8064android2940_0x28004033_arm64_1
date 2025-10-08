package com.tencent.mm.plugin.wenote.ui.nativenote;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class m0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f178026d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ NoteEditorUI f178027e;

    public m0(NoteEditorUI noteEditorUI, boolean z16) {
        this.f178027e = noteEditorUI;
        this.f178026d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        NoteEditorUI noteEditorUI = this.f178027e;
        m2.j("MicroMsg.Note.NoteEditorUI", "onUpdateVKBVisibility 2 isVKBShow:%s", Boolean.valueOf(noteEditorUI.P));
        boolean z16 = this.f178026d;
        if (z16 && !noteEditorUI.P) {
            noteEditorUI.showVKB();
        } else {
            if (z16 || !noteEditorUI.P) {
                return;
            }
            noteEditorUI.hideVKB();
        }
    }
}
