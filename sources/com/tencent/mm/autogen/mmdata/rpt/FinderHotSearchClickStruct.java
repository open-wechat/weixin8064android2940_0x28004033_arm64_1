package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class FinderHotSearchClickStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public int f54104f;

    /* renamed from: h, reason: collision with root package name */
    public int f54106h;

    /* renamed from: i, reason: collision with root package name */
    public int f54107i;

    /* renamed from: j, reason: collision with root package name */
    public int f54108j;

    /* renamed from: k, reason: collision with root package name */
    public int f54109k;

    /* renamed from: d, reason: collision with root package name */
    public String f54102d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f54103e = "";

    /* renamed from: g, reason: collision with root package name */
    public String f54105g = "";

    /* renamed from: l, reason: collision with root package name */
    public String f54110l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f54111m = "";

    /* renamed from: n, reason: collision with root package name */
    public String f54112n = "";

    @Override // ql3.a
    public int g() {
        return 22080;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54102d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54103e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54104f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54105g);
        stringBuffer.append(",");
        stringBuffer.append(this.f54106h);
        stringBuffer.append(",");
        stringBuffer.append(this.f54107i);
        stringBuffer.append(",");
        stringBuffer.append(this.f54108j);
        stringBuffer.append(",");
        stringBuffer.append(this.f54109k);
        stringBuffer.append(",");
        stringBuffer.append(this.f54110l);
        stringBuffer.append(",");
        stringBuffer.append(this.f54111m);
        stringBuffer.append(",");
        stringBuffer.append(this.f54112n);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("sessionid:");
        stringBuffer.append(this.f54102d);
        stringBuffer.append("\r\nclickTabContextid:");
        stringBuffer.append(this.f54103e);
        stringBuffer.append("\r\ncommentScene:");
        stringBuffer.append(this.f54104f);
        stringBuffer.append("\r\nItemId:");
        stringBuffer.append(this.f54105g);
        stringBuffer.append("\r\nPosition:");
        stringBuffer.append(this.f54106h);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f54107i);
        stringBuffer.append("\r\nmyAccountType:");
        stringBuffer.append(this.f54108j);
        stringBuffer.append("\r\nactionType:");
        stringBuffer.append(this.f54109k);
        stringBuffer.append("\r\nreasonId:");
        stringBuffer.append(this.f54110l);
        stringBuffer.append("\r\nhotWordId:");
        stringBuffer.append(this.f54111m);
        stringBuffer.append("\r\nrequestId:");
        stringBuffer.append(this.f54112n);
        return stringBuffer.toString();
    }
}
