package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class DismissedChatroomInfoReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f53129d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f53130e;

    @Override // ql3.a
    public int g() {
        return 24182;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53129d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53130e);
        stringBuffer.append(",0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("roomUsername:");
        stringBuffer.append(this.f53129d);
        stringBuffer.append("\r\naction:");
        stringBuffer.append(this.f53130e);
        stringBuffer.append("\r\nUserRole:0");
        return stringBuffer.toString();
    }
}
