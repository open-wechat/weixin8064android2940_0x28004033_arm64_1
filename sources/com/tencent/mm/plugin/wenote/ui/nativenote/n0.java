package com.tencent.mm.plugin.wenote.ui.nativenote;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class n0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f178033d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ NoteEditorUI f178034e;

    public n0(NoteEditorUI noteEditorUI, int i16) {
        this.f178034e = noteEditorUI;
        this.f178033d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        NoteEditorUI noteEditorUI = this.f178034e;
        int i16 = this.f178033d;
        if (i16 == 0) {
            noteEditorUI.f177950q.setVisibility(8);
            return;
        }
        if (i16 == 1) {
            noteEditorUI.f177950q.setVisibility(0);
            View view = noteEditorUI.T;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/wenote/ui/nativenote/NoteEditorUI$41", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/wenote/ui/nativenote/NoteEditorUI$41", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (i16 == 2) {
            noteEditorUI.f177950q.setVisibility(0);
            View view2 = noteEditorUI.T;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/wenote/ui/nativenote/NoteEditorUI$41", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/wenote/ui/nativenote/NoteEditorUI$41", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (i16 != 3) {
            return;
        }
        noteEditorUI.f177950q.setVisibility(0);
        View view3 = noteEditorUI.T;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/wenote/ui/nativenote/NoteEditorUI$41", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/wenote/ui/nativenote/NoteEditorUI$41", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
