package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class LiveEntranceShowStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f55751d;

    /* renamed from: e, reason: collision with root package name */
    public String f55752e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f55753f;

    /* renamed from: g, reason: collision with root package name */
    public long f55754g;

    @Override // ql3.a
    public int g() {
        return 19887;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55751d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55752e);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f55753f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55754g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("scene:");
        stringBuffer.append(this.f55751d);
        stringBuffer.append("\r\nroomid:");
        stringBuffer.append(this.f55752e);
        stringBuffer.append("\r\nreddot:0\r\nroomRole:");
        stringBuffer.append(this.f55753f);
        stringBuffer.append("\r\nPanelPage:");
        stringBuffer.append(this.f55754g);
        return stringBuffer.toString();
    }
}
