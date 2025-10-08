package com.tencent.mm.plugin.wenote.ui.nativenote;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f178047d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f178048e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ NoteEditorUI f178049f;

    public q(NoteEditorUI noteEditorUI, int i16, int i17) {
        this.f178049f = noteEditorUI;
        this.f178047d = i16;
        this.f178048e = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = this.f178048e;
        NoteEditorUI noteEditorUI = this.f178049f;
        int i17 = this.f178047d;
        int i18 = i17 + i16;
        try {
            int itemCount = noteEditorUI.f177947p.getItemCount();
            if (i17 >= itemCount || i18 >= itemCount) {
                m2.j("MicroMsg.Note.NoteEditorUI", "[protected batch change] correct position = " + i17 + ", change end = " + i18 + ", item count = " + noteEditorUI.f177947p.getItemCount(), null);
            } else {
                noteEditorUI.f177947p.notifyItemRangeChanged(i17, i16);
                m2.j("MicroMsg.Note.NoteEditorUI", "[protected batch change] correct insert start = " + i17 + ", change end = " + i18 + ", item count = " + noteEditorUI.f177947p.getItemCount(), null);
            }
        } catch (Exception unused) {
            m2.e("MicroMsg.Note.NoteEditorUI", "onNotifyItemRangeChanged error,positionStart:%d,count:%d", Integer.valueOf(i17), Integer.valueOf(i16));
        }
    }
}
