package com.tencent.mm.plugin.finder.live.widget;

import java.util.List;
import wq4.a72;
import wq4.qv3;

/* loaded from: classes3.dex */
public final class yq implements xl {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ cr f113720a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f113721b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a72 f113722c;

    public yq(cr crVar, List list, a72 a72Var) {
        this.f113720a = crVar;
        this.f113721b = list;
        this.f113722c = a72Var;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.xl
    public void a(int i16) {
        cr crVar = this.f113720a;
        crVar.T(3);
        qv3 qv3Var = (qv3) ph5.n0.Y(this.f113721b, i16);
        String str = crVar.I;
        StringBuilder sb6 = new StringBuilder("[onTagClick] name = ");
        sb6.append(qv3Var != null ? qv3Var.f408527e : null);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        a72 a72Var = this.f113722c;
        if (qv3Var != null) {
            a72Var.set(3, qv3Var.f408527e);
            a72Var.set(5, qv3Var.f408526d);
        }
        crVar.f111477q1 = a72Var;
        ((kotlinx.coroutines.flow.g3) ((zd2.z0) crVar.H.a(zd2.z0.class)).f444367n).i(a72Var);
        crVar.S(a72Var);
    }
}
