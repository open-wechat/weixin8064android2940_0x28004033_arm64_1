package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes13.dex */
public final class FTSSeachSimilarImgActionReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f53368d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f53369e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f53370f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f53371g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f53372h = "";

    /* renamed from: i, reason: collision with root package name */
    public long f53373i;

    @Override // ql3.a
    public int g() {
        return 22411;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53368d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53369e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53370f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53371g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53372h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53373i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ActionType:");
        stringBuffer.append(this.f53368d);
        stringBuffer.append("\r\nSessionId:");
        stringBuffer.append(this.f53369e);
        stringBuffer.append("\r\nSearchId:");
        stringBuffer.append(this.f53370f);
        stringBuffer.append("\r\nDocId:");
        stringBuffer.append(this.f53371g);
        stringBuffer.append("\r\nPicMD5:");
        stringBuffer.append(this.f53372h);
        stringBuffer.append("\r\nItemType:");
        stringBuffer.append(this.f53373i);
        return stringBuffer.toString();
    }
}
