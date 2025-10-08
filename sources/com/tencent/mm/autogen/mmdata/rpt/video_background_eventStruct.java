package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes13.dex */
public final class video_background_eventStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f60258d;

    /* renamed from: e, reason: collision with root package name */
    public long f60259e;

    /* renamed from: f, reason: collision with root package name */
    public long f60260f;

    /* renamed from: g, reason: collision with root package name */
    public long f60261g;

    /* renamed from: h, reason: collision with root package name */
    public long f60262h;

    /* renamed from: i, reason: collision with root package name */
    public long f60263i;

    /* renamed from: j, reason: collision with root package name */
    public long f60264j;

    /* renamed from: k, reason: collision with root package name */
    public String f60265k = "";

    @Override // ql3.a
    public int g() {
        return 25060;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f60258d);
        stringBuffer.append(",");
        stringBuffer.append(this.f60259e);
        stringBuffer.append(",");
        stringBuffer.append(this.f60260f);
        stringBuffer.append(",");
        stringBuffer.append(this.f60261g);
        stringBuffer.append(",");
        stringBuffer.append(this.f60262h);
        stringBuffer.append(",");
        stringBuffer.append(this.f60263i);
        stringBuffer.append(",");
        stringBuffer.append(this.f60264j);
        stringBuffer.append(",");
        stringBuffer.append(this.f60265k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("roomid:");
        stringBuffer.append(this.f60258d);
        stringBuffer.append("\r\nroomkey:");
        stringBuffer.append(this.f60259e);
        stringBuffer.append("\r\nroomtype:");
        stringBuffer.append(this.f60260f);
        stringBuffer.append("\r\nMemberIdx:");
        stringBuffer.append(this.f60261g);
        stringBuffer.append("\r\nDialTime:");
        stringBuffer.append(this.f60262h);
        stringBuffer.append("\r\nConnectTime:");
        stringBuffer.append(this.f60263i);
        stringBuffer.append("\r\nHangupTime:");
        stringBuffer.append(this.f60264j);
        stringBuffer.append("\r\nBackground_event:");
        stringBuffer.append(this.f60265k);
        return stringBuffer.toString();
    }
}
