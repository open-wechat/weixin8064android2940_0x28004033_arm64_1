package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes10.dex */
public final class ClientCellInfoReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f52960d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f52961e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f52962f = 0;

    /* renamed from: g, reason: collision with root package name */
    public String f52963g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f52964h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f52965i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f52966j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f52967k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f52968l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f52969m = "";

    /* renamed from: n, reason: collision with root package name */
    public String f52970n = "";

    @Override // ql3.a
    public int g() {
        return 15548;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52960d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52961e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52962f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52963g);
        stringBuffer.append(",");
        stringBuffer.append(this.f52964h);
        stringBuffer.append(",");
        stringBuffer.append(this.f52965i);
        stringBuffer.append(",");
        stringBuffer.append(this.f52966j);
        stringBuffer.append(",");
        stringBuffer.append(this.f52967k);
        stringBuffer.append(",");
        stringBuffer.append(this.f52968l);
        stringBuffer.append(",");
        stringBuffer.append(this.f52969m);
        stringBuffer.append(",");
        stringBuffer.append(this.f52970n);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("CgiCmd:");
        stringBuffer.append(this.f52960d);
        stringBuffer.append("\r\nErrType:");
        stringBuffer.append(this.f52961e);
        stringBuffer.append("\r\nErrCode:");
        stringBuffer.append(this.f52962f);
        stringBuffer.append("\r\nEncryptKey:");
        stringBuffer.append(this.f52963g);
        stringBuffer.append("\r\nEncryptUserinfo:");
        stringBuffer.append(this.f52964h);
        stringBuffer.append("\r\nEncryptCellinfoLength:");
        stringBuffer.append(this.f52965i);
        stringBuffer.append("\r\nEncryptCellinfo_01:");
        stringBuffer.append(this.f52966j);
        stringBuffer.append("\r\nEncryptCellinfo_02:");
        stringBuffer.append(this.f52967k);
        stringBuffer.append("\r\nEncryptCellinfo_03:");
        stringBuffer.append(this.f52968l);
        stringBuffer.append("\r\nEncryptCellinfo_04:");
        stringBuffer.append(this.f52969m);
        stringBuffer.append("\r\nEncryptCellinfo_05:");
        stringBuffer.append(this.f52970n);
        return stringBuffer.toString();
    }
}
