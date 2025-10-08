package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.ui.vas.VASActivity;
import com.tencent.mm.ui.vas.VASCommonFragment;

/* loaded from: classes2.dex */
public final class zv extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ FinderProfileDrawerUIC f128522d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zv(FinderProfileDrawerUIC finderProfileDrawerUIC) {
        super(2);
        this.f128522d = finderProfileDrawerUIC;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        VASCommonFragment vASCommonFragment;
        VASActivity vASActivity;
        bo2.q layout = (bo2.q) obj;
        bo2.r action = (bo2.r) obj2;
        kotlin.jvm.internal.o.g(layout, "layout");
        kotlin.jvm.internal.o.g(action, "action");
        if (action == bo2.r.f17217e && (vASCommonFragment = this.f128522d.f125608d) != null && (vASActivity = vASCommonFragment.f197740p) != null) {
            d05.z zVar = d05.z.f207384a;
            if (((com.tencent.mm.plugin.finder.profile.uic.n2) zVar.a(vASActivity).a(com.tencent.mm.plugin.finder.profile.uic.n2.class)).f117158r == 0) {
                ((com.tencent.mm.plugin.finder.profile.uic.n2) zVar.a(vASActivity).a(com.tencent.mm.plugin.finder.profile.uic.n2.class)).f117158r = 3;
            }
        }
        return oh5.f0.f319900a;
    }
}
