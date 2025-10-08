package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class WeVisionBaseDataStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f60017d = -1;

    /* renamed from: e, reason: collision with root package name */
    public final String f60018e = "";

    @Override // ql3.a
    public int g() {
        return 22049;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer("0,");
        stringBuffer.append(this.f60017d);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f60018e);
        stringBuffer.append(",0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("host_id:0\r\nsteam_type:");
        stringBuffer.append(this.f60017d);
        stringBuffer.append("\r\nroom_id:0\r\nstream_id:");
        stringBuffer.append(this.f60018e);
        stringBuffer.append("\r\nstream_duration:0");
        return stringBuffer.toString();
    }
}
