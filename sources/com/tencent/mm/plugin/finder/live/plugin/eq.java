package com.tencent.mm.plugin.finder.live.plugin;

import java.util.List;
import org.json.JSONException;
import wq4.a72;
import wq4.qv3;

/* loaded from: classes3.dex */
public final class eq implements yo4.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nr f106560d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f106561e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f106562f;

    public eq(nr nrVar, float f16, float f17) {
        this.f106560d = nrVar;
        this.f106561e = f16;
        this.f106562f = f17;
    }

    @Override // yo4.e
    public void T1(String str, List list) throws JSONException {
        nr nrVar = this.f106560d;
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
            nr.v1(nrVar);
            return;
        }
        nrVar.f107614p1 = com.tencent.mm.plugin.finder.assist.n3.f96932a.e(list != null ? (qv3) ph5.n0.X(list) : null, this.f106561e, this.f106562f, str);
        nrVar.getClass();
        a72 a72Var = nrVar.f107614p1;
        if (a72Var != null) {
            nr.t1(nrVar, a72Var);
        } else {
            nr.v1(nrVar);
        }
    }
}
