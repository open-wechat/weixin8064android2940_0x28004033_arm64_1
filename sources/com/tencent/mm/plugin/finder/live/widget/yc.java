package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import wq4.ux3;

/* loaded from: classes9.dex */
public final class yc implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ id f113688d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ux3 f113689e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ fd f113690f;

    public yc(id idVar, ux3 ux3Var, fd fdVar) {
        this.f113688d = idVar;
        this.f113689e = ux3Var;
        this.f113690f = fdVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveElementWidget$ElementAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        id idVar = this.f113688d;
        ux3 elementInfo = this.f113689e;
        id.b(idVar, 4, elementInfo.getString(0), elementInfo.getString(1), 0L, 8, null);
        id idVar2 = this.f113688d;
        fd fdVar = idVar2.f112085g;
        View view2 = fdVar != null ? fdVar.f111800i : null;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(4);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveElementWidget$ElementAdapter$onBindViewHolder$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/widget/FinderLiveElementWidget$ElementAdapter$onBindViewHolder$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        fd fdVar2 = this.f113690f;
        idVar2.f112085g = fdVar2;
        View view3 = fdVar2 != null ? fdVar2.f111800i : null;
        if (view3 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveElementWidget$ElementAdapter$onBindViewHolder$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/widget/FinderLiveElementWidget$ElementAdapter$onBindViewHolder$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        fdVar2.getClass();
        kotlin.jvm.internal.o.g(elementInfo, "elementInfo");
        kotlinx.coroutines.q2 q2Var = fdVar2.f111803o;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        id idVar3 = fdVar2.f111804p;
        kotlinx.coroutines.x0 x0Var = idVar3.f112080b;
        fdVar2.f111803o = x0Var != null ? kotlinx.coroutines.l.d(x0Var, null, null, new ed(elementInfo, idVar3, fdVar2, null), 3, null) : null;
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveElementWidget$ElementAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
