package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class RoomTodoShareStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f57188e;

    /* renamed from: h, reason: collision with root package name */
    public long f57191h;

    /* renamed from: i, reason: collision with root package name */
    public long f57192i;

    /* renamed from: j, reason: collision with root package name */
    public long f57193j;

    /* renamed from: d, reason: collision with root package name */
    public String f57187d = "";

    /* renamed from: f, reason: collision with root package name */
    public String f57189f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f57190g = "";

    @Override // ql3.a
    public int g() {
        return 19440;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57187d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57188e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57189f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57190g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57191h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57192i);
        stringBuffer.append(",");
        stringBuffer.append(this.f57193j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("roomid:");
        stringBuffer.append(this.f57187d);
        stringBuffer.append("\r\nrole:");
        stringBuffer.append(this.f57188e);
        stringBuffer.append("\r\nappid:");
        stringBuffer.append(this.f57189f);
        stringBuffer.append("\r\nappname:");
        stringBuffer.append(this.f57190g);
        stringBuffer.append("\r\ntodo:");
        stringBuffer.append(this.f57191h);
        stringBuffer.append("\r\nopenHelp:");
        stringBuffer.append(this.f57192i);
        stringBuffer.append("\r\nexit:");
        stringBuffer.append(this.f57193j);
        return stringBuffer.toString();
    }
}
