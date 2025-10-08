package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class AndroidSendMsgFailStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f52413e;

    /* renamed from: f, reason: collision with root package name */
    public long f52414f;

    /* renamed from: g, reason: collision with root package name */
    public long f52415g;

    /* renamed from: i, reason: collision with root package name */
    public int f52417i;

    /* renamed from: m, reason: collision with root package name */
    public int f52421m;

    /* renamed from: d, reason: collision with root package name */
    public String f52412d = "";

    /* renamed from: h, reason: collision with root package name */
    public String f52416h = "";

    /* renamed from: j, reason: collision with root package name */
    public String f52418j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f52419k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f52420l = "";

    @Override // ql3.a
    public int g() {
        return 28340;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52412d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52413e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52414f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52415g);
        stringBuffer.append(",");
        stringBuffer.append(this.f52416h);
        stringBuffer.append(",");
        stringBuffer.append(this.f52417i);
        stringBuffer.append(",");
        stringBuffer.append(this.f52418j);
        stringBuffer.append(",");
        stringBuffer.append(this.f52419k);
        stringBuffer.append(",");
        stringBuffer.append(this.f52420l);
        stringBuffer.append(",");
        stringBuffer.append(this.f52421m);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("LocalId:");
        stringBuffer.append(this.f52412d);
        stringBuffer.append("\r\nType:");
        stringBuffer.append(this.f52413e);
        stringBuffer.append("\r\nSubType:");
        stringBuffer.append(this.f52414f);
        stringBuffer.append("\r\nCreateTime:");
        stringBuffer.append(this.f52415g);
        stringBuffer.append("\r\nUsername:");
        stringBuffer.append(this.f52416h);
        stringBuffer.append("\r\nErrCode:");
        stringBuffer.append(this.f52417i);
        stringBuffer.append("\r\nErrMsg:");
        stringBuffer.append(this.f52418j);
        stringBuffer.append("\r\nRev:");
        stringBuffer.append(this.f52419k);
        stringBuffer.append("\r\nProcessStatus:");
        stringBuffer.append(this.f52420l);
        stringBuffer.append("\r\nInnerVersion:");
        stringBuffer.append(this.f52421m);
        return stringBuffer.toString();
    }
}
