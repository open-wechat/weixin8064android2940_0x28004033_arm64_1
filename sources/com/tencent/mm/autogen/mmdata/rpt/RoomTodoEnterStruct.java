package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes15.dex */
public final class RoomTodoEnterStruct extends a {

    /* renamed from: e */
    public long f57166e;

    /* renamed from: f */
    public long f57167f;

    /* renamed from: g */
    public long f57168g;

    /* renamed from: h */
    public long f57169h;

    /* renamed from: d */
    public String f57165d = "";

    /* renamed from: i */
    public String f57170i = "";

    /* renamed from: j */
    public String f57171j = "";

    @Override // ql3.a
    public int g() {
        return 19443;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57165d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57166e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57167f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57168g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57169h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57170i);
        stringBuffer.append(",");
        stringBuffer.append(this.f57171j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("roomId:");
        stringBuffer.append(this.f57165d);
        stringBuffer.append("\r\nrole:");
        stringBuffer.append(this.f57166e);
        stringBuffer.append("\r\nmsgType:");
        stringBuffer.append(this.f57167f);
        stringBuffer.append("\r\nscene:");
        stringBuffer.append(this.f57168g);
        stringBuffer.append("\r\nexit:");
        stringBuffer.append(this.f57169h);
        stringBuffer.append("\r\ntodoid:");
        stringBuffer.append(this.f57170i);
        stringBuffer.append("\r\nappusername:");
        stringBuffer.append(this.f57171j);
        return stringBuffer.toString();
    }
}
