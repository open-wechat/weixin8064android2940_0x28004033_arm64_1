package com.tencent.mm.plugin.finder.live.widget;

import java.util.List;
import wq4.a72;
import wq4.qv3;

/* loaded from: classes3.dex */
public final class aq implements xl {

    /* renamed from: a */
    public final /* synthetic */ List f111271a;

    /* renamed from: b */
    public final /* synthetic */ dq f111272b;

    /* renamed from: c */
    public final /* synthetic */ a72 f111273c;

    public aq(List list, dq dqVar, a72 a72Var) {
        this.f111271a = list;
        this.f111272b = dqVar;
        this.f111273c = a72Var;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.xl
    public void a(int i16) {
        qv3 qv3Var = (qv3) ph5.n0.Y(this.f111271a, i16);
        StringBuilder sb6 = new StringBuilder("[onTagClick] name = ");
        sb6.append(qv3Var != null ? qv3Var.f408527e : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostLocationWidget", sb6.toString(), null);
        a72 a72Var = this.f111273c;
        if (qv3Var != null) {
            a72Var.set(3, qv3Var.f408527e);
            a72Var.set(5, qv3Var.f408526d);
        }
        ((kotlinx.coroutines.flow.g3) ((zd2.z0) this.f111272b.getStore().business(zd2.z0.class)).f444367n).i(a72Var);
    }
}
