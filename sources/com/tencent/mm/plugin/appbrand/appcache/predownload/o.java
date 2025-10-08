package com.tencent.mm.plugin.appbrand.appcache.predownload;

import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionInfo;
import com.tencent.mm.plugin.appbrand.utils.s4;
import com.tencent.mm.sdk.platformtools.m2;
import h21.b5;
import h21.s3;
import wq4.bz4;
import wq4.cz4;
import wq4.e66;

/* loaded from: classes4.dex */
public final class o extends com.tencent.mm.modelbase.i {

    /* renamed from: y, reason: collision with root package name */
    public static final j f71473y = new j(null);

    /* renamed from: m, reason: collision with root package name */
    public final String f71474m;

    /* renamed from: n, reason: collision with root package name */
    public final String f71475n;

    /* renamed from: o, reason: collision with root package name */
    public final String f71476o;

    /* renamed from: p, reason: collision with root package name */
    public final int f71477p;

    /* renamed from: q, reason: collision with root package name */
    public final String f71478q;

    /* renamed from: r, reason: collision with root package name */
    public final String f71479r;

    /* renamed from: s, reason: collision with root package name */
    public final String f71480s;

    /* renamed from: t, reason: collision with root package name */
    public final int f71481t;

    /* renamed from: u, reason: collision with root package name */
    public int f71482u;

    /* renamed from: v, reason: collision with root package name */
    public final long f71483v;

    /* renamed from: w, reason: collision with root package name */
    public long f71484w;

    /* renamed from: x, reason: collision with root package name */
    public String f71485x;

    public /* synthetic */ o(String str, String str2, String str3, int i16, String str4, int i17, kotlin.jvm.internal.i iVar) {
        this((i17 & 1) != 0 ? null : str, (i17 & 2) != 0 ? null : str2, (i17 & 4) != 0 ? null : str3, (i17 & 8) != 0 ? 0 : i16, (i17 & 16) != 0 ? null : str4);
    }

    @Override // com.tencent.mm.modelbase.i
    public ma5.g j() {
        s3 s3VarPa;
        WxaAttributes$WxaVersionInfo wxaAttributes$WxaVersionInfoF0;
        s3 s3VarPa2;
        int i16 = 0;
        String str = this.f71474m;
        boolean z16 = str == null || str.length() == 0;
        String str2 = this.f71475n;
        if (z16) {
            if (str2 == null || str2.length() == 0) {
                q();
                return ma5.h.b(new m(this));
            }
        }
        if (h9.Pa() == null) {
            q();
            return ma5.h.b(new n(this));
        }
        b5 b5VarG1 = null;
        m2.j(this.f71479r, "do cgi with username[" + str + "] appId:[" + str2 + ']', null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        bz4 bz4Var = new bz4();
        e66 e66Var = new e66();
        if (str2 == null || str2.length() == 0) {
            e66Var.f397983d = str;
            if (!(str == null || str.length() == 0) && (s3VarPa = h9.Pa()) != null) {
                b5VarG1 = s3VarPa.G1(str, new String[0]);
            }
        } else {
            e66Var.f397987h = str2;
            if (!(str2 == null || str2.length() == 0) && (s3VarPa2 = h9.Pa()) != null) {
                b5VarG1 = s3VarPa2.v1(str2, new String[0]);
            }
        }
        if (b5VarG1 != null && (wxaAttributes$WxaVersionInfoF0 = b5VarG1.F0()) != null) {
            i16 = wxaAttributes$WxaVersionInfoF0.f73023d;
        }
        e66Var.f397984e = i16;
        e66Var.f397986g = this.f71476o;
        bz4Var.f396001d = e66Var;
        bz4Var.f396002e = true;
        bz4Var.f396003f = this.f71477p;
        bz4Var.f396005h = this.f71478q;
        lVar.f66574a = bz4Var;
        lVar.f66575b = new cz4();
        lVar.f66576c = this.f71480s;
        lVar.f66577d = this.f71481t;
        k(lVar.a());
        ma5.g gVarJ = super.j();
        kotlin.jvm.internal.o.d(gVarJ);
        return gVarJ;
    }

    public final void p(boolean z16) {
        if (!s4.a()) {
            j().a(f65.d.f226143b, new l(this, z16));
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).g(new k(this, z16));
    }

    public final void q() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new bz4();
        lVar.f66575b = new cz4();
        lVar.f66576c = this.f71480s;
        lVar.f66577d = this.f71481t;
        k(lVar.a());
    }

    public o(String str, String str2, String str3, int i16, String str4) {
        this.f71474m = str;
        this.f71475n = str2;
        this.f71476o = str3;
        this.f71477p = i16;
        this.f71478q = str4;
        this.f71479r = "MicroMsg.AppBrand.CgiPreDownloadCode(" + hashCode() + ')';
        this.f71480s = "/cgi-bin/mmbiz-bin/wxasync/wxaapp_predownloadcode";
        this.f71481t = 1479;
        this.f71483v = System.currentTimeMillis();
    }
}
