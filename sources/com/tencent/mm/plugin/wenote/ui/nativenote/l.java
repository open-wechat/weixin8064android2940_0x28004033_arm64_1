package com.tencent.mm.plugin.wenote.ui.nativenote;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f178021d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ NoteEditorUI f178022e;

    public l(NoteEditorUI noteEditorUI, int i16) {
        this.f178022e = noteEditorUI;
        this.f178021d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = this.f178021d;
        Integer numValueOf = Integer.valueOf(i16);
        NoteEditorUI noteEditorUI = this.f178022e;
        m2.j("MicroMsg.Note.NoteEditorUI", "huahuastart: onNotifyItemChanged,position is %d %s", numValueOf, Long.valueOf(noteEditorUI.B));
        if (i16 < noteEditorUI.f177947p.getItemCount()) {
            noteEditorUI.f177947p.notifyItemChanged(i16);
            m2.j("MicroMsg.Note.NoteEditorUI", "[protected change] correct position = " + i16 + ", item count = " + noteEditorUI.f177947p.getItemCount(), null);
        } else {
            m2.e("MicroMsg.Note.NoteEditorUI", "[protected change] error position = " + i16 + ", item count = " + noteEditorUI.f177947p.getItemCount(), null);
        }
        m2.j("MicroMsg.Note.NoteEditorUI", "huahuaend: onNotifyItemChanged,position is %d", Integer.valueOf(i16));
    }
}
