package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class MaasSdkResStruct extends a {

    /* renamed from: g, reason: collision with root package name */
    public int f56143g;

    /* renamed from: d, reason: collision with root package name */
    public int f56140d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f56141e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f56142f = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f56144h = -1;

    /* renamed from: i, reason: collision with root package name */
    public int f56145i = 0;

    /* renamed from: j, reason: collision with root package name */
    public int f56146j = 0;

    /* renamed from: k, reason: collision with root package name */
    public String f56147k = "";

    @Override // ql3.a
    public int g() {
        return 25056;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56140d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56141e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56142f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56143g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56144h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56145i);
        stringBuffer.append(",");
        stringBuffer.append(this.f56146j);
        stringBuffer.append(",");
        stringBuffer.append(this.f56147k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ApkCompatVersion:");
        stringBuffer.append(this.f56140d);
        stringBuffer.append("\r\nResCompatVersion:");
        stringBuffer.append(this.f56141e);
        stringBuffer.append("\r\nIsSuccess:");
        stringBuffer.append(this.f56142f);
        stringBuffer.append("\r\nEvent:");
        stringBuffer.append(this.f56143g);
        stringBuffer.append("\r\nResSubType:");
        stringBuffer.append(this.f56144h);
        stringBuffer.append("\r\nLoadFailCount:");
        stringBuffer.append(this.f56145i);
        stringBuffer.append("\r\nResVersion:");
        stringBuffer.append(this.f56146j);
        stringBuffer.append("\r\nSha1:");
        stringBuffer.append(this.f56147k);
        return stringBuffer.toString();
    }
}
