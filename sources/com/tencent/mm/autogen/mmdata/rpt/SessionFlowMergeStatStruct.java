package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class SessionFlowMergeStatStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f57350d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f57351e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f57352f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f57353g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f57354h = 0;

    /* renamed from: i, reason: collision with root package name */
    public String f57355i = "";

    @Override // ql3.a
    public int g() {
        return 16976;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57350d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57351e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57352f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57353g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57354h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57355i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("PId:");
        stringBuffer.append(this.f57350d);
        stringBuffer.append("\r\nPName:");
        stringBuffer.append(this.f57351e);
        stringBuffer.append("\r\nSeq:");
        stringBuffer.append(this.f57352f);
        stringBuffer.append("\r\nSubSeq:");
        stringBuffer.append(this.f57353g);
        stringBuffer.append("\r\nSubSeqSum:");
        stringBuffer.append(this.f57354h);
        stringBuffer.append("\r\nDataContent:");
        stringBuffer.append(this.f57355i);
        return stringBuffer.toString();
    }
}
