package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import wq4.kr2;

/* loaded from: classes3.dex */
public final class ir extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ er f112111d;

    /* renamed from: e */
    public final /* synthetic */ lr f112112e;

    /* renamed from: f */
    public final /* synthetic */ dr f112113f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ir(er erVar, lr lrVar, dr drVar) {
        super(1);
        this.f112111d = erVar;
        this.f112112e = lrVar;
        this.f112113f = drVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.plugin.finder.extension.reddot.a it = (com.tencent.mm.plugin.finder.extension.reddot.a) obj;
        kotlin.jvm.internal.o.g(it, "it");
        boolean z16 = it.f99557a;
        if (z16) {
            er erVar = this.f112111d;
            if (kotlin.jvm.internal.o.b(erVar.f111717f, "startlive.mode.audio.ktv")) {
                com.tencent.mm.sdk.platformtools.m2.j(this.f112112e.H, "createLiveReddot " + erVar.f111717f + " expose, time:" + nt0.kc.c(), null);
                com.tencent.mm.plugin.finder.extension.reddot.ra raVar = it.f99559c;
                if (raVar != null) {
                    pp2.z8.Q0(((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke(), raVar, erVar.f111717f, nt0.kc.c(), false, 8, null);
                }
            }
        }
        dr drVar = this.f112113f;
        View view = drVar.f111620h;
        View view2 = drVar.f111621i;
        if (z16) {
            kr2 kr2Var = it.f99558b;
            Integer numValueOf = kr2Var != null ? Integer.valueOf(kr2Var.f403372d) : null;
            if (numValueOf != null && numValueOf.intValue() == 6) {
                if (view2 != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLivePostSubModePanel$mAdapter$2$1$onBindViewHolder$2", "invoke", "(Lcom/tencent/mm/plugin/finder/extension/reddot/BaseRedDotResult;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/widget/FinderLivePostSubModePanel$mAdapter$2$1$onBindViewHolder$2", "invoke", "(Lcom/tencent/mm/plugin/finder/extension/reddot/BaseRedDotResult;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLivePostSubModePanel$mAdapter$2$1$onBindViewHolder$2", "invoke", "(Lcom/tencent/mm/plugin/finder/extension/reddot/BaseRedDotResult;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLivePostSubModePanel$mAdapter$2$1$onBindViewHolder$2", "invoke", "(Lcom/tencent/mm/plugin/finder/extension/reddot/BaseRedDotResult;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                if (view2 != null) {
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal3 = je0.c.f279565a;
                    arrayList3.add(8);
                    Collections.reverse(arrayList3);
                    ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLivePostSubModePanel$mAdapter$2$1$onBindViewHolder$2", "invoke", "(Lcom/tencent/mm/plugin/finder/extension/reddot/BaseRedDotResult;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/widget/FinderLivePostSubModePanel$mAdapter$2$1$onBindViewHolder$2", "invoke", "(Lcom/tencent/mm/plugin/finder/extension/reddot/BaseRedDotResult;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList4.add(0);
                Collections.reverse(arrayList4);
                ie0.a.d(view, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLivePostSubModePanel$mAdapter$2$1$onBindViewHolder$2", "invoke", "(Lcom/tencent/mm/plugin/finder/extension/reddot/BaseRedDotResult;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLivePostSubModePanel$mAdapter$2$1$onBindViewHolder$2", "invoke", "(Lcom/tencent/mm/plugin/finder/extension/reddot/BaseRedDotResult;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            if (view2 != null) {
                ArrayList arrayList5 = new ArrayList();
                ThreadLocal threadLocal5 = je0.c.f279565a;
                arrayList5.add(8);
                Collections.reverse(arrayList5);
                ie0.a.d(view2, arrayList5.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLivePostSubModePanel$mAdapter$2$1$onBindViewHolder$2", "invoke", "(Lcom/tencent/mm/plugin/finder/extension/reddot/BaseRedDotResult;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/widget/FinderLivePostSubModePanel$mAdapter$2$1$onBindViewHolder$2", "invoke", "(Lcom/tencent/mm/plugin/finder/extension/reddot/BaseRedDotResult;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            ArrayList arrayList6 = new ArrayList();
            ThreadLocal threadLocal6 = je0.c.f279565a;
            arrayList6.add(8);
            Collections.reverse(arrayList6);
            ie0.a.d(view, arrayList6.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLivePostSubModePanel$mAdapter$2$1$onBindViewHolder$2", "invoke", "(Lcom/tencent/mm/plugin/finder/extension/reddot/BaseRedDotResult;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLivePostSubModePanel$mAdapter$2$1$onBindViewHolder$2", "invoke", "(Lcom/tencent/mm/plugin/finder/extension/reddot/BaseRedDotResult;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return oh5.f0.f319900a;
    }
}
