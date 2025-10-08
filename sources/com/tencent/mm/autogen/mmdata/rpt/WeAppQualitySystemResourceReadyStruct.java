package com.tencent.mm.autogen.mmdata.rpt;

import fl.r0;
import fl.s0;
import fl.t0;
import fl.u0;
import fl.v0;
import ql3.a;

/* loaded from: classes8.dex */
public final class WeAppQualitySystemResourceReadyStruct extends a {
    public long A;
    public u0 C;
    public long D;
    public long E;

    /* renamed from: g, reason: collision with root package name */
    public r0 f59883g;

    /* renamed from: n, reason: collision with root package name */
    public t0 f59890n;

    /* renamed from: o, reason: collision with root package name */
    public s0 f59891o;

    /* renamed from: u, reason: collision with root package name */
    public long f59897u;

    /* renamed from: v, reason: collision with root package name */
    public long f59898v;

    /* renamed from: w, reason: collision with root package name */
    public long f59899w;

    /* renamed from: x, reason: collision with root package name */
    public long f59900x;

    /* renamed from: y, reason: collision with root package name */
    public v0 f59901y;

    /* renamed from: z, reason: collision with root package name */
    public long f59902z;

    /* renamed from: d, reason: collision with root package name */
    public String f59880d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f59881e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f59882f = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f59884h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f59885i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f59886j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f59887k = 0;

    /* renamed from: l, reason: collision with root package name */
    public long f59888l = 0;

    /* renamed from: m, reason: collision with root package name */
    public long f59889m = 0;

    /* renamed from: p, reason: collision with root package name */
    public long f59892p = 0;

    /* renamed from: q, reason: collision with root package name */
    public long f59893q = 0;

    /* renamed from: r, reason: collision with root package name */
    public long f59894r = 0;

    /* renamed from: s, reason: collision with root package name */
    public long f59895s = 0;

    /* renamed from: t, reason: collision with root package name */
    public long f59896t = 0;
    public String B = "";

    @Override // ql3.a
    public int g() {
        return 15766;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59880d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59881e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59882f);
        stringBuffer.append(",");
        r0 r0Var = this.f59883g;
        stringBuffer.append(r0Var != null ? r0Var.f230931d : -1);
        stringBuffer.append(",");
        stringBuffer.append(this.f59884h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59885i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59886j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59887k);
        stringBuffer.append(",");
        stringBuffer.append(this.f59888l);
        stringBuffer.append(",");
        stringBuffer.append(this.f59889m);
        stringBuffer.append(",");
        t0 t0Var = this.f59890n;
        stringBuffer.append(t0Var != null ? t0Var.f230949d : -1);
        stringBuffer.append(",");
        s0 s0Var = this.f59891o;
        stringBuffer.append(s0Var != null ? s0Var.f230940d : -1);
        stringBuffer.append(",");
        stringBuffer.append(this.f59892p);
        stringBuffer.append(",");
        stringBuffer.append(this.f59893q);
        stringBuffer.append(",0,0,");
        stringBuffer.append(this.f59894r);
        stringBuffer.append(",");
        stringBuffer.append(this.f59895s);
        stringBuffer.append(",");
        stringBuffer.append(this.f59896t);
        stringBuffer.append(",");
        stringBuffer.append(this.f59897u);
        stringBuffer.append(",");
        stringBuffer.append(this.f59898v);
        stringBuffer.append(",");
        stringBuffer.append(this.f59899w);
        stringBuffer.append(",");
        stringBuffer.append(this.f59900x);
        stringBuffer.append(",");
        v0 v0Var = this.f59901y;
        stringBuffer.append(v0Var != null ? v0Var.f230967d : -1);
        stringBuffer.append(",");
        stringBuffer.append(this.f59902z);
        stringBuffer.append(",");
        stringBuffer.append(this.A);
        stringBuffer.append(",");
        stringBuffer.append(this.B);
        stringBuffer.append(",");
        u0 u0Var = this.C;
        stringBuffer.append(u0Var != null ? u0Var.f230958d : -1);
        stringBuffer.append(",");
        stringBuffer.append(this.D);
        stringBuffer.append(",");
        stringBuffer.append(this.E);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("InstanceId:");
        stringBuffer.append(this.f59880d);
        stringBuffer.append("\r\nAppId:");
        stringBuffer.append(this.f59881e);
        stringBuffer.append("\r\nAppVersion:");
        stringBuffer.append(this.f59882f);
        stringBuffer.append("\r\nAppState:");
        stringBuffer.append(this.f59883g);
        stringBuffer.append("\r\nAppType:");
        stringBuffer.append(this.f59884h);
        stringBuffer.append("\r\nCostTimeMs:");
        stringBuffer.append(this.f59885i);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f59886j);
        stringBuffer.append("\r\nStartTimeStampMs:");
        stringBuffer.append(this.f59887k);
        stringBuffer.append("\r\nEndTimeStampMs:");
        stringBuffer.append(this.f59888l);
        stringBuffer.append("\r\nPkgSize:");
        stringBuffer.append(this.f59889m);
        stringBuffer.append("\r\nIsLaunchSync:");
        stringBuffer.append(this.f59890n);
        stringBuffer.append("\r\nIsContactSync:");
        stringBuffer.append(this.f59891o);
        stringBuffer.append("\r\nNetworkType:");
        stringBuffer.append(this.f59892p);
        stringBuffer.append("\r\nHasDownloadCode:");
        stringBuffer.append(this.f59893q);
        stringBuffer.append("\r\nIsFirstDownload:0\r\nLaunchType:0\r\nisPreload:");
        stringBuffer.append(this.f59894r);
        stringBuffer.append("\r\nNonUICostTimeMs:");
        stringBuffer.append(this.f59895s);
        stringBuffer.append("\r\ninitProcess:");
        stringBuffer.append(this.f59896t);
        stringBuffer.append("\r\nlaunchReadyT:");
        stringBuffer.append(this.f59897u);
        stringBuffer.append("\r\npackageReadyT:");
        stringBuffer.append(this.f59898v);
        stringBuffer.append("\r\nUIReadyT:");
        stringBuffer.append(this.f59899w);
        stringBuffer.append("\r\nrequestType:");
        stringBuffer.append(this.f59900x);
        stringBuffer.append("\r\nisCheckJsApiInfoSync:");
        stringBuffer.append(this.f59901y);
        stringBuffer.append("\r\ncheckJsApiInfoReadyT:");
        stringBuffer.append(this.f59902z);
        stringBuffer.append("\r\nrunningState:");
        stringBuffer.append(this.A);
        stringBuffer.append("\r\nNetworkTypeStr:");
        stringBuffer.append(this.B);
        stringBuffer.append("\r\nisCheckAppidABTestInfoSync:");
        stringBuffer.append(this.C);
        stringBuffer.append("\r\ncheckAppidABTestInfoReadyT:");
        stringBuffer.append(this.D);
        stringBuffer.append("\r\nwebviewType:");
        stringBuffer.append(this.E);
        return stringBuffer.toString();
    }
}
