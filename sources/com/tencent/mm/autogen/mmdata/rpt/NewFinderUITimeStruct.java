package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class NewFinderUITimeStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f56758d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f56759e = "";

    /* renamed from: f, reason: collision with root package name */
    public final String f56760f = "";

    /* renamed from: g, reason: collision with root package name */
    public final String f56761g = "";

    /* renamed from: h, reason: collision with root package name */
    public final String f56762h = "";

    /* renamed from: i, reason: collision with root package name */
    public final String f56763i = "";

    /* renamed from: j, reason: collision with root package name */
    public final String f56764j = "";

    /* renamed from: k, reason: collision with root package name */
    public final String f56765k = "";

    /* renamed from: l, reason: collision with root package name */
    public final String f56766l = "";

    @Override // ql3.a
    public int g() {
        return 33617;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56758d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56759e);
        stringBuffer.append(",0,0,0,");
        stringBuffer.append(this.f56760f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56761g);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f56762h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56763i);
        stringBuffer.append(",");
        stringBuffer.append(this.f56764j);
        stringBuffer.append(",0,0,0,");
        stringBuffer.append(this.f56765k);
        stringBuffer.append(",");
        stringBuffer.append(this.f56766l);
        stringBuffer.append(",0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessionId:");
        stringBuffer.append(this.f56758d);
        stringBuffer.append("\r\nPageName:");
        stringBuffer.append(this.f56759e);
        stringBuffer.append("\r\nStayTimeMs:0\r\nEnterTimeMs:0\r\nExitTimeMs:0\r\nClickTabContextId:");
        stringBuffer.append(this.f56760f);
        stringBuffer.append("\r\nSid:");
        stringBuffer.append(this.f56761g);
        stringBuffer.append("\r\nreportType:0\r\nFinderContextID:");
        stringBuffer.append(this.f56762h);
        stringBuffer.append("\r\nExtraInfo:");
        stringBuffer.append(this.f56763i);
        stringBuffer.append("\r\nenterSourceInfo:");
        stringBuffer.append(this.f56764j);
        stringBuffer.append("\r\nModeFlag:0\r\nisNewNearbyLife:0\r\nentryType:0\r\nsessionFinderContextID:");
        stringBuffer.append(this.f56765k);
        stringBuffer.append("\r\notherInfo:");
        stringBuffer.append(this.f56766l);
        stringBuffer.append("\r\nisFinderTask:0");
        return stringBuffer.toString();
    }
}
