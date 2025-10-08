package com.tencent.mm.plugin.wenote.ui.nativenote;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes13.dex */
public class u implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ NoteEditorUI f178061d;

    public u(NoteEditorUI noteEditorUI) {
        this.f178061d = noteEditorUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        NoteEditorUI noteEditorUI = this.f178061d;
        try {
            int iX = ((LinearLayoutManager) noteEditorUI.f177946o.getLayoutManager()).x();
            pl4.c cVarL = noteEditorUI.C1.l(iX);
            if (cVarL == null || cVarL.c() != 4 || ((pl4.l) cVarL).f328385q) {
                return;
            }
            noteEditorUI.f3(iX, 0L);
        } catch (NullPointerException unused) {
        }
    }
}
