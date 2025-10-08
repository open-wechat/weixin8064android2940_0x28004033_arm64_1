package com.tencent.mm.plugin.websearch;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import mh4.i2;

/* loaded from: classes8.dex */
public class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f171537d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Map f171538e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f171539f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f171540g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f171541h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f171542i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f171543m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ r0 f171544n;

    public h0(r0 r0Var, int i16, Map map, int i17, int i18, String str, String str2, String str3) {
        this.f171544n = r0Var;
        this.f171537d = i16;
        this.f171538e = map;
        this.f171539f = i17;
        this.f171540g = i18;
        this.f171541h = str;
        this.f171542i = str2;
        this.f171543m = str3;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.WebSearch.FTSWebViewLogic", "getTeachSearchData realTime, webviewID = %d", Integer.valueOf(this.f171537d));
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        r0 r0Var = this.f171544n;
        s1VarD.a(1048, r0Var);
        String strF = k2.f(a3.f181960a);
        long jOptLong = i2.d("discoverSearchEntry").optLong("guideParam");
        Map map = this.f171538e;
        r0Var.f171595h = new mh4.t1(this.f171539f, this.f171540g, (!map.containsKey("h5Version") || map.get("h5Version") == null) ? o1.a(0) : ((Integer) map.get("h5Version")).intValue(), this.f171537d, strF, jOptLong, this.f171541h, this.f171542i, this.f171543m);
        rg0.j1.d().g(r0Var.f171595h);
    }
}
