package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class FinderTagForwardStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f55071e;

    /* renamed from: f, reason: collision with root package name */
    public long f55072f;

    /* renamed from: i, reason: collision with root package name */
    public long f55075i;

    /* renamed from: d, reason: collision with root package name */
    public String f55070d = "";

    /* renamed from: g, reason: collision with root package name */
    public String f55073g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f55074h = "";

    /* renamed from: j, reason: collision with root package name */
    public String f55076j = "";

    @Override // ql3.a
    public int g() {
        return 19187;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55070d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55071e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55072f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55073g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55074h);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f55075i);
        stringBuffer.append(",");
        stringBuffer.append(this.f55076j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessionId:");
        stringBuffer.append(this.f55070d);
        stringBuffer.append("\r\nForwardType:");
        stringBuffer.append(this.f55071e);
        stringBuffer.append("\r\nForwardResult:");
        stringBuffer.append(this.f55072f);
        stringBuffer.append("\r\nTag:");
        stringBuffer.append(this.f55073g);
        stringBuffer.append("\r\nTagId:");
        stringBuffer.append(this.f55074h);
        stringBuffer.append("\r\nIsPoi:0\r\nTagFeedCnt:");
        stringBuffer.append(this.f55075i);
        stringBuffer.append("\r\nForwardToUsr:");
        stringBuffer.append(this.f55076j);
        return stringBuffer.toString();
    }
}
