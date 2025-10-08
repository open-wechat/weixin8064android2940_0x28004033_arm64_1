package com.tencent.mm.plugin.wenote.ui.nativenote;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f178036d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ NoteEditorUI f178037e;

    public o(NoteEditorUI noteEditorUI, int i16) {
        this.f178037e = noteEditorUI;
        this.f178036d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        NoteEditorUI noteEditorUI = this.f178037e;
        int i16 = this.f178036d;
        try {
            if (i16 < noteEditorUI.f177947p.getItemCount()) {
                noteEditorUI.f177947p.notifyItemInserted(i16);
                m2.j("MicroMsg.Note.NoteEditorUI", "[protected insert] correct position = " + i16 + ", item count = " + noteEditorUI.f177947p.getItemCount(), null);
            } else {
                m2.j("MicroMsg.Note.NoteEditorUI", "[protected insert] error position = " + i16 + ", item count = " + noteEditorUI.f177947p.getItemCount(), null);
            }
        } catch (Exception e16) {
            try {
                m2.n("MicroMsg.Note.NoteEditorUI", e16, "", new Object[0]);
                m2.e("MicroMsg.Note.NoteEditorUI", "onNotifyItemInserted error,positionStart:%d", Integer.valueOf(i16));
            } catch (Exception unused) {
                m2.e("MicroMsg.Note.NoteEditorUI", "onNotifyItemRemoved error,positionStart:%d", Integer.valueOf(i16));
            }
        }
    }
}
