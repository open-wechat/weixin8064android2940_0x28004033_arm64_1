package com.tencent.mm.plugin.wenote.ui.nativenote;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class p0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f178044d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ NoteEditorUI f178045e;

    public p0(NoteEditorUI noteEditorUI, int i16) {
        this.f178045e = noteEditorUI;
        this.f178044d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        RecyclerView recyclerView = this.f178045e.f177946o;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(this.f178044d));
        Collections.reverse(arrayList);
        ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/wenote/ui/nativenote/NoteEditorUI$44", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
        recyclerView.Z0(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(recyclerView, "com/tencent/mm/plugin/wenote/ui/nativenote/NoteEditorUI$44", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
    }
}
