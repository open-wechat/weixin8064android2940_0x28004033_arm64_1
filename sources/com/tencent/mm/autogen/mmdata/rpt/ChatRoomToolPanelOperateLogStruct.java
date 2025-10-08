package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class ChatRoomToolPanelOperateLogStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f52935e;

    /* renamed from: f, reason: collision with root package name */
    public long f52936f;

    /* renamed from: d, reason: collision with root package name */
    public String f52934d = "";

    /* renamed from: g, reason: collision with root package name */
    public long f52937g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f52938h = 0;

    /* renamed from: i, reason: collision with root package name */
    public String f52939i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f52940j = "";

    /* renamed from: k, reason: collision with root package name */
    public long f52941k = 0;

    /* renamed from: l, reason: collision with root package name */
    public String f52942l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f52943m = "";

    @Override // ql3.a
    public int g() {
        return 19436;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52934d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52935e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52936f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52937g);
        stringBuffer.append(",");
        stringBuffer.append(this.f52938h);
        stringBuffer.append(",");
        stringBuffer.append(this.f52939i);
        stringBuffer.append(",");
        stringBuffer.append(this.f52940j);
        stringBuffer.append(",");
        stringBuffer.append(this.f52941k);
        stringBuffer.append(",");
        stringBuffer.append(this.f52942l);
        stringBuffer.append(",");
        stringBuffer.append(this.f52943m);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("roomusrname:");
        stringBuffer.append(this.f52934d);
        stringBuffer.append("\r\naction:");
        stringBuffer.append(this.f52935e);
        stringBuffer.append("\r\ntopCount:");
        stringBuffer.append(this.f52936f);
        stringBuffer.append("\r\nusedCount:");
        stringBuffer.append(this.f52937g);
        stringBuffer.append("\r\nrole:");
        stringBuffer.append(this.f52938h);
        stringBuffer.append("\r\nappid:");
        stringBuffer.append(this.f52939i);
        stringBuffer.append("\r\nappname:");
        stringBuffer.append(this.f52940j);
        stringBuffer.append("\r\nisTop:");
        stringBuffer.append(this.f52941k);
        stringBuffer.append("\r\ntopAppList:");
        stringBuffer.append(this.f52942l);
        stringBuffer.append("\r\nusedAppList:");
        stringBuffer.append(this.f52943m);
        return stringBuffer.toString();
    }
}
