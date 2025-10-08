package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes13.dex */
public final class VoipEncoderReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f58810d;

    /* renamed from: e, reason: collision with root package name */
    public int f58811e;

    /* renamed from: f, reason: collision with root package name */
    public int f58812f;

    /* renamed from: g, reason: collision with root package name */
    public int f58813g;

    /* renamed from: h, reason: collision with root package name */
    public int f58814h;

    /* renamed from: i, reason: collision with root package name */
    public int f58815i;

    /* renamed from: j, reason: collision with root package name */
    public int f58816j;

    /* renamed from: k, reason: collision with root package name */
    public int f58817k;

    /* renamed from: l, reason: collision with root package name */
    public int f58818l;

    /* renamed from: m, reason: collision with root package name */
    public int f58819m;

    /* renamed from: n, reason: collision with root package name */
    public int f58820n;

    /* renamed from: o, reason: collision with root package name */
    public int f58821o;

    /* renamed from: p, reason: collision with root package name */
    public int f58822p;

    /* renamed from: q, reason: collision with root package name */
    public int f58823q;

    /* renamed from: r, reason: collision with root package name */
    public int f58824r;

    /* renamed from: s, reason: collision with root package name */
    public int f58825s;

    /* renamed from: t, reason: collision with root package name */
    public int f58826t;

    /* renamed from: u, reason: collision with root package name */
    public int f58827u;

    /* renamed from: v, reason: collision with root package name */
    public int f58828v;

    /* renamed from: w, reason: collision with root package name */
    public int f58829w;

    /* renamed from: x, reason: collision with root package name */
    public String f58830x = "";

    /* renamed from: y, reason: collision with root package name */
    public String f58831y = "";

    @Override // ql3.a
    public int g() {
        return 25072;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58810d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58811e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58812f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58813g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58814h);
        stringBuffer.append(",");
        stringBuffer.append(this.f58815i);
        stringBuffer.append(",");
        stringBuffer.append(this.f58816j);
        stringBuffer.append(",");
        stringBuffer.append(this.f58817k);
        stringBuffer.append(",");
        stringBuffer.append(this.f58818l);
        stringBuffer.append(",");
        stringBuffer.append(this.f58819m);
        stringBuffer.append(",");
        stringBuffer.append(this.f58820n);
        stringBuffer.append(",");
        stringBuffer.append(this.f58821o);
        stringBuffer.append(",");
        stringBuffer.append(this.f58822p);
        stringBuffer.append(",");
        stringBuffer.append(this.f58823q);
        stringBuffer.append(",");
        stringBuffer.append(this.f58824r);
        stringBuffer.append(",");
        stringBuffer.append(this.f58825s);
        stringBuffer.append(",");
        stringBuffer.append(this.f58826t);
        stringBuffer.append(",");
        stringBuffer.append(this.f58827u);
        stringBuffer.append(",");
        stringBuffer.append(this.f58828v);
        stringBuffer.append(",");
        stringBuffer.append(this.f58829w);
        stringBuffer.append(",");
        stringBuffer.append(this.f58830x);
        stringBuffer.append(",");
        stringBuffer.append(this.f58831y);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Rating:");
        stringBuffer.append(this.f58810d);
        stringBuffer.append("\r\nEncode320PTotalTime:");
        stringBuffer.append(this.f58811e);
        stringBuffer.append("\r\nEncode320PTimes:");
        stringBuffer.append(this.f58812f);
        stringBuffer.append("\r\nEncode480PTotalTime:");
        stringBuffer.append(this.f58813g);
        stringBuffer.append("\r\nEncode480PTimes:");
        stringBuffer.append(this.f58814h);
        stringBuffer.append("\r\nEncode640PTotalTime:");
        stringBuffer.append(this.f58815i);
        stringBuffer.append("\r\nEncode640Times:");
        stringBuffer.append(this.f58816j);
        stringBuffer.append("\r\nEncode720PTotalTime:");
        stringBuffer.append(this.f58817k);
        stringBuffer.append("\r\nEncode720PTimes:");
        stringBuffer.append(this.f58818l);
        stringBuffer.append("\r\nEncode1080PTotalTime:");
        stringBuffer.append(this.f58819m);
        stringBuffer.append("\r\nEncode1080PTimes:");
        stringBuffer.append(this.f58820n);
        stringBuffer.append("\r\nSoftEncodeTotalTime:");
        stringBuffer.append(this.f58821o);
        stringBuffer.append("\r\nHardEncodeTotalTime:");
        stringBuffer.append(this.f58822p);
        stringBuffer.append("\r\nSoftEncodeTimes:");
        stringBuffer.append(this.f58823q);
        stringBuffer.append("\r\nHardEncodeTimes:");
        stringBuffer.append(this.f58824r);
        stringBuffer.append("\r\nSoftEncodeBadFrameTimes:");
        stringBuffer.append(this.f58825s);
        stringBuffer.append("\r\nHardEncodeBadFrameTimes:");
        stringBuffer.append(this.f58826t);
        stringBuffer.append("\r\nNoFrameEncodeTotalTime:");
        stringBuffer.append(this.f58827u);
        stringBuffer.append("\r\nNoFrameEncodeTimes:");
        stringBuffer.append(this.f58828v);
        stringBuffer.append("\r\ntotalTime:");
        stringBuffer.append(this.f58829w);
        stringBuffer.append("\r\nencodeBitrate:");
        stringBuffer.append(this.f58830x);
        stringBuffer.append("\r\nencodeFrameRate:");
        stringBuffer.append(this.f58831y);
        return stringBuffer.toString();
    }
}
