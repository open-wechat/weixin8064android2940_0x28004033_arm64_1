package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class PreloadClientReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f56931d;

    /* renamed from: e, reason: collision with root package name */
    public long f56932e;

    /* renamed from: f, reason: collision with root package name */
    public String f56933f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f56934g = "";

    /* renamed from: h, reason: collision with root package name */
    public final String f56935h = "";

    /* renamed from: i, reason: collision with root package name */
    public long f56936i;

    /* renamed from: j, reason: collision with root package name */
    public long f56937j;

    /* renamed from: k, reason: collision with root package name */
    public long f56938k;

    /* renamed from: l, reason: collision with root package name */
    public long f56939l;

    /* renamed from: m, reason: collision with root package name */
    public long f56940m;

    /* renamed from: n, reason: collision with root package name */
    public long f56941n;

    @Override // ql3.a
    public int g() {
        return 27004;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56931d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56932e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56933f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56934g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56935h);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f56936i);
        stringBuffer.append(",");
        stringBuffer.append(this.f56937j);
        stringBuffer.append(",");
        stringBuffer.append(this.f56938k);
        stringBuffer.append(",");
        stringBuffer.append(this.f56939l);
        stringBuffer.append(",");
        stringBuffer.append(this.f56940m);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f56941n);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Action:");
        stringBuffer.append(this.f56931d);
        stringBuffer.append("\r\nMediaType:");
        stringBuffer.append(this.f56932e);
        stringBuffer.append("\r\nChatName:");
        stringBuffer.append(this.f56933f);
        stringBuffer.append("\r\nMsgID:");
        stringBuffer.append(this.f56934g);
        stringBuffer.append("\r\nMediaID:");
        stringBuffer.append(this.f56935h);
        stringBuffer.append("\r\nIsFirstClkOrExpo:0\r\nPreloadStatus:");
        stringBuffer.append(this.f56936i);
        stringBuffer.append("\r\nClientPreloadPriority:");
        stringBuffer.append(this.f56937j);
        stringBuffer.append("\r\nServerPreloadPriority:");
        stringBuffer.append(this.f56938k);
        stringBuffer.append("\r\nResourceStatus:");
        stringBuffer.append(this.f56939l);
        stringBuffer.append("\r\nMsgCreateTime:");
        stringBuffer.append(this.f56940m);
        stringBuffer.append("\r\nMsgReceiveTime:0\r\npd:");
        stringBuffer.append(this.f56941n);
        return stringBuffer.toString();
    }

    public PreloadClientReportStruct p(String str) {
        this.f56933f = b("ChatName", str, true);
        return this;
    }

    public PreloadClientReportStruct q(String str) {
        this.f56934g = b("MsgID", str, true);
        return this;
    }
}
