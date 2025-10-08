package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class FinderFPSMonitorStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f53913d;

    /* renamed from: e, reason: collision with root package name */
    public long f53914e;

    /* renamed from: f, reason: collision with root package name */
    public String f53915f = "";

    @Override // ql3.a
    public int g() {
        return 30579;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53913d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53914e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53915f);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("fps:");
        stringBuffer.append(this.f53913d);
        stringBuffer.append("\r\nscene:");
        stringBuffer.append(this.f53914e);
        stringBuffer.append("\r\ncommentSceneString:");
        stringBuffer.append(this.f53915f);
        return stringBuffer.toString();
    }
}
