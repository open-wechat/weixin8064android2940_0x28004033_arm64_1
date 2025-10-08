package com.tencent.mm.plugin.topstory.ui.home;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class q implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ r f165088d;

    public q(r rVar) {
        this.f165088d = rVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/topstory/ui/home/TopStoryHomeUIComponentImpl$16$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f165088d.f165094f.l();
        ie0.a.h(this, "com/tencent/mm/plugin/topstory/ui/home/TopStoryHomeUIComponentImpl$16$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
