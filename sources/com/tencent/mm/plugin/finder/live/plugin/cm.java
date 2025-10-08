package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.view.MMPAGView;

/* loaded from: classes3.dex */
public final class cm extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ dm f106258d;

    /* renamed from: e */
    public final /* synthetic */ kn f106259e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cm(dm dmVar, kn knVar) {
        super(0);
        this.f106258d = dmVar;
        this.f106259e = knVar;
    }

    @Override // di5.a
    public Object invoke() {
        y62.dm dmVar;
        androidx.lifecycle.j0 j0Var;
        dm dmVar2 = this.f106258d;
        MMPAGView mMPAGView = dmVar2.f106412n.f106544f;
        if (mMPAGView != null && (dmVar = (y62.dm) this.f106259e.T0(y62.dm.class)) != null && (j0Var = dmVar.f430472n) != null) {
            j0Var.postValue(new oh5.l(dmVar2.f106417s, ah0.v.s(mMPAGView)));
        }
        return oh5.f0.f319900a;
    }
}
