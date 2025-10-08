package com.tencent.mm.plugin.wenote.ui.nativenote;

import android.view.ViewTreeObserver;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class f implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NoteEditorUI f177992d;

    public f(NoteEditorUI noteEditorUI) {
        this.f177992d = noteEditorUI;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        StringBuilder sb6 = new StringBuilder("mOnGlobalLayoutComplaintListener scrollRange:");
        NoteEditorUI noteEditorUI = this.f177992d;
        sb6.append(noteEditorUI.f177946o.computeVerticalScrollRange());
        m2.j("MicroMsg.Note.NoteEditorUI", sb6.toString(), null);
        if (noteEditorUI.f177960v != null) {
            if (noteEditorUI.f177946o.computeVerticalScrollRange() + noteEditorUI.f177960v.getMeasuredHeight() <= noteEditorUI.f177946o.getMeasuredHeight()) {
                noteEditorUI.f177960v.setVisibility(0);
                return;
            }
            yl4.b bVar = noteEditorUI.f177947p;
            bVar.f437738h = true;
            bVar.notifyDataSetChanged();
            noteEditorUI.f177960v.setVisibility(8);
            noteEditorUI.f177946o.getViewTreeObserver().removeOnGlobalLayoutListener(noteEditorUI.J1);
        }
    }
}
