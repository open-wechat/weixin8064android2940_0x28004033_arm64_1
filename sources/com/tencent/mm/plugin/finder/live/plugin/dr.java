package com.tencent.mm.plugin.finder.live.plugin;

import java.util.List;
import wq4.a72;
import wq4.qv3;

/* loaded from: classes3.dex */
public final class dr implements yo4.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nr f106435d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f106436e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f106437f;

    public dr(nr nrVar, float f16, float f17) {
        this.f106435d = nrVar;
        this.f106436e = f16;
        this.f106437f = f17;
    }

    @Override // yo4.e
    public void T1(String str, List list) {
        od2.f4 f4Var;
        nr nrVar = this.f106435d;
        if (!nrVar.f107616q1) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveInputPlugin", "getPoiCityInfo: mounted = false", null);
            return;
        }
        StringBuilder sb6 = new StringBuilder("getPoiCityInfo: onGetLbsLifes, city:");
        sb6.append(str);
        sb6.append(", list size:");
        sb6.append(list != null ? Integer.valueOf(list.size()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveInputPlugin", sb6.toString(), null);
        if (str == null || str.length() == 0) {
            return;
        }
        nrVar.f107614p1 = com.tencent.mm.plugin.finder.assist.n3.f96932a.e(list != null ? (qv3) ph5.n0.X(list) : null, this.f106436e, this.f106437f, str);
        a72 a72Var = nrVar.f107614p1;
        if (a72Var == null || (f4Var = nrVar.L) == null) {
            return;
        }
        f4Var.x(a72Var);
    }
}
