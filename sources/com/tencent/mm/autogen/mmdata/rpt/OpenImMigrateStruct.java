package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class OpenImMigrateStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f56884d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f56885e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f56886f;

    @Override // ql3.a
    public int g() {
        return 20246;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56884d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56885e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56886f);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("roomID:");
        stringBuffer.append(this.f56884d);
        stringBuffer.append("\r\noldRoomID:");
        stringBuffer.append(this.f56885e);
        stringBuffer.append("\r\naction:");
        stringBuffer.append(this.f56886f);
        return stringBuffer.toString();
    }
}
