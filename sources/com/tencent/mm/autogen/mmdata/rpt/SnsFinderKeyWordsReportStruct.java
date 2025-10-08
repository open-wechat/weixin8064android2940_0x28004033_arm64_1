package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes15.dex */
public final class SnsFinderKeyWordsReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f57655d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f57656e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f57657f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f57658g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f57659h = "";

    /* renamed from: i, reason: collision with root package name */
    public int f57660i = 1;

    /* renamed from: j, reason: collision with root package name */
    public int f57661j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f57662k = 0;

    /* renamed from: l, reason: collision with root package name */
    public long f57663l = 0;

    /* renamed from: m, reason: collision with root package name */
    public long f57664m = 0;

    @Override // ql3.a
    public int g() {
        return 23569;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57655d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57656e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57657f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57658g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57659h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57660i);
        stringBuffer.append(",");
        stringBuffer.append(this.f57661j);
        stringBuffer.append(",");
        stringBuffer.append(this.f57662k);
        stringBuffer.append(",");
        stringBuffer.append(this.f57663l);
        stringBuffer.append(",");
        stringBuffer.append(this.f57664m);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessionID:");
        stringBuffer.append(this.f57655d);
        stringBuffer.append("\r\nFeedID:");
        stringBuffer.append(this.f57656e);
        stringBuffer.append("\r\nFeedUin:");
        stringBuffer.append(this.f57657f);
        stringBuffer.append("\r\nCreatedCommentID:");
        stringBuffer.append(this.f57658g);
        stringBuffer.append("\r\nHotWord:");
        stringBuffer.append(this.f57659h);
        stringBuffer.append("\r\nHotWordCnt:");
        stringBuffer.append(this.f57660i);
        stringBuffer.append("\r\nHotWordNo:");
        stringBuffer.append(this.f57661j);
        stringBuffer.append("\r\nActionType:");
        stringBuffer.append(this.f57662k);
        stringBuffer.append("\r\nFeedAuthorType:");
        stringBuffer.append(this.f57663l);
        stringBuffer.append("\r\nTagSource:");
        stringBuffer.append(this.f57664m);
        return stringBuffer.toString();
    }
}
