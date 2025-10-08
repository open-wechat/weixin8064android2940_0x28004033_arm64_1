package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes15.dex */
public final class RoomTodoMsgTailOpStruct extends a {

    /* renamed from: e */
    public long f57180e;

    /* renamed from: f */
    public long f57181f;

    /* renamed from: g */
    public long f57182g;

    /* renamed from: h */
    public long f57183h;

    /* renamed from: i */
    public long f57184i;

    /* renamed from: d */
    public String f57179d = "";

    /* renamed from: j */
    public String f57185j = "";

    /* renamed from: k */
    public String f57186k = "";

    @Override // ql3.a
    public int g() {
        return 19442;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57179d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57180e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57181f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57182g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57183h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57184i);
        stringBuffer.append(",");
        stringBuffer.append(this.f57185j);
        stringBuffer.append(",");
        stringBuffer.append(this.f57186k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("roomid:");
        stringBuffer.append(this.f57179d);
        stringBuffer.append("\r\nrole:");
        stringBuffer.append(this.f57180e);
        stringBuffer.append("\r\nexit:");
        stringBuffer.append(this.f57181f);
        stringBuffer.append("\r\nmsgType:");
        stringBuffer.append(this.f57182g);
        stringBuffer.append("\r\naction:");
        stringBuffer.append(this.f57183h);
        stringBuffer.append("\r\nopenHelp:");
        stringBuffer.append(this.f57184i);
        stringBuffer.append("\r\ntodoid:");
        stringBuffer.append(this.f57185j);
        stringBuffer.append("\r\nappusername:");
        stringBuffer.append(this.f57186k);
        return stringBuffer.toString();
    }
}
