package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class SnsFeedOwnerDeleteCommentReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f57648d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f57649e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f57650f = "";

    /* renamed from: g, reason: collision with root package name */
    public int f57651g;

    /* renamed from: h, reason: collision with root package name */
    public long f57652h;

    /* renamed from: i, reason: collision with root package name */
    public long f57653i;

    /* renamed from: j, reason: collision with root package name */
    public int f57654j;

    @Override // ql3.a
    public int g() {
        return 20565;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57648d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57649e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57650f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57651g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57652h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57653i);
        stringBuffer.append(",");
        stringBuffer.append(this.f57654j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("PublishId:");
        stringBuffer.append(this.f57648d);
        stringBuffer.append("\r\nFriendUsername:");
        stringBuffer.append(this.f57649e);
        stringBuffer.append("\r\nCommentId:");
        stringBuffer.append(this.f57650f);
        stringBuffer.append("\r\nCommentType:");
        stringBuffer.append(this.f57651g);
        stringBuffer.append("\r\nCurrentLikeCount:");
        stringBuffer.append(this.f57652h);
        stringBuffer.append("\r\nCurrentCommentCount:");
        stringBuffer.append(this.f57653i);
        stringBuffer.append("\r\nOpResult:");
        stringBuffer.append(this.f57654j);
        return stringBuffer.toString();
    }
}
