package com.tencent.mm.plugin.wenote.ui.nativenote;

import com.tencent.mm.plugin.wenote.ui.nativenote.adapter.NoteLinearLayoutManager;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NoteEditorUI f178058d;

    public t(NoteEditorUI noteEditorUI) {
        this.f178058d = noteEditorUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        NoteEditorUI noteEditorUI = this.f178058d;
        NoteLinearLayoutManager noteLinearLayoutManager = noteEditorUI.L;
        if (noteLinearLayoutManager != null) {
            int i16 = noteEditorUI.X;
            int i17 = noteEditorUI.Y;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i17));
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(noteLinearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/wenote/ui/nativenote/NoteEditorUI$25", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            noteLinearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
            ie0.a.f(noteLinearLayoutManager, "com/tencent/mm/plugin/wenote/ui/nativenote/NoteEditorUI$25", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            noteEditorUI.V = noteEditorUI.X;
            noteEditorUI.W = noteEditorUI.Y;
        }
    }
}
