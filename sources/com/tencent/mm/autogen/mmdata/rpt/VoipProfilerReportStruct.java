package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes13.dex */
public final class VoipProfilerReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f58880d;

    /* renamed from: e, reason: collision with root package name */
    public int f58881e;

    /* renamed from: f, reason: collision with root package name */
    public int f58882f;

    /* renamed from: g, reason: collision with root package name */
    public int f58883g;

    /* renamed from: h, reason: collision with root package name */
    public int f58884h;

    /* renamed from: i, reason: collision with root package name */
    public int f58885i;

    /* renamed from: j, reason: collision with root package name */
    public int f58886j;

    /* renamed from: k, reason: collision with root package name */
    public int f58887k;

    /* renamed from: l, reason: collision with root package name */
    public int f58888l;

    /* renamed from: m, reason: collision with root package name */
    public int f58889m;

    /* renamed from: n, reason: collision with root package name */
    public int f58890n;

    /* renamed from: o, reason: collision with root package name */
    public int f58891o;

    /* renamed from: p, reason: collision with root package name */
    public int f58892p;

    /* renamed from: q, reason: collision with root package name */
    public int f58893q;

    /* renamed from: r, reason: collision with root package name */
    public int f58894r;

    /* renamed from: s, reason: collision with root package name */
    public int f58895s;

    /* renamed from: t, reason: collision with root package name */
    public int f58896t;

    /* renamed from: u, reason: collision with root package name */
    public int f58897u;

    /* renamed from: v, reason: collision with root package name */
    public int f58898v;

    /* renamed from: w, reason: collision with root package name */
    public int f58899w;

    /* renamed from: x, reason: collision with root package name */
    public int f58900x;

    /* renamed from: y, reason: collision with root package name */
    public String f58901y = "";

    /* renamed from: z, reason: collision with root package name */
    public String f58902z = "";
    public String A = "";
    public String B = "";

    @Override // ql3.a
    public int g() {
        return 25088;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58880d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58881e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58882f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58883g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58884h);
        stringBuffer.append(",");
        stringBuffer.append(this.f58885i);
        stringBuffer.append(",");
        stringBuffer.append(this.f58886j);
        stringBuffer.append(",");
        stringBuffer.append(this.f58887k);
        stringBuffer.append(",");
        stringBuffer.append(this.f58888l);
        stringBuffer.append(",");
        stringBuffer.append(this.f58889m);
        stringBuffer.append(",");
        stringBuffer.append(this.f58890n);
        stringBuffer.append(",");
        stringBuffer.append(this.f58891o);
        stringBuffer.append(",");
        stringBuffer.append(this.f58892p);
        stringBuffer.append(",");
        stringBuffer.append(this.f58893q);
        stringBuffer.append(",");
        stringBuffer.append(this.f58894r);
        stringBuffer.append(",");
        stringBuffer.append(this.f58895s);
        stringBuffer.append(",");
        stringBuffer.append(this.f58896t);
        stringBuffer.append(",");
        stringBuffer.append(this.f58897u);
        stringBuffer.append(",");
        stringBuffer.append(this.f58898v);
        stringBuffer.append(",");
        stringBuffer.append(this.f58899w);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f58900x);
        stringBuffer.append(",0,0,0,0,0,");
        stringBuffer.append(this.f58901y);
        stringBuffer.append(",");
        stringBuffer.append(this.f58902z);
        stringBuffer.append(",");
        stringBuffer.append(this.A);
        stringBuffer.append(",");
        stringBuffer.append(this.B);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("TotalTime:");
        stringBuffer.append(this.f58880d);
        stringBuffer.append("\r\nRating:");
        stringBuffer.append(this.f58881e);
        stringBuffer.append("\r\nEncodeFpsMax:");
        stringBuffer.append(this.f58882f);
        stringBuffer.append("\r\nEncodeFpsMin:");
        stringBuffer.append(this.f58883g);
        stringBuffer.append("\r\nEncodeLackFrameTimes:");
        stringBuffer.append(this.f58884h);
        stringBuffer.append("\r\nEncodeAvgFps:");
        stringBuffer.append(this.f58885i);
        stringBuffer.append("\r\nLocalRenderFpsMax:");
        stringBuffer.append(this.f58886j);
        stringBuffer.append("\r\nLocalRenderFpsMin:");
        stringBuffer.append(this.f58887k);
        stringBuffer.append("\r\nLocalRenderLackFrameTimes:");
        stringBuffer.append(this.f58888l);
        stringBuffer.append("\r\nLocalRenderAvgFps:");
        stringBuffer.append(this.f58889m);
        stringBuffer.append("\r\nRemoteRenderFpsMax:");
        stringBuffer.append(this.f58890n);
        stringBuffer.append("\r\nRemoteRenderFpsMin:");
        stringBuffer.append(this.f58891o);
        stringBuffer.append("\r\nRemoteRenderFpsAvf:");
        stringBuffer.append(this.f58892p);
        stringBuffer.append("\r\nRemoteRenderLackFrameTimes:");
        stringBuffer.append(this.f58893q);
        stringBuffer.append("\r\nEncodeFirstFrameCost:");
        stringBuffer.append(this.f58894r);
        stringBuffer.append("\r\nLocalRenderFirstFrameCost:");
        stringBuffer.append(this.f58895s);
        stringBuffer.append("\r\nRemoteRenderFirstFrameCost:");
        stringBuffer.append(this.f58896t);
        stringBuffer.append("\r\nGphiaMemoryGL:");
        stringBuffer.append(this.f58897u);
        stringBuffer.append("\r\nGphiaMemoryEGL:");
        stringBuffer.append(this.f58898v);
        stringBuffer.append("\r\nGphiaMemoryGFX:");
        stringBuffer.append(this.f58899w);
        stringBuffer.append("\r\nBatteryTemprateRaise:0\r\nCPULoad:");
        stringBuffer.append(this.f58900x);
        stringBuffer.append("\r\nBatteryTemprateInit:0\r\nBatteryTemprateMaxTick:0\r\nBatteryTemprateRaiseAvg:0\r\nBatteryTemprateRaiseMax:0\r\nBatteryTemprateRaiseMaxTick:0\r\nPhoneTemprateInfo:");
        stringBuffer.append(this.f58901y);
        stringBuffer.append("\r\nCpuLoadInfo:");
        stringBuffer.append(this.f58902z);
        stringBuffer.append("\r\nCpuTemprateInfo:");
        stringBuffer.append(this.A);
        stringBuffer.append("\r\nBatteryTemprateInfo:");
        stringBuffer.append(this.B);
        return stringBuffer.toString();
    }
}
