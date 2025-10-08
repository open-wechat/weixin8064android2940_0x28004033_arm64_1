package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.w26;

/* loaded from: classes2.dex */
public final class be extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ie f125858a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f125859b;

    public be(ie ieVar, c75.s0 s0Var) {
        this.f125858a = ieVar;
        this.f125859b = s0Var;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        List list;
        FinderJumpInfo finderJumpInfoO3;
        kotlin.jvm.internal.o.g(view, "view");
        ie ieVar = this.f125858a;
        ieVar.getClass();
        if (z16) {
            Object obj = this.f125859b.f20435i;
            Object obj2 = null;
            BaseFinderFeed baseFinderFeed = obj instanceof BaseFinderFeed ? (BaseFinderFeed) obj : null;
            if (baseFinderFeed == null || (list = (List) ieVar.P3().G3(baseFinderFeed.getItemId()).getValue()) == null || (finderJumpInfoO3 = ieVar.O3(baseFinderFeed, list)) == null) {
                return;
            }
            LinkedList<w26> style = finderJumpInfoO3.getStyle();
            kotlin.jvm.internal.o.f(style, "getStyle(...)");
            Iterator<T> it = style.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                w26 w26Var = (w26) next;
                kotlin.jvm.internal.o.d(w26Var);
                if (ieVar.R3(w26Var)) {
                    obj2 = next;
                    break;
                }
            }
            w26 w26Var2 = (w26) obj2;
            if (w26Var2 == null || ((wq4.y20) w26Var2.getCustom(31)) == null) {
                return;
            }
            y42.l0 l0Var = new y42.l0(finderJumpInfoO3);
            l0Var.f429616f = baseFinderFeed;
            l0Var.f429629s = 23;
            l0Var.f429628r = 16;
            y42.n.c(y42.n.f429654a, ieVar.getContext(), view, l0Var, 0, "feed_jump_carousel", y42.l.f429604d, null, null, 200, null);
        }
    }
}
