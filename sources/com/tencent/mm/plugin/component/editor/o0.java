package com.tencent.mm.plugin.component.editor;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class o0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f91196d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EditorUI f91197e;

    public o0(EditorUI editorUI, int i16) {
        this.f91197e = editorUI;
        this.f91196d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        RecyclerView recyclerView = this.f91197e.f91076e;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(this.f91196d));
        Collections.reverse(arrayList);
        ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/component/editor/EditorUI$11", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
        recyclerView.Z0(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(recyclerView, "com/tencent/mm/plugin/component/editor/EditorUI$11", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
    }
}
