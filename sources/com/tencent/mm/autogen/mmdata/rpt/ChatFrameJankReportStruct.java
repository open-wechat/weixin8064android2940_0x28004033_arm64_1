package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class ChatFrameJankReportStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f52886e;

    /* renamed from: f, reason: collision with root package name */
    public long f52887f;

    /* renamed from: g, reason: collision with root package name */
    public long f52888g;

    /* renamed from: h, reason: collision with root package name */
    public long f52889h;

    /* renamed from: i, reason: collision with root package name */
    public int f52890i;

    /* renamed from: j, reason: collision with root package name */
    public int f52891j;

    /* renamed from: k, reason: collision with root package name */
    public int f52892k;

    /* renamed from: l, reason: collision with root package name */
    public long f52893l;

    /* renamed from: m, reason: collision with root package name */
    public long f52894m;

    /* renamed from: p, reason: collision with root package name */
    public long f52897p;

    /* renamed from: q, reason: collision with root package name */
    public long f52898q;

    /* renamed from: r, reason: collision with root package name */
    public long f52899r;

    /* renamed from: s, reason: collision with root package name */
    public long f52900s;

    /* renamed from: t, reason: collision with root package name */
    public long f52901t;

    /* renamed from: u, reason: collision with root package name */
    public long f52902u;

    /* renamed from: d, reason: collision with root package name */
    public String f52885d = "";

    /* renamed from: n, reason: collision with root package name */
    public String f52895n = "";

    /* renamed from: o, reason: collision with root package name */
    public String f52896o = "";

    @Override // ql3.a
    public int g() {
        return 30470;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52885d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52886e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52887f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52888g);
        stringBuffer.append(",");
        stringBuffer.append(this.f52889h);
        stringBuffer.append(",");
        stringBuffer.append(this.f52890i);
        stringBuffer.append(",");
        stringBuffer.append(this.f52891j);
        stringBuffer.append(",");
        stringBuffer.append(this.f52892k);
        stringBuffer.append(",");
        stringBuffer.append(this.f52893l);
        stringBuffer.append(",");
        stringBuffer.append(this.f52894m);
        stringBuffer.append(",");
        stringBuffer.append(this.f52895n);
        stringBuffer.append(",");
        stringBuffer.append(this.f52896o);
        stringBuffer.append(",");
        stringBuffer.append(this.f52897p);
        stringBuffer.append(",");
        stringBuffer.append(this.f52898q);
        stringBuffer.append(",");
        stringBuffer.append(this.f52899r);
        stringBuffer.append(",");
        stringBuffer.append(this.f52900s);
        stringBuffer.append(",");
        stringBuffer.append(this.f52901t);
        stringBuffer.append(",");
        stringBuffer.append(this.f52902u);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessionId:");
        stringBuffer.append(this.f52885d);
        stringBuffer.append("\r\nFrameStartNanos:");
        stringBuffer.append(this.f52886e);
        stringBuffer.append("\r\nFrameDurationUiNanos:");
        stringBuffer.append(this.f52887f);
        stringBuffer.append("\r\nFrameDurationCpuNanos:");
        stringBuffer.append(this.f52888g);
        stringBuffer.append("\r\nFrameOverrunNanos:");
        stringBuffer.append(this.f52889h);
        stringBuffer.append("\r\nDeviceLevel1:");
        stringBuffer.append(this.f52890i);
        stringBuffer.append("\r\nDeviceLevel2:");
        stringBuffer.append(this.f52891j);
        stringBuffer.append("\r\nFullFps:");
        stringBuffer.append(this.f52892k);
        stringBuffer.append("\r\nIntVal1:");
        stringBuffer.append(this.f52893l);
        stringBuffer.append("\r\nIntVal2:");
        stringBuffer.append(this.f52894m);
        stringBuffer.append("\r\nStringVal1:");
        stringBuffer.append(this.f52895n);
        stringBuffer.append("\r\nStringVal2:");
        stringBuffer.append(this.f52896o);
        stringBuffer.append("\r\nAnimationDur:");
        stringBuffer.append(this.f52897p);
        stringBuffer.append("\r\nLayoutMeasureDur:");
        stringBuffer.append(this.f52898q);
        stringBuffer.append("\r\nDrawDur:");
        stringBuffer.append(this.f52899r);
        stringBuffer.append("\r\nSyncDur:");
        stringBuffer.append(this.f52900s);
        stringBuffer.append("\r\nCommandIssueDur:");
        stringBuffer.append(this.f52901t);
        stringBuffer.append("\r\nSwapBuffersDur:");
        stringBuffer.append(this.f52902u);
        return stringBuffer.toString();
    }
}
