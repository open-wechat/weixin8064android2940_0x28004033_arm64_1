package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class ShareRoomHistoryCheckStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f57429e;

    /* renamed from: d, reason: collision with root package name */
    public String f57428d = "";

    /* renamed from: f, reason: collision with root package name */
    public long f57430f = 0;

    @Override // ql3.a
    public int g() {
        return 20543;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57428d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57429e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57430f);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("RoomId:");
        stringBuffer.append(this.f57428d);
        stringBuffer.append("\r\nUserRole:");
        stringBuffer.append(this.f57429e);
        stringBuffer.append("\r\nHistoryID:");
        stringBuffer.append(this.f57430f);
        return stringBuffer.toString();
    }
}
