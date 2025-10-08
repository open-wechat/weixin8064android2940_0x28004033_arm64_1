package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class KvEnterSessionStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f55718e;

    /* renamed from: f, reason: collision with root package name */
    public long f55719f;

    /* renamed from: g, reason: collision with root package name */
    public long f55720g;

    /* renamed from: d, reason: collision with root package name */
    public String f55717d = "";

    /* renamed from: h, reason: collision with root package name */
    public String f55721h = "";

    @Override // ql3.a
    public int g() {
        return 20493;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55717d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55718e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55719f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55720g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55721h);
        stringBuffer.append(",0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Sessionid:");
        stringBuffer.append(this.f55717d);
        stringBuffer.append("\r\nEnterTimeStampMs:");
        stringBuffer.append(this.f55718e);
        stringBuffer.append("\r\nRedDotCtrlType:");
        stringBuffer.append(this.f55719f);
        stringBuffer.append("\r\nRedDotShowInfoType:");
        stringBuffer.append(this.f55720g);
        stringBuffer.append("\r\nRedDotTipsID:");
        stringBuffer.append(this.f55721h);
        stringBuffer.append("\r\nFinderSyncScene:0");
        return stringBuffer.toString();
    }
}
