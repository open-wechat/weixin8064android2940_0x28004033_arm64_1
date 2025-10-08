package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class LiveComplaintStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f55744d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f55745e = "";

    /* renamed from: f, reason: collision with root package name */
    public final String f55746f = "";

    /* renamed from: g, reason: collision with root package name */
    public final String f55747g = "";

    @Override // ql3.a
    public int g() {
        return 19896;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer("0,");
        stringBuffer.append(this.f55744d);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f55745e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55746f);
        stringBuffer.append(",0,0,");
        stringBuffer.append(this.f55747g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("scene:0\r\nroomid:");
        stringBuffer.append(this.f55744d);
        stringBuffer.append("\r\nliveid:0\r\ntopic:");
        stringBuffer.append(this.f55745e);
        stringBuffer.append("\r\nliveuin:");
        stringBuffer.append(this.f55746f);
        stringBuffer.append("\r\nroomRole:0\r\naudienceCount:0\r\nliveusername:");
        stringBuffer.append(this.f55747g);
        return stringBuffer.toString();
    }
}
