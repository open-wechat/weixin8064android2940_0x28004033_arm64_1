package com.tencent.mm.plugin.appbrand.jsapi.fakenative;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.b27;
import wq4.hv3;
import wq4.qj;

/* loaded from: classes8.dex */
public class a0 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f76154d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f76155e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f76156f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f76157g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f76158h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ i0 f76159i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f76160m;

    public a0(int i16, String str, String str2, String str3, String str4, i0 i0Var, String str5) {
        this.f76154d = i16;
        this.f76155e = str;
        this.f76156f = str2;
        this.f76157g = str3;
        this.f76158h = str4;
        this.f76159i = i0Var;
        this.f76160m = str5;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        String str;
        OpenBusinessViewUtil$BusinessAppInfoParcel openBusinessViewUtil$BusinessAppInfoParcel = (OpenBusinessViewUtil$BusinessAppInfoParcel) obj;
        qj qjVar = null;
        if (openBusinessViewUtil$BusinessAppInfoParcel == null || x8.K0(openBusinessViewUtil$BusinessAppInfoParcel.f76115d) || openBusinessViewUtil$BusinessAppInfoParcel.f76118g == null) {
            m2.e("MicroMsg.OpenBusinessViewUtil", "onCallback, data or cacheKey or respBuff is null", null);
            z.a(this.f76154d, this.f76155e, this.f76156f, this.f76157g, this.f76158h, this.f76159i, true, this.f76160m);
            return;
        }
        long jH1 = x8.H1(openBusinessViewUtil$BusinessAppInfoParcel.f76117f);
        long j16 = openBusinessViewUtil$BusinessAppInfoParcel.f76116e;
        if (j16 <= 0) {
            j16 = 864000;
        }
        boolean z16 = false;
        boolean z17 = jH1 > j16;
        m2.j("MicroMsg.OpenBusinessViewUtil", "expireTime:%d, duration:%d", Long.valueOf(jH1), Long.valueOf(openBusinessViewUtil$BusinessAppInfoParcel.f76116e));
        if (z17) {
            m2.e("MicroMsg.OpenBusinessViewUtil", "onCallback, data exceed the expire time, it will be deleted!!!", null);
            z.a(this.f76154d, this.f76155e, this.f76156f, this.f76157g, this.f76158h, this.f76159i, true, this.f76160m);
            return;
        }
        hv3 hv3Var = new hv3();
        try {
            hv3Var.parseFrom(openBusinessViewUtil$BusinessAppInfoParcel.f76118g);
        } catch (Exception e16) {
            m2.n("MicroMsg.OpenBusinessViewUtil", e16, "parse response from respBuff", new Object[0]);
        }
        if (x8.K0(hv3Var.f401094i)) {
            str = (!x8.K0(hv3Var.f401094i) || x8.K0(hv3Var.f401090e)) ? "" : hv3Var.f401090e;
        } else {
            str = hv3Var.f401094i + "?" + this.f76156f;
        }
        String str2 = str;
        m2.j("MicroMsg.OpenBusinessViewUtil", "transBusinessAppInfo, request success, appId:%s, new path:%s, old path:%s", hv3Var.f401089d, str2, hv3Var.f401090e);
        i0 i0Var = this.f76159i;
        if (i0Var != null) {
            b27 b27Var = hv3Var.f401095m;
            if (b27Var != null) {
                qjVar = b27Var.f395262e;
                z16 = b27Var.f395261d;
            }
            i0Var.a(hv3Var.f401089d, str2, hv3Var.f401091f, z16, qjVar);
            z.a(this.f76154d, this.f76155e, this.f76156f, this.f76157g, this.f76158h, this.f76159i, false, this.f76160m);
        }
    }
}
