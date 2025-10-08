package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import wq4.ux3;

/* loaded from: classes9.dex */
public final class gv implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qv f111932d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ux3 f111933e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ nv f111934f;

    public gv(qv qvVar, ux3 ux3Var, nv nvVar) {
        this.f111932d = qvVar;
        this.f111933e = ux3Var;
        this.f111934f = nvVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveScreenEffectWidget$ElementAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        qv qvVar = this.f111932d;
        ux3 elementInfo = this.f111933e;
        qv.b(qvVar, 4, elementInfo.getString(0), elementInfo.getString(1), 0L, 8, null);
        qv qvVar2 = this.f111932d;
        nv nvVar = qvVar2.f112966g;
        View view2 = nvVar != null ? nvVar.f112641i : null;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(4);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveScreenEffectWidget$ElementAdapter$onBindViewHolder$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/widget/FinderLiveScreenEffectWidget$ElementAdapter$onBindViewHolder$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        nv nvVar2 = this.f111934f;
        qvVar2.f112966g = nvVar2;
        View view3 = nvVar2 != null ? nvVar2.f112641i : null;
        if (view3 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveScreenEffectWidget$ElementAdapter$onBindViewHolder$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/widget/FinderLiveScreenEffectWidget$ElementAdapter$onBindViewHolder$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        nvVar2.getClass();
        kotlin.jvm.internal.o.g(elementInfo, "elementInfo");
        kotlinx.coroutines.q2 q2Var = nvVar2.f112644o;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        qv qvVar3 = nvVar2.f112645p;
        kotlinx.coroutines.x0 x0Var = qvVar3.f112961b;
        nvVar2.f112644o = x0Var != null ? kotlinx.coroutines.l.d(x0Var, null, null, new mv(elementInfo, qvVar3, nvVar2, null), 3, null) : null;
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveScreenEffectWidget$ElementAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
