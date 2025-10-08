package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes3.dex */
public final class EnterFinderLiveFromRedDotReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f53330d;

    /* renamed from: e, reason: collision with root package name */
    public long f53331e;

    /* renamed from: f, reason: collision with root package name */
    public String f53332f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f53333g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f53334h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f53335i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f53336j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f53337k = "";

    @Override // ql3.a
    public int g() {
        return 23083;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53330d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53331e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53332f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53333g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53334h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53335i);
        stringBuffer.append(",");
        stringBuffer.append(this.f53336j);
        stringBuffer.append(",");
        stringBuffer.append(this.f53337k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ActionType:");
        stringBuffer.append(this.f53330d);
        stringBuffer.append("\r\nErrorReason:");
        stringBuffer.append(this.f53331e);
        stringBuffer.append("\r\nFeedID:");
        stringBuffer.append(this.f53332f);
        stringBuffer.append("\r\nLiveID:");
        stringBuffer.append(this.f53333g);
        stringBuffer.append("\r\nRedDotTipsID:");
        stringBuffer.append(this.f53334h);
        stringBuffer.append("\r\nSessionID:");
        stringBuffer.append(this.f53335i);
        stringBuffer.append("\r\nContextId:");
        stringBuffer.append(this.f53336j);
        stringBuffer.append("\r\nReportExtInfo:");
        stringBuffer.append(this.f53337k);
        return stringBuffer.toString();
    }
}
