package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes13.dex */
public final class LiveRoomPlayStatusStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f55826d;

    /* renamed from: e, reason: collision with root package name */
    public long f55827e;

    /* renamed from: f, reason: collision with root package name */
    public long f55828f;

    /* renamed from: g, reason: collision with root package name */
    public long f55829g;

    /* renamed from: h, reason: collision with root package name */
    public String f55830h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f55831i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f55832j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f55833k = "";

    @Override // ql3.a
    public int g() {
        return 30110;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55826d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55827e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55828f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55829g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55830h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55831i);
        stringBuffer.append(",");
        stringBuffer.append(this.f55832j);
        stringBuffer.append(",");
        stringBuffer.append(this.f55833k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("reportTime:");
        stringBuffer.append(this.f55826d);
        stringBuffer.append("\r\nplayStatus:");
        stringBuffer.append(this.f55827e);
        stringBuffer.append("\r\nplayTime:");
        stringBuffer.append(this.f55828f);
        stringBuffer.append("\r\nliveScene:");
        stringBuffer.append(this.f55829g);
        stringBuffer.append("\r\nstreamId:");
        stringBuffer.append(this.f55830h);
        stringBuffer.append("\r\nliveid:");
        stringBuffer.append(this.f55831i);
        stringBuffer.append("\r\nanchorNickname:");
        stringBuffer.append(this.f55832j);
        stringBuffer.append("\r\nplayUrl:");
        stringBuffer.append(this.f55833k);
        return stringBuffer.toString();
    }
}
