package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.plugin.finder.live.plugin.ne0;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes.dex */
public final class ww extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qp2.f f113574d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f113575e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f113576f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ yw f113577g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ww(qp2.f fVar, int i16, List list, yw ywVar) {
        super(0);
        this.f113574d = fVar;
        this.f113575e = i16;
        this.f113576f = list;
        this.f113577g = ywVar;
    }

    @Override // di5.a
    public Object invoke() {
        ne0 ne0Var;
        qb2.dd ddVarK;
        this.f113574d.b();
        StringBuilder sb6 = new StringBuilder("switch role succeeded. role type ");
        int i16 = this.f113575e;
        sb6.append(i16);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveSwitchRoleDialog", sb6.toString(), null);
        md2.k4.f304092a.V2(new LinkedList(this.f113576f), i16, k12.b.f285577e.u1().getLong(5));
        tb2.e eVar = tb2.e.f363001m;
        if (eVar != null && (ddVarK = qb2.nc.f334681a.k(eVar)) != null) {
            ((qb2.e4) ddVarK).p(null);
        }
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = qb2.nc.f334687d;
        if (k0Var != null && (ne0Var = (ne0) k0Var.getPlugin(ne0.class)) != null) {
            ne0Var.K0(8);
        }
        yw ywVar = this.f113577g;
        ywVar.f113733i.invoke(Integer.valueOf(i16));
        ywVar.a();
        return oh5.f0.f319900a;
    }
}
