package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class StorySnsPlayInfoReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f58052d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f58053e = 0;

    /* renamed from: f, reason: collision with root package name */
    public String f58054f = "";

    /* renamed from: g, reason: collision with root package name */
    public final String f58055g = "";

    /* renamed from: h, reason: collision with root package name */
    public long f58056h = 0;

    /* renamed from: i, reason: collision with root package name */
    public String f58057i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f58058j = "";

    @Override // ql3.a
    public int g() {
        return 16842;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58052d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58053e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58054f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58055g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58056h);
        stringBuffer.append(",");
        stringBuffer.append(this.f58057i);
        stringBuffer.append(",");
        stringBuffer.append(this.f58058j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("EnterTime:");
        stringBuffer.append(this.f58052d);
        stringBuffer.append("\r\nPreviewEnterScene:");
        stringBuffer.append(this.f58053e);
        stringBuffer.append("\r\nWaitPlayVideoList:");
        stringBuffer.append(this.f58054f);
        stringBuffer.append("\r\nWaitPlayUinList:");
        stringBuffer.append(this.f58055g);
        stringBuffer.append("\r\nindex:");
        stringBuffer.append(this.f58056h);
        stringBuffer.append("\r\nWaitPlayVideoList1:");
        stringBuffer.append(this.f58057i);
        stringBuffer.append("\r\nWaitPlayVideoList2:");
        stringBuffer.append(this.f58058j);
        return stringBuffer.toString();
    }
}
