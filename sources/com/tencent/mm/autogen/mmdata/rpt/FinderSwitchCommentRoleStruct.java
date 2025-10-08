package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes2.dex */
public final class FinderSwitchCommentRoleStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f55043d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f55044e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f55045f;

    /* renamed from: g, reason: collision with root package name */
    public long f55046g;

    /* renamed from: h, reason: collision with root package name */
    public long f55047h;

    /* renamed from: i, reason: collision with root package name */
    public long f55048i;

    /* renamed from: j, reason: collision with root package name */
    public long f55049j;

    @Override // ql3.a
    public int g() {
        return 19387;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55043d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55044e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55045f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55046g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55047h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55048i);
        stringBuffer.append(",");
        stringBuffer.append(this.f55049j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("sessionid:");
        stringBuffer.append(this.f55043d);
        stringBuffer.append("\r\nfeedid:");
        stringBuffer.append(this.f55044e);
        stringBuffer.append("\r\nscene:");
        stringBuffer.append(this.f55045f);
        stringBuffer.append("\r\nFeedLikeCount:");
        stringBuffer.append(this.f55046g);
        stringBuffer.append("\r\nFeedCommentCount:");
        stringBuffer.append(this.f55047h);
        stringBuffer.append("\r\nFeedFriLikeCount:");
        stringBuffer.append(this.f55048i);
        stringBuffer.append("\r\nRoleBeforeSwitch:");
        stringBuffer.append(this.f55049j);
        return stringBuffer.toString();
    }
}
