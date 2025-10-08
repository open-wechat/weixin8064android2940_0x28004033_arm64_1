package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class WeAppQualityGameViewStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f59588d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f59589e = "";

    @Override // ql3.a
    public int g() {
        return 16022;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59588d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59589e);
        stringBuffer.append(",0,-1,0,0,0,0,0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("InstanceId:");
        stringBuffer.append(this.f59588d);
        stringBuffer.append("\r\nAppId:");
        stringBuffer.append(this.f59589e);
        stringBuffer.append("\r\nAppVersion:0\r\nAppState:null\r\nAppType:0\r\nCostTimeMs:0\r\nScene:0\r\nStartTimeStampMs:0\r\nEndTimeStampMs:0");
        return stringBuffer.toString();
    }
}
