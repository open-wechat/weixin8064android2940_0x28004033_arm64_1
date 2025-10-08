package com.tencent.mm.plugin.wenote.ui.nativenote;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f178024d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ NoteEditorUI f178025e;

    public m(NoteEditorUI noteEditorUI, int i16) {
        this.f178025e = noteEditorUI;
        this.f178024d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        NoteEditorUI noteEditorUI = this.f178025e;
        int i16 = this.f178024d;
        try {
            if (i16 < noteEditorUI.f177947p.getItemCount()) {
                noteEditorUI.f177947p.notifyItemRemoved(i16);
                m2.j("MicroMsg.Note.NoteEditorUI", "[protected remove] correct position = " + i16 + ", item count = " + noteEditorUI.f177947p.getItemCount(), null);
            } else {
                m2.e("MicroMsg.Note.NoteEditorUI", "[protected remove] error position = " + i16 + ", item count = " + noteEditorUI.f177947p.getItemCount(), null);
            }
        } catch (Exception unused) {
            m2.e("MicroMsg.Note.NoteEditorUI", "onNotifyItemRemoved error,positionStart:%d", Integer.valueOf(i16));
        }
    }
}
