package com.tencent.mm.autogen.mmdata.rpt;

import fl.d0;
import ql3.a;

/* loaded from: classes8.dex */
public final class WeAppQualityRuntimeStruct extends a {

    /* renamed from: g, reason: collision with root package name */
    public d0 f59753g;

    /* renamed from: d, reason: collision with root package name */
    public String f59750d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f59751e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f59752f = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f59754h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f59755i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f59756j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f59757k = 0;

    /* renamed from: l, reason: collision with root package name */
    public long f59758l = 0;

    /* renamed from: m, reason: collision with root package name */
    public long f59759m = 0;

    /* renamed from: n, reason: collision with root package name */
    public long f59760n = 0;

    /* renamed from: o, reason: collision with root package name */
    public long f59761o = 0;

    /* renamed from: p, reason: collision with root package name */
    public long f59762p = 0;

    /* renamed from: q, reason: collision with root package name */
    public long f59763q = 0;

    /* renamed from: r, reason: collision with root package name */
    public long f59764r = 0;

    /* renamed from: s, reason: collision with root package name */
    public long f59765s = 0;

    /* renamed from: t, reason: collision with root package name */
    public long f59766t = 0;

    /* renamed from: u, reason: collision with root package name */
    public long f59767u = 0;

    /* renamed from: v, reason: collision with root package name */
    public long f59768v = 0;

    /* renamed from: w, reason: collision with root package name */
    public long f59769w = 0;

    /* renamed from: x, reason: collision with root package name */
    public long f59770x = 0;

    /* renamed from: y, reason: collision with root package name */
    public long f59771y = 0;

    /* renamed from: z, reason: collision with root package name */
    public long f59772z = 0;
    public long A = 0;
    public long B = 0;
    public long C = 0;
    public long D = 0;
    public long E = 0;
    public long F = 0;
    public long G = 0;
    public long H = 0;
    public long I = 0;

    /* renamed from: J, reason: collision with root package name */
    public String f59749J = "";

    @Override // ql3.a
    public int g() {
        return 16023;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59750d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59751e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59752f);
        stringBuffer.append(",");
        d0 d0Var = this.f59753g;
        stringBuffer.append(d0Var != null ? d0Var.f230790d : -1);
        stringBuffer.append(",");
        stringBuffer.append(this.f59754h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59755i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59756j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59757k);
        stringBuffer.append(",");
        stringBuffer.append(this.f59758l);
        stringBuffer.append(",");
        stringBuffer.append(this.f59759m);
        stringBuffer.append(",");
        stringBuffer.append(this.f59760n);
        stringBuffer.append(",");
        stringBuffer.append(this.f59761o);
        stringBuffer.append(",");
        stringBuffer.append(this.f59762p);
        stringBuffer.append(",");
        stringBuffer.append(this.f59763q);
        stringBuffer.append(",");
        stringBuffer.append(this.f59764r);
        stringBuffer.append(",");
        stringBuffer.append(this.f59765s);
        stringBuffer.append(",");
        stringBuffer.append(this.f59766t);
        stringBuffer.append(",");
        stringBuffer.append(this.f59767u);
        stringBuffer.append(",");
        stringBuffer.append(this.f59768v);
        stringBuffer.append(",");
        stringBuffer.append(this.f59769w);
        stringBuffer.append(",");
        stringBuffer.append(this.f59770x);
        stringBuffer.append(",");
        stringBuffer.append(this.f59771y);
        stringBuffer.append(",");
        stringBuffer.append(this.f59772z);
        stringBuffer.append(",");
        stringBuffer.append(this.A);
        stringBuffer.append(",");
        stringBuffer.append(this.B);
        stringBuffer.append(",");
        stringBuffer.append(this.C);
        stringBuffer.append(",");
        stringBuffer.append(this.D);
        stringBuffer.append(",");
        stringBuffer.append(this.E);
        stringBuffer.append(",");
        stringBuffer.append(this.F);
        stringBuffer.append(",0,0,0,");
        stringBuffer.append(this.G);
        stringBuffer.append(",");
        stringBuffer.append(this.H);
        stringBuffer.append(",");
        stringBuffer.append(this.I);
        stringBuffer.append(",0,0,0,");
        stringBuffer.append(this.f59749J);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("InstanceId:");
        stringBuffer.append(this.f59750d);
        stringBuffer.append("\r\nAppId:");
        stringBuffer.append(this.f59751e);
        stringBuffer.append("\r\nAppVersion:");
        stringBuffer.append(this.f59752f);
        stringBuffer.append("\r\nAppState:");
        stringBuffer.append(this.f59753g);
        stringBuffer.append("\r\nAppType:");
        stringBuffer.append(this.f59754h);
        stringBuffer.append("\r\nCostTimeMs:");
        stringBuffer.append(this.f59755i);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f59756j);
        stringBuffer.append("\r\nStartTimeStampMs:");
        stringBuffer.append(this.f59757k);
        stringBuffer.append("\r\nEndTimeStampMs:");
        stringBuffer.append(this.f59758l);
        stringBuffer.append("\r\nfps:");
        stringBuffer.append(this.f59759m);
        stringBuffer.append("\r\nfpsVariance:");
        stringBuffer.append(this.f59760n);
        stringBuffer.append("\r\ncpu:");
        stringBuffer.append(this.f59761o);
        stringBuffer.append("\r\nmemory:");
        stringBuffer.append(this.f59762p);
        stringBuffer.append("\r\nmemoryDiff:");
        stringBuffer.append(this.f59763q);
        stringBuffer.append("\r\nandroidNativeMemory:");
        stringBuffer.append(this.f59764r);
        stringBuffer.append("\r\nandroidDalvikMemory:");
        stringBuffer.append(this.f59765s);
        stringBuffer.append("\r\nruntimeDuration:");
        stringBuffer.append(this.f59766t);
        stringBuffer.append("\r\nruntimeCount:");
        stringBuffer.append(this.f59767u);
        stringBuffer.append("\r\nmainCanvasType:");
        stringBuffer.append(this.f59768v);
        stringBuffer.append("\r\ntriangles:");
        stringBuffer.append(this.f59769w);
        stringBuffer.append("\r\ndrawcall:");
        stringBuffer.append(this.f59770x);
        stringBuffer.append("\r\nvertex:");
        stringBuffer.append(this.f59771y);
        stringBuffer.append("\r\nuseCommandBuffer:");
        stringBuffer.append(this.f59772z);
        stringBuffer.append("\r\nsceneId:");
        stringBuffer.append(this.A);
        stringBuffer.append("\r\nfpsEx:");
        stringBuffer.append(this.B);
        stringBuffer.append("\r\ngraphicsMemory:");
        stringBuffer.append(this.C);
        stringBuffer.append("\r\ncmdPool:");
        stringBuffer.append(this.D);
        stringBuffer.append("\r\nfpsLagCount:");
        stringBuffer.append(this.E);
        stringBuffer.append("\r\nfpsLowCount:");
        stringBuffer.append(this.F);
        stringBuffer.append("\r\nmemoryInFootprint:0\r\nmemoryDiffInFootprint:0\r\nmaxThreadCpu:0\r\njank:");
        stringBuffer.append(this.G);
        stringBuffer.append("\r\nbigjank:");
        stringBuffer.append(this.H);
        stringBuffer.append("\r\nstutter:");
        stringBuffer.append(this.I);
        stringBuffer.append("\r\nallJSFootprintMemory:0\r\nmainContextJSFootprintMemory:0\r\nisJITMode:0\r\nlibVersion:");
        stringBuffer.append(this.f59749J);
        return stringBuffer.toString();
    }
}
