package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class ContactLabelEditStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f53006d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f53007e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f53008f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f53009g = "";

    /* renamed from: h, reason: collision with root package name */
    public int f53010h = 0;

    /* renamed from: i, reason: collision with root package name */
    public int f53011i = -1;

    /* renamed from: j, reason: collision with root package name */
    public int f53012j = 0;

    /* renamed from: k, reason: collision with root package name */
    public String f53013k = "";

    /* renamed from: l, reason: collision with root package name */
    public int f53014l = 0;

    /* renamed from: m, reason: collision with root package name */
    public String f53015m = "";

    /* renamed from: n, reason: collision with root package name */
    public final String f53016n = "";

    /* renamed from: o, reason: collision with root package name */
    public final String f53017o = "";

    @Override // ql3.a
    public int g() {
        return 17369;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53006d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53007e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53008f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53009g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53010h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53011i);
        stringBuffer.append(",");
        stringBuffer.append(this.f53012j);
        stringBuffer.append(",");
        stringBuffer.append(this.f53013k);
        stringBuffer.append(",");
        stringBuffer.append(this.f53014l);
        stringBuffer.append(",");
        stringBuffer.append(this.f53015m);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f53016n);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f53017o);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ScreenSource:");
        stringBuffer.append(this.f53006d);
        stringBuffer.append("\r\nSessionID:");
        stringBuffer.append(this.f53007e);
        stringBuffer.append("\r\nLabelID:");
        stringBuffer.append(this.f53008f);
        stringBuffer.append("\r\nCurrentLabelUinList:");
        stringBuffer.append(this.f53009g);
        stringBuffer.append("\r\nAvatorClickNum:");
        stringBuffer.append(this.f53010h);
        stringBuffer.append("\r\nLabelModified:");
        stringBuffer.append(this.f53011i);
        stringBuffer.append("\r\nDeleteUinCount:");
        stringBuffer.append(this.f53012j);
        stringBuffer.append("\r\nDeleteUinlist:");
        stringBuffer.append(this.f53013k);
        stringBuffer.append("\r\nTotoalAddUinConut:");
        stringBuffer.append(this.f53014l);
        stringBuffer.append("\r\nTotoalAddUinList:");
        stringBuffer.append(this.f53015m);
        stringBuffer.append("\r\nManualCheckUinCount:0\r\nManualCheckUinList:");
        stringBuffer.append(this.f53016n);
        stringBuffer.append("\r\nChatRoomImportUinCount:0\r\nChatRoomImportUinList:");
        stringBuffer.append(this.f53017o);
        return stringBuffer.toString();
    }
}
