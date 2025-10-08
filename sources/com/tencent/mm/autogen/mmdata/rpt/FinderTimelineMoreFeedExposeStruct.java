package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes2.dex */
public final class FinderTimelineMoreFeedExposeStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f55082d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f55083e;

    /* renamed from: f, reason: collision with root package name */
    public long f55084f;

    /* renamed from: g, reason: collision with root package name */
    public long f55085g;

    /* renamed from: h, reason: collision with root package name */
    public long f55086h;

    @Override // ql3.a
    public int g() {
        return 19251;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55082d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55083e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55084f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55085g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55086h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("sessionid:");
        stringBuffer.append(this.f55082d);
        stringBuffer.append("\r\nMessageType:");
        stringBuffer.append(this.f55083e);
        stringBuffer.append("\r\nActionType:");
        stringBuffer.append(this.f55084f);
        stringBuffer.append("\r\nIsFloat:");
        stringBuffer.append(this.f55085g);
        stringBuffer.append("\r\nCommentScene:");
        stringBuffer.append(this.f55086h);
        return stringBuffer.toString();
    }
}
