package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes3.dex */
public final class VideoPlayReportStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f58675e;

    /* renamed from: f, reason: collision with root package name */
    public long f58676f;

    /* renamed from: g, reason: collision with root package name */
    public long f58677g;

    /* renamed from: i, reason: collision with root package name */
    public long f58679i;

    /* renamed from: k, reason: collision with root package name */
    public long f58681k;

    /* renamed from: l, reason: collision with root package name */
    public long f58682l;

    /* renamed from: m, reason: collision with root package name */
    public long f58683m;

    /* renamed from: n, reason: collision with root package name */
    public long f58684n;

    /* renamed from: o, reason: collision with root package name */
    public long f58685o;

    /* renamed from: d, reason: collision with root package name */
    public String f58674d = "";

    /* renamed from: h, reason: collision with root package name */
    public String f58678h = "";

    /* renamed from: j, reason: collision with root package name */
    public String f58680j = "";

    @Override // ql3.a
    public int g() {
        return 25000;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58674d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58675e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58676f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58677g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58678h);
        stringBuffer.append(",");
        stringBuffer.append(this.f58679i);
        stringBuffer.append(",");
        stringBuffer.append(this.f58680j);
        stringBuffer.append(",");
        stringBuffer.append(this.f58681k);
        stringBuffer.append(",");
        stringBuffer.append(this.f58682l);
        stringBuffer.append(",");
        stringBuffer.append(this.f58683m);
        stringBuffer.append(",");
        stringBuffer.append(this.f58684n);
        stringBuffer.append(",");
        stringBuffer.append(this.f58685o);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("FileId:");
        stringBuffer.append(this.f58674d);
        stringBuffer.append("\r\nOriginSize:");
        stringBuffer.append(this.f58675e);
        stringBuffer.append("\r\nCompressSize:");
        stringBuffer.append(this.f58676f);
        stringBuffer.append("\r\nChatType:");
        stringBuffer.append(this.f58677g);
        stringBuffer.append("\r\nChatName:");
        stringBuffer.append(this.f58678h);
        stringBuffer.append("\r\nMemberCount:");
        stringBuffer.append(this.f58679i);
        stringBuffer.append("\r\nSenderUserName:");
        stringBuffer.append(this.f58680j);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f58681k);
        stringBuffer.append("\r\nOriginLoadingTime:");
        stringBuffer.append(this.f58682l);
        stringBuffer.append("\r\nVideoPlayTime:");
        stringBuffer.append(this.f58683m);
        stringBuffer.append("\r\nDuration:");
        stringBuffer.append(this.f58684n);
        stringBuffer.append("\r\nOverWriteMsgID:");
        stringBuffer.append(this.f58685o);
        return stringBuffer.toString();
    }
}
