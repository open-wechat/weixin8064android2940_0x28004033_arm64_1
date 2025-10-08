package com.tencent.mm.plugin.appbrand.networking;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Locale;

/* loaded from: classes8.dex */
public enum s0 implements c0 {
    INSTANCE;


    /* renamed from: e, reason: collision with root package name */
    public static final boolean f81150e;

    /* renamed from: f, reason: collision with root package name */
    public static final ss4.g f81151f;

    /* renamed from: g, reason: collision with root package name */
    public static final q0 f81152g;

    static {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        f81150e = vs4.c.a();
        f81151f = new ss4.g("MicroMsg.WxaCgiServiceWC");
        q0 q0Var = new q0(null);
        f81152g = q0Var;
        q0Var.put(-1327997639, 1714);
        q0Var.put(-1275324719, 1192);
        q0Var.put(933572841, 1345);
        q0Var.put(863922063, 1115);
        q0Var.put(-2066070349, 1862);
        q0Var.put(-1914617239, aj.d.CTRL_INDEX);
        q0Var.put(-1866359436, com.tencent.mm.plugin.appbrand.jsapi.profile.l.CTRL_INDEX);
        q0Var.put(-1785304773, x31.d.CTRL_INDEX);
        q0Var.put(1719564262, s51.r.CTRL_INDEX);
        q0Var.put(1410133958, 1157);
        q0Var.put(-1813933127, a71.a.CTRL_INDEX);
        q0Var.put(1292008571, 2932);
        q0Var.put(127341741, 2695);
        q0Var.put(-150020997, 1024);
        q0Var.put(-86607985, 2775);
        q0Var.put(-94918271, 1010);
        q0Var.put(-735781660, 2536);
        q0Var.put(1292008571, 2932);
        q0Var.put(127341741, 2695);
        q0Var.put(-150020997, 1024);
        q0Var.put(-86607985, 2775);
        q0Var.put(-94918271, 1010);
        q0Var.put(-735781660, 2536);
        q0Var.put(865414636, 1133);
        q0Var.put(2087547335, 4602);
        q0Var.put(-397765444, 1912);
        q0Var.put(1410133958, 1157);
        q0Var.put(-1813933127, a71.a.CTRL_INDEX);
        q0Var.put(-453030458, 1029);
        q0Var.put(865464761, 1117);
        q0Var.put(-306295037, 2920);
        q0Var.put(930481433, 2946);
        q0Var.put(-1772031937, 4428);
        q0Var.put(-946646219, 1009);
        q0Var.put(-917290477, 7056);
        q0Var.put(1063353410, 2955);
    }

    @Override // com.tencent.mm.plugin.appbrand.networking.c0
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ma5.g z0(String str, String str2, com.tencent.mm.protobuf.f fVar, Class cls) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        q0 q0Var = f81152g;
        q0Var.getClass();
        int i16 = q0Var.get(str.hashCode(), -1);
        boolean z16 = f81150e;
        if (i16 == -1) {
            nh5.a.b(String.format(Locale.US, "Found invalid funcid, please register %s in this map.", str), Boolean.FALSE, Boolean.valueOf(z16));
        }
        lVar.f66577d = i16;
        lVar.f66576c = str;
        lVar.f66574a = fVar;
        try {
            lVar.f66575b = (com.tencent.mm.protobuf.f) cls.newInstance();
        } catch (IllegalAccessException | InstantiationException e16) {
            m2.e("MicroMsg.WxaCgiServiceWC", "new Response failed %s", cls.getName());
            if (z16) {
                throw new RuntimeException(e16);
            }
        }
        ma5.g gVarA = ma5.h.a();
        gVarA.D(f81151f);
        gVarA.K(new p0(this, lVar, str));
        return gVarA;
    }
}
