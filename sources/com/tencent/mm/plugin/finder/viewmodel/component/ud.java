package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.w26;

/* loaded from: classes2.dex */
public final class ud extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ vd f128010a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f128011b;

    public ud(vd vdVar, c75.s0 s0Var) {
        this.f128010a = vdVar;
        this.f128011b = s0Var;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        y42.l0 l0VarP3;
        kotlin.jvm.internal.o.g(view, "view");
        vd vdVar = this.f128010a;
        vdVar.getClass();
        c75.s0 holder = this.f128011b;
        kotlin.jvm.internal.o.g(holder, "holder");
        if (z16) {
            Object obj = holder.f20435i;
            Object obj2 = null;
            BaseFinderFeed baseFinderFeed = obj instanceof BaseFinderFeed ? (BaseFinderFeed) obj : null;
            if (baseFinderFeed == null || (l0VarP3 = vdVar.P3(baseFinderFeed)) == null) {
                return;
            }
            LinkedList<w26> style = l0VarP3.f429607a.getStyle();
            kotlin.jvm.internal.o.f(style, "getStyle(...)");
            Iterator<T> it = style.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                w26 w26Var = (w26) next;
                kotlin.jvm.internal.o.d(w26Var);
                if (vdVar.Q3(w26Var)) {
                    obj2 = next;
                    break;
                }
            }
            w26 w26Var2 = (w26) obj2;
            if (w26Var2 == null || ((wq4.y20) w26Var2.getCustom(31)) == null) {
                return;
            }
            y42.n.c(y42.n.f429654a, vdVar.getContext(), view, l0VarP3, 0, "feed_jump_carousel", y42.l.f429604d, null, null, 200, null);
        }
    }
}
