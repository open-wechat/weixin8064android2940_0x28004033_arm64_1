package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.autogen.events.FollowUserEvent;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.MMActivity;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class sw extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FollowUserEvent f103182d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ yx f103183e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sw(FollowUserEvent followUserEvent, yx yxVar) {
        super(0);
        this.f103182d = followUserEvent;
        this.f103183e = yxVar;
    }

    @Override // di5.a
    public Object invoke() {
        c75.n0 n0VarC0;
        FollowUserEvent followUserEvent = this.f103182d;
        dl.yd ydVar = followUserEvent.f51691g;
        int i16 = ydVar.f214636b;
        yx yxVar = this.f103183e;
        if (i16 == 2 && yxVar.f105321p == 3) {
            String finderUser = ydVar.f214635a;
            kotlin.jvm.internal.o.f(finderUser, "finderUser");
            yx.t0(yxVar, finderUser);
        }
        dl.yd ydVar2 = followUserEvent.f51691g;
        int i17 = ydVar2.f214639e;
        MMActivity activity = yxVar.f105314g;
        kotlin.jvm.internal.o.g(activity, "activity");
        if (i17 != ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3().getInteger(5)) {
            String finderUser2 = ydVar2.f214635a;
            kotlin.jvm.internal.o.f(finderUser2, "finderUser");
            Iterator it = yxVar.C.getDataList().iterator();
            int i18 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i19 = i18 + 1;
                if (i18 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                sf2.j5 j5Var = (sf2.j5) next;
                if ((j5Var instanceof BaseFinderFeed) && kotlin.jvm.internal.o.b(((BaseFinderFeed) j5Var).getFeedObject().getUserName(), finderUser2) && (n0VarC0 = yxVar.C0()) != null) {
                    n0VarC0.notifyItemChanged(i18, new oh5.l(29, 1));
                }
                i18 = i19;
            }
        }
        return oh5.f0.f319900a;
    }
}
