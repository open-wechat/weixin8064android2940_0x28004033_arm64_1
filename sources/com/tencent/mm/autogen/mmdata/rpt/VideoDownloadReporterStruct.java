package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes3.dex */
public final class VideoDownloadReporterStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f58665d;

    /* renamed from: e, reason: collision with root package name */
    public int f58666e;

    /* renamed from: g, reason: collision with root package name */
    public long f58668g;

    /* renamed from: h, reason: collision with root package name */
    public int f58669h;

    /* renamed from: j, reason: collision with root package name */
    public int f58671j;

    /* renamed from: k, reason: collision with root package name */
    public long f58672k;

    /* renamed from: l, reason: collision with root package name */
    public long f58673l;

    /* renamed from: f, reason: collision with root package name */
    public String f58667f = "";

    /* renamed from: i, reason: collision with root package name */
    public String f58670i = "";

    @Override // ql3.a
    public int g() {
        return 25022;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58665d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58666e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58667f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58668g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58669h);
        stringBuffer.append(",");
        stringBuffer.append(this.f58670i);
        stringBuffer.append(",");
        stringBuffer.append(this.f58671j);
        stringBuffer.append(",");
        stringBuffer.append(this.f58672k);
        stringBuffer.append(",");
        stringBuffer.append(this.f58673l);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("MsgType:");
        stringBuffer.append(this.f58665d);
        stringBuffer.append("\r\nVideoSource:");
        stringBuffer.append(this.f58666e);
        stringBuffer.append("\r\nFildID:");
        stringBuffer.append(this.f58667f);
        stringBuffer.append("\r\nOverwriteMsgID:");
        stringBuffer.append(this.f58668g);
        stringBuffer.append("\r\nChatType:");
        stringBuffer.append(this.f58669h);
        stringBuffer.append("\r\nChatName:");
        stringBuffer.append(this.f58670i);
        stringBuffer.append("\r\nMemberCount:");
        stringBuffer.append(this.f58671j);
        stringBuffer.append("\r\nFileSize:");
        stringBuffer.append(this.f58672k);
        stringBuffer.append("\r\nDownloadSize:");
        stringBuffer.append(this.f58673l);
        return stringBuffer.toString();
    }
}
