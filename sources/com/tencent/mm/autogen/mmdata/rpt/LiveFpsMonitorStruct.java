package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class LiveFpsMonitorStruct extends a {
    public long A;

    /* renamed from: d, reason: collision with root package name */
    public long f55757d;

    /* renamed from: g, reason: collision with root package name */
    public long f55760g;

    /* renamed from: h, reason: collision with root package name */
    public long f55761h;

    /* renamed from: i, reason: collision with root package name */
    public long f55762i;

    /* renamed from: l, reason: collision with root package name */
    public long f55765l;

    /* renamed from: m, reason: collision with root package name */
    public long f55766m;

    /* renamed from: n, reason: collision with root package name */
    public long f55767n;

    /* renamed from: o, reason: collision with root package name */
    public long f55768o;

    /* renamed from: p, reason: collision with root package name */
    public long f55769p;

    /* renamed from: q, reason: collision with root package name */
    public long f55770q;

    /* renamed from: r, reason: collision with root package name */
    public long f55771r;

    /* renamed from: s, reason: collision with root package name */
    public long f55772s;

    /* renamed from: t, reason: collision with root package name */
    public long f55773t;

    /* renamed from: u, reason: collision with root package name */
    public long f55774u;

    /* renamed from: v, reason: collision with root package name */
    public long f55775v;

    /* renamed from: w, reason: collision with root package name */
    public long f55776w;

    /* renamed from: x, reason: collision with root package name */
    public long f55777x;

    /* renamed from: y, reason: collision with root package name */
    public long f55778y;

    /* renamed from: z, reason: collision with root package name */
    public long f55779z;

    /* renamed from: e, reason: collision with root package name */
    public String f55758e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f55759f = "";

    /* renamed from: j, reason: collision with root package name */
    public String f55763j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f55764k = "";

    @Override // ql3.a
    public int g() {
        return 32406;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55757d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55758e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55759f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55760g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55761h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55762i);
        stringBuffer.append(",");
        stringBuffer.append(this.f55763j);
        stringBuffer.append(",");
        stringBuffer.append(this.f55764k);
        stringBuffer.append(",");
        stringBuffer.append(this.f55765l);
        stringBuffer.append(",");
        stringBuffer.append(this.f55766m);
        stringBuffer.append(",");
        stringBuffer.append(this.f55767n);
        stringBuffer.append(",");
        stringBuffer.append(this.f55768o);
        stringBuffer.append(",");
        stringBuffer.append(this.f55769p);
        stringBuffer.append(",");
        stringBuffer.append(this.f55770q);
        stringBuffer.append(",");
        stringBuffer.append(this.f55771r);
        stringBuffer.append(",");
        stringBuffer.append(this.f55772s);
        stringBuffer.append(",");
        stringBuffer.append(this.f55773t);
        stringBuffer.append(",");
        stringBuffer.append(this.f55774u);
        stringBuffer.append(",");
        stringBuffer.append(this.f55775v);
        stringBuffer.append(",");
        stringBuffer.append(this.f55776w);
        stringBuffer.append(",");
        stringBuffer.append(this.f55777x);
        stringBuffer.append(",");
        stringBuffer.append(this.f55778y);
        stringBuffer.append(",");
        stringBuffer.append(this.f55779z);
        stringBuffer.append(",");
        stringBuffer.append(this.A);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("InnerVersion:");
        stringBuffer.append(this.f55757d);
        stringBuffer.append("\r\nscene:");
        stringBuffer.append(this.f55758e);
        stringBuffer.append("\r\ncommentScene:");
        stringBuffer.append(this.f55759f);
        stringBuffer.append("\r\naverageFps:");
        stringBuffer.append(this.f55760g);
        stringBuffer.append("\r\nlimitFps:");
        stringBuffer.append(this.f55761h);
        stringBuffer.append("\r\noriginFps:");
        stringBuffer.append(this.f55762i);
        stringBuffer.append("\r\nfeedId:");
        stringBuffer.append(this.f55763j);
        stringBuffer.append("\r\nliveId:");
        stringBuffer.append(this.f55764k);
        stringBuffer.append("\r\ntotalFrameCount:");
        stringBuffer.append(this.f55765l);
        stringBuffer.append("\r\ntotalRefreshDurationMs:");
        stringBuffer.append(this.f55766m);
        stringBuffer.append("\r\nstayDurationMs:");
        stringBuffer.append(this.f55767n);
        stringBuffer.append("\r\ndropCntSum:");
        stringBuffer.append(this.f55768o);
        stringBuffer.append("\r\ndropFrameSum:");
        stringBuffer.append(this.f55769p);
        stringBuffer.append("\r\nmaxRefreshRate:");
        stringBuffer.append(this.f55770q);
        stringBuffer.append("\r\nminRefreshRate:");
        stringBuffer.append(this.f55771r);
        stringBuffer.append("\r\ndropScore:");
        stringBuffer.append(this.f55772s);
        stringBuffer.append("\r\nfrozenDropCnt:");
        stringBuffer.append(this.f55773t);
        stringBuffer.append("\r\nheightDropCnt:");
        stringBuffer.append(this.f55774u);
        stringBuffer.append("\r\nmiddleDropCnt:");
        stringBuffer.append(this.f55775v);
        stringBuffer.append("\r\nnormalDropCnt:");
        stringBuffer.append(this.f55776w);
        stringBuffer.append("\r\nbestDropCnt:");
        stringBuffer.append(this.f55777x);
        stringBuffer.append("\r\nbatteryPercentage:");
        stringBuffer.append(this.f55778y);
        stringBuffer.append("\r\nisPowerSaveMode:");
        stringBuffer.append(this.f55779z);
        stringBuffer.append("\r\nisLowBattery:");
        stringBuffer.append(this.A);
        return stringBuffer.toString();
    }
}
