package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes13.dex */
public final class MMPhotoEditReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f55984d;

    /* renamed from: e, reason: collision with root package name */
    public int f55985e;

    /* renamed from: f, reason: collision with root package name */
    public int f55986f;

    /* renamed from: g, reason: collision with root package name */
    public int f55987g;

    /* renamed from: h, reason: collision with root package name */
    public int f55988h;

    /* renamed from: j, reason: collision with root package name */
    public int f55990j;

    /* renamed from: i, reason: collision with root package name */
    public String f55989i = "";

    /* renamed from: k, reason: collision with root package name */
    public String f55991k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f55992l = "";

    @Override // ql3.a
    public int g() {
        return 35176;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55984d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55985e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55986f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55987g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55988h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55989i);
        stringBuffer.append(",");
        stringBuffer.append(this.f55990j);
        stringBuffer.append(",");
        stringBuffer.append(this.f55991k);
        stringBuffer.append(",");
        stringBuffer.append(this.f55992l);
        stringBuffer.append(",0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("inSampleSize:");
        stringBuffer.append(this.f55984d);
        stringBuffer.append("\r\noriginWidth:");
        stringBuffer.append(this.f55985e);
        stringBuffer.append("\r\noriginHeight:");
        stringBuffer.append(this.f55986f);
        stringBuffer.append("\r\ndecodeWidth:");
        stringBuffer.append(this.f55987g);
        stringBuffer.append("\r\ndecodeHeight:");
        stringBuffer.append(this.f55988h);
        stringBuffer.append("\r\nmemoryRatio:");
        stringBuffer.append(this.f55989i);
        stringBuffer.append("\r\navailMemory:");
        stringBuffer.append(this.f55990j);
        stringBuffer.append("\r\ntotalMemory:");
        stringBuffer.append(this.f55991k);
        stringBuffer.append("\r\nextInfo:");
        stringBuffer.append(this.f55992l);
        stringBuffer.append("\r\nextCode:0");
        return stringBuffer.toString();
    }
}
