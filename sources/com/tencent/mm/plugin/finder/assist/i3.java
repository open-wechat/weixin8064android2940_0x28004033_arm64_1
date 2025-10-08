package com.tencent.mm.plugin.finder.assist;

import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.vas.VASActivity;
import com.tencent.mm.ui.vas.VASCommonFragment;

/* loaded from: classes2.dex */
public final class i3 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VASCommonFragment f96755d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMActivity f96756e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ bo2.q f96757f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3(VASCommonFragment vASCommonFragment, MMActivity mMActivity, bo2.q qVar) {
        super(2);
        this.f96755d = vASCommonFragment;
        this.f96756e = mMActivity;
        this.f96757f = qVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        VASActivity vASActivity;
        bo2.q layout = (bo2.q) obj;
        bo2.r action = (bo2.r) obj2;
        kotlin.jvm.internal.o.g(layout, "layout");
        kotlin.jvm.internal.o.g(action, "action");
        bo2.r rVar = bo2.r.f17217e;
        VASCommonFragment vASCommonFragment = this.f96755d;
        if (action == rVar && vASCommonFragment != null && (vASActivity = vASCommonFragment.f197740p) != null) {
            d05.z zVar = d05.z.f207384a;
            if (((com.tencent.mm.plugin.finder.profile.uic.n2) zVar.a(vASActivity).a(com.tencent.mm.plugin.finder.profile.uic.n2.class)).f117158r == 0) {
                ((com.tencent.mm.plugin.finder.profile.uic.n2) zVar.a(vASActivity).a(com.tencent.mm.plugin.finder.profile.uic.n2.class)).f117158r = 3;
            }
        }
        j45.t.a(this.f96756e).removeView(this.f96757f);
        VASActivity vASActivity2 = vASCommonFragment.f197740p;
        if (vASActivity2 != null) {
            vASActivity2.finish();
        }
        return oh5.f0.f319900a;
    }
}
