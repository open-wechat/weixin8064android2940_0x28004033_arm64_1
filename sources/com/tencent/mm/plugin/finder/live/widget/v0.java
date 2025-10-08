package com.tencent.mm.plugin.finder.live.widget;

import java.util.List;
import wq4.a72;
import wq4.qv3;

/* loaded from: classes3.dex */
public final class v0 implements yo4.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f113356d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f113357e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f113358f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f113359g;

    public v0(z0 z0Var, boolean z16, float f16, float f17) {
        this.f113356d = z0Var;
        this.f113357e = z16;
        this.f113358f = f16;
        this.f113359g = f17;
    }

    @Override // yo4.e
    public void T1(String str, List list) {
        z0 z0Var = this.f113356d;
        String strU = z0Var.U();
        StringBuilder sb6 = new StringBuilder("getPoiCityInfo: onGetLbsLifes, isNeedLoadingToast: ");
        boolean z16 = this.f113357e;
        sb6.append(z16);
        sb6.append(" city:");
        sb6.append(str);
        sb6.append(", list size:");
        oh5.f0 f0Var = null;
        sb6.append(list != null ? Integer.valueOf(list.size()) : null);
        com.tencent.mm.sdk.platformtools.m2.j(strU, sb6.toString(), null);
        if (z16) {
            z0Var.I.b();
        }
        if (str == null || str.length() == 0) {
            z0.R(z0Var, z16);
            return;
        }
        z0Var.L = com.tencent.mm.plugin.finder.assist.n3.f96932a.e(list != null ? (qv3) ph5.n0.X(list) : null, this.f113358f, this.f113359g, str);
        z0Var.getClass();
        a72 a72Var = z0Var.L;
        if (a72Var != null) {
            z0Var.Y(a72Var);
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            z0.R(z0Var, z16);
        }
    }
}
