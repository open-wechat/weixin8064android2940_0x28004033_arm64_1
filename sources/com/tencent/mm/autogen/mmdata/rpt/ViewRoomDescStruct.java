package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class ViewRoomDescStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f58707e;

    /* renamed from: f, reason: collision with root package name */
    public long f58708f;

    /* renamed from: g, reason: collision with root package name */
    public long f58709g;

    /* renamed from: h, reason: collision with root package name */
    public long f58710h;

    /* renamed from: j, reason: collision with root package name */
    public long f58712j;

    /* renamed from: d, reason: collision with root package name */
    public String f58706d = "";

    /* renamed from: i, reason: collision with root package name */
    public String f58711i = "";

    @Override // ql3.a
    public int g() {
        return 22600;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58706d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58707e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58708f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58709g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58710h);
        stringBuffer.append(",");
        stringBuffer.append(this.f58711i);
        stringBuffer.append(",");
        stringBuffer.append(this.f58712j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ChatName:");
        stringBuffer.append(this.f58706d);
        stringBuffer.append("\r\nRole:");
        stringBuffer.append(this.f58707e);
        stringBuffer.append("\r\nMemberCount:");
        stringBuffer.append(this.f58708f);
        stringBuffer.append("\r\nisMuteRoom:");
        stringBuffer.append(this.f58709g);
        stringBuffer.append("\r\nscene:");
        stringBuffer.append(this.f58710h);
        stringBuffer.append("\r\nNoticeId:");
        stringBuffer.append(this.f58711i);
        stringBuffer.append("\r\nNoticeType:");
        stringBuffer.append(this.f58712j);
        return stringBuffer.toString();
    }
}
