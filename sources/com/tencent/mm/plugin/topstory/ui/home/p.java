package com.tencent.mm.plugin.topstory.ui.home;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f165084d;

    public p(j jVar) {
        this.f165084d = jVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        j jVar = this.f165084d;
        jVar.f165013o.f();
        View view = jVar.f165012n;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/home/TopStoryHomeUIComponentImpl$15", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/topstory/ui/home/TopStoryHomeUIComponentImpl$15", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        jVar.f165009i.setVisibility(0);
    }
}
