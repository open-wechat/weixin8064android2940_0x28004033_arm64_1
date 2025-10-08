package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class ExptAppReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f53353d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f53354e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f53355f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f53356g;

    @Override // ql3.a
    public int g() {
        return 19988;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53353d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53354e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53355f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53356g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ExptAppId:");
        stringBuffer.append(this.f53353d);
        stringBuffer.append("\r\nExptSeq:");
        stringBuffer.append(this.f53354e);
        stringBuffer.append("\r\nActionType:");
        stringBuffer.append(this.f53355f);
        stringBuffer.append("\r\nUseFlag:");
        stringBuffer.append(this.f53356g);
        return stringBuffer.toString();
    }
}
