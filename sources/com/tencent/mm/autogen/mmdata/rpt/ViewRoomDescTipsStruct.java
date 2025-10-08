package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class ViewRoomDescTipsStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f58714e;

    /* renamed from: f, reason: collision with root package name */
    public long f58715f;

    /* renamed from: g, reason: collision with root package name */
    public long f58716g;

    /* renamed from: d, reason: collision with root package name */
    public String f58713d = "";

    /* renamed from: h, reason: collision with root package name */
    public String f58717h = "";

    @Override // ql3.a
    public int g() {
        return 22613;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58713d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58714e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58715f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58716g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58717h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ChatName:");
        stringBuffer.append(this.f58713d);
        stringBuffer.append("\r\nRole:");
        stringBuffer.append(this.f58714e);
        stringBuffer.append("\r\nMemberCount:");
        stringBuffer.append(this.f58715f);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f58716g);
        stringBuffer.append("\r\nNoticeId:");
        stringBuffer.append(this.f58717h);
        return stringBuffer.toString();
    }

    public ViewRoomDescTipsStruct p(String str) {
        this.f58713d = b("ChatName", str, true);
        return this;
    }

    public ViewRoomDescTipsStruct q(String str) {
        this.f58717h = b("NoticeId", str, true);
        return this;
    }
}
