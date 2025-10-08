package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class MessagePanelEmoticonSearchButtonClickReportStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public long f56285f;

    /* renamed from: h, reason: collision with root package name */
    public long f56287h;

    /* renamed from: d, reason: collision with root package name */
    public String f56283d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f56284e = "";

    /* renamed from: g, reason: collision with root package name */
    public final String f56286g = "";

    /* renamed from: i, reason: collision with root package name */
    public final String f56288i = "";

    @Override // ql3.a
    public int g() {
        return 21160;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56283d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56284e);
        stringBuffer.append(",0,0,0,");
        stringBuffer.append(this.f56285f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56286g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56287h);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f56288i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessionId:");
        stringBuffer.append(this.f56283d);
        stringBuffer.append("\r\nSearchId:");
        stringBuffer.append(this.f56284e);
        stringBuffer.append("\r\nClickMore:0\r\nExposureSearch:0\r\nExposureSearchClick:0\r\nActionType:");
        stringBuffer.append(this.f56285f);
        stringBuffer.append("\r\nContent:");
        stringBuffer.append(this.f56286g);
        stringBuffer.append("\r\nClienttimestamp:");
        stringBuffer.append(this.f56287h);
        stringBuffer.append("\r\nisCache:0\r\nClickId:");
        stringBuffer.append(this.f56288i);
        return stringBuffer.toString();
    }
}
