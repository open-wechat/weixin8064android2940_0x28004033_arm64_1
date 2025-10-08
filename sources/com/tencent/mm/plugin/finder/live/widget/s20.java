package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import com.tencent.mm.plugin.finder.live.plugin.lf0;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class s20 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ x20 f113106d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s20(x20 x20Var) {
        super(1);
        this.f113106d = x20Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str;
        if (!((Boolean) obj).booleanValue()) {
            x20 x20Var = this.f113106d;
            View view = x20Var.f113598g;
            if (view == null) {
                kotlin.jvm.internal.o.o("rootView");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorGameTogetherWidget$initContentView$1", "invoke", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorGameTogetherWidget$initContentView$1", "invoke", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            com.tencent.mm.plugin.finder.live.plugin.i iVar = x20Var.f113594c;
            iVar.K0(8);
            lf0 lf0Var = iVar instanceof lf0 ? (lf0) iVar : null;
            if (lf0Var != null) {
                com.tencent.mm.sdk.platformtools.m2.j(lf0Var.f107318q, "releaseDynamicCardEnv", null);
                pk0.f0 f0Var = lf0Var.f107321t;
                if (f0Var != null && (str = f0Var.f327876e) != null) {
                    ((z90.r) ((aa0.x) bv4.n0.c(aa0.x.class))).fa(str);
                }
                lf0Var.f107321t = null;
                ((z90.r) ((aa0.x) bv4.n0.c(aa0.x.class))).ga(null);
                ((z90.r) ((aa0.x) bv4.n0.c(aa0.x.class))).getClass();
                o34.m.f316349a.a(2000L);
            }
        }
        return oh5.f0.f319900a;
    }
}
