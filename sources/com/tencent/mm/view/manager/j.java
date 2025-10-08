package com.tencent.mm.view.manager;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f200313d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f200314e;

    public j(d dVar, int i16) {
        this.f200314e = dVar;
        this.f200313d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        RecyclerView recyclerView = this.f200314e.f200288n;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(this.f200313d));
        Collections.reverse(arrayList);
        ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/view/manager/SmileyPanelManager$4", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
        recyclerView.b1(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(recyclerView, "com/tencent/mm/view/manager/SmileyPanelManager$4", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
    }
}
