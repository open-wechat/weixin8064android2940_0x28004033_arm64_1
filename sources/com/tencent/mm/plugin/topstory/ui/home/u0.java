package com.tencent.mm.plugin.topstory.ui.home;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import mh4.e3;
import nt0.kc;
import org.json.JSONException;
import wq4.fa6;

/* loaded from: classes9.dex */
public class u0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f165104d;

    public u0(j jVar) {
        this.f165104d = jVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/topstory/ui/home/TopStoryHomeUIComponentImpl$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j jVar = this.f165104d;
        if (jVar.L) {
            ie0.a.h(this, "com/tencent/mm/plugin/topstory/ui/home/TopStoryHomeUIComponentImpl$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        jVar.L = true;
        o94.u.v(jVar.f165004d, jVar.f165006f);
        ql3.f.INSTANCE.c(15449, 0);
        if (jVar.f165021s.getVisibility() == 0) {
            View view2 = jVar.f165021s;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/topstory/ui/home/TopStoryHomeUIComponentImpl$5", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/topstory/ui/home/TopStoryHomeUIComponentImpl$5", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            fa6 fa6Var = new fa6();
            fa6Var.f398926d = ((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).aa().z();
            fa6Var.f398934o = ((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).aa().A();
            e3.i(fa6Var, 106, 5, 0, kc.c() / 1000, "");
            ((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).aa().G("", "", 0L);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/topstory/ui/home/TopStoryHomeUIComponentImpl$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
