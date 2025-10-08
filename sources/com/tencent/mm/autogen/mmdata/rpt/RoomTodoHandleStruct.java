package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes15.dex */
public final class RoomTodoHandleStruct extends a {

    /* renamed from: e */
    public long f57173e;

    /* renamed from: f */
    public long f57174f;

    /* renamed from: g */
    public long f57175g;

    /* renamed from: h */
    public long f57176h;

    /* renamed from: d */
    public String f57172d = "";

    /* renamed from: i */
    public String f57177i = "";

    /* renamed from: j */
    public String f57178j = "";

    @Override // ql3.a
    public int g() {
        return 19444;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57172d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57173e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57174f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57175g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57176h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57177i);
        stringBuffer.append(",");
        stringBuffer.append(this.f57178j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("roomId:");
        stringBuffer.append(this.f57172d);
        stringBuffer.append("\r\nrole:");
        stringBuffer.append(this.f57173e);
        stringBuffer.append("\r\nmsgType:");
        stringBuffer.append(this.f57174f);
        stringBuffer.append("\r\naction:");
        stringBuffer.append(this.f57175g);
        stringBuffer.append("\r\nexit:");
        stringBuffer.append(this.f57176h);
        stringBuffer.append("\r\ntodoid:");
        stringBuffer.append(this.f57177i);
        stringBuffer.append("\r\nappusername:");
        stringBuffer.append(this.f57178j);
        return stringBuffer.toString();
    }
}
