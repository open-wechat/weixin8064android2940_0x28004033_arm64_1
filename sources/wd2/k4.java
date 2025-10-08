package wd2;

import android.view.View;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import dz0.w6;
import java.util.ArrayList;
import java.util.Collections;
import nt0.kc;
import pp2.z8;

/* loaded from: classes.dex */
public final class k4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f390936d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p4 f390937e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f390938f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k4(View view, p4 p4Var, String str) {
        super(1);
        this.f390936d = view;
        this.f390937e = p4Var;
        this.f390938f = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.plugin.finder.extension.reddot.a it = (com.tencent.mm.plugin.finder.extension.reddot.a) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if (it.f99557a) {
            View view = this.f390936d;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/component/FinderLivePostBtnUIC$showLiveBottomSheet$1$1$OnMMMenuItemGetView$2$1", "invoke", "(Lcom/tencent/mm/plugin/finder/extension/reddot/BaseRedDotResult;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/viewmodel/component/FinderLivePostBtnUIC$showLiveBottomSheet$1$1$OnMMMenuItemGetView$2$1", "invoke", "(Lcom/tencent/mm/plugin/finder/extension/reddot/BaseRedDotResult;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            com.tencent.mm.sdk.platformtools.m2.j(this.f390937e.f391022d, "createLiveReddot " + this.f390938f + " expose, time:" + kc.c(), null);
            ra raVar = it.f99559c;
            if (raVar != null) {
                z8.Q0(((w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke(), raVar, this.f390938f, kc.c(), false, 8, null);
            }
        } else {
            View view2 = this.f390936d;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/component/FinderLivePostBtnUIC$showLiveBottomSheet$1$1$OnMMMenuItemGetView$2$1", "invoke", "(Lcom/tencent/mm/plugin/finder/extension/reddot/BaseRedDotResult;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/viewmodel/component/FinderLivePostBtnUIC$showLiveBottomSheet$1$1$OnMMMenuItemGetView$2$1", "invoke", "(Lcom/tencent/mm/plugin/finder/extension/reddot/BaseRedDotResult;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return oh5.f0.f319900a;
    }
}
