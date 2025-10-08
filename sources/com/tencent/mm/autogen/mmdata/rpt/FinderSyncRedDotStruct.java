package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class FinderSyncRedDotStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public int f55051e;

    /* renamed from: f, reason: collision with root package name */
    public int f55052f;

    /* renamed from: d, reason: collision with root package name */
    public String f55050d = "";

    /* renamed from: g, reason: collision with root package name */
    public String f55053g = "";

    @Override // ql3.a
    public int g() {
        return 21611;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55050d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55051e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55052f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55053g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("TipsId:");
        stringBuffer.append(this.f55050d);
        stringBuffer.append("\r\nFinderSyncScene:");
        stringBuffer.append(this.f55051e);
        stringBuffer.append("\r\nCmdId:");
        stringBuffer.append(this.f55052f);
        stringBuffer.append("\r\nCtrlType:");
        stringBuffer.append(this.f55053g);
        return stringBuffer.toString();
    }
}
