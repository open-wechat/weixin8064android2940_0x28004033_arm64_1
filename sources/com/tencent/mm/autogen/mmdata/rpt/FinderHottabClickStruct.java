package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class FinderHottabClickStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f54113d;

    /* renamed from: e, reason: collision with root package name */
    public String f54114e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f54115f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f54116g = "";

    /* renamed from: h, reason: collision with root package name */
    public long f54117h;

    /* renamed from: i, reason: collision with root package name */
    public long f54118i;

    /* renamed from: j, reason: collision with root package name */
    public long f54119j;

    /* renamed from: k, reason: collision with root package name */
    public long f54120k;

    /* renamed from: l, reason: collision with root package name */
    public long f54121l;

    @Override // ql3.a
    public int g() {
        return 19998;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54113d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54114e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54115f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54116g);
        stringBuffer.append(",");
        stringBuffer.append(this.f54117h);
        stringBuffer.append(",");
        stringBuffer.append(this.f54118i);
        stringBuffer.append(",");
        stringBuffer.append(this.f54119j);
        stringBuffer.append(",");
        stringBuffer.append(this.f54120k);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f54121l);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Scene:");
        stringBuffer.append(this.f54113d);
        stringBuffer.append("\r\nSessionid:");
        stringBuffer.append(this.f54114e);
        stringBuffer.append("\r\nContextid:");
        stringBuffer.append(this.f54115f);
        stringBuffer.append("\r\nClickTabContextid:");
        stringBuffer.append(this.f54116g);
        stringBuffer.append("\r\naction:");
        stringBuffer.append(this.f54117h);
        stringBuffer.append("\r\nactionTimeStamp:");
        stringBuffer.append(this.f54118i);
        stringBuffer.append("\r\nmessageType:");
        stringBuffer.append(this.f54119j);
        stringBuffer.append("\r\nfeedIndex:");
        stringBuffer.append(this.f54120k);
        stringBuffer.append("\r\nisfloat:0\r\ninnerVersion:");
        stringBuffer.append(this.f54121l);
        return stringBuffer.toString();
    }
}
