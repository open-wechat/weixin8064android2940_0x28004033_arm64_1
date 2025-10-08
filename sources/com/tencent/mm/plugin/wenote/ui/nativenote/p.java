package com.tencent.mm.plugin.wenote.ui.nativenote;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f178041d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f178042e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ NoteEditorUI f178043f;

    public p(NoteEditorUI noteEditorUI, int i16, int i17) {
        this.f178043f = noteEditorUI;
        this.f178041d = i16;
        this.f178042e = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = this.f178042e;
        NoteEditorUI noteEditorUI = this.f178043f;
        int i17 = this.f178041d;
        int i18 = i17 + i16;
        try {
            int itemCount = noteEditorUI.f177947p.getItemCount();
            if (i17 >= itemCount || i18 >= itemCount) {
                m2.j("MicroMsg.Note.NoteEditorUI", "[protected batch insert] correct position = " + i17 + ", insert end = " + i18 + ", item count = " + noteEditorUI.f177947p.getItemCount(), null);
            } else {
                noteEditorUI.f177947p.notifyItemRangeInserted(i17, i16);
                m2.j("MicroMsg.Note.NoteEditorUI", "[protected batch insert] correct insert start = " + i17 + ", insert end = " + i18 + ", item count = " + noteEditorUI.f177947p.getItemCount(), null);
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.Note.NoteEditorUI", e16, "", new Object[0]);
            m2.e("MicroMsg.Note.NoteEditorUI", "onNotifyitemRangeInsert error,positionStart:%d,count:%d", Integer.valueOf(i17), Integer.valueOf(i16));
        }
    }
}
