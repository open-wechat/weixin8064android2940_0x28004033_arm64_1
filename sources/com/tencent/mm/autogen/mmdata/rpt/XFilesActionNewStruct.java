package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes6.dex */
public final class XFilesActionNewStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f60173d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f60174e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f60175f = "";

    /* renamed from: g, reason: collision with root package name */
    public long f60176g;

    /* renamed from: h, reason: collision with root package name */
    public long f60177h;

    /* renamed from: i, reason: collision with root package name */
    public long f60178i;

    @Override // ql3.a
    public int g() {
        return 25696;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f60173d);
        stringBuffer.append(",");
        stringBuffer.append(this.f60174e);
        stringBuffer.append(",");
        stringBuffer.append(this.f60175f);
        stringBuffer.append(",");
        stringBuffer.append(this.f60176g);
        stringBuffer.append(",");
        stringBuffer.append(this.f60177h);
        stringBuffer.append(",");
        stringBuffer.append(this.f60178i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ContextId:");
        stringBuffer.append(this.f60173d);
        stringBuffer.append("\r\nFileId:");
        stringBuffer.append(this.f60174e);
        stringBuffer.append("\r\nFileFormat:");
        stringBuffer.append(this.f60175f);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f60176g);
        stringBuffer.append("\r\nInstallQB:");
        stringBuffer.append(this.f60177h);
        stringBuffer.append("\r\nFilePageType:");
        stringBuffer.append(this.f60178i);
        return stringBuffer.toString();
    }
}
