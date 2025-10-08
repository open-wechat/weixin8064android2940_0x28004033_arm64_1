package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class UserProfileItemClickLogStruct extends a {

    /* renamed from: j, reason: collision with root package name */
    public long f58615j;

    /* renamed from: k, reason: collision with root package name */
    public long f58616k;

    /* renamed from: l, reason: collision with root package name */
    public long f58617l;

    /* renamed from: m, reason: collision with root package name */
    public long f58618m;

    /* renamed from: n, reason: collision with root package name */
    public long f58619n;

    /* renamed from: d, reason: collision with root package name */
    public long f58609d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f58610e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f58611f = 0;

    /* renamed from: g, reason: collision with root package name */
    public String f58612g = "";

    /* renamed from: h, reason: collision with root package name */
    public final int f58613h = -1;

    /* renamed from: i, reason: collision with root package name */
    public String f58614i = "";

    /* renamed from: o, reason: collision with root package name */
    public String f58620o = "";

    @Override // ql3.a
    public int g() {
        return 16055;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58609d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58610e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58611f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58612g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58613h);
        stringBuffer.append(",");
        stringBuffer.append(this.f58614i);
        stringBuffer.append(",");
        stringBuffer.append(this.f58615j);
        stringBuffer.append(",");
        stringBuffer.append(this.f58616k);
        stringBuffer.append(",");
        stringBuffer.append(this.f58617l);
        stringBuffer.append(",");
        stringBuffer.append(this.f58618m);
        stringBuffer.append(",");
        stringBuffer.append(this.f58619n);
        stringBuffer.append(",");
        stringBuffer.append(this.f58620o);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Source:");
        stringBuffer.append(this.f58609d);
        stringBuffer.append("\r\nClickedType:");
        stringBuffer.append(this.f58610e);
        stringBuffer.append("\r\nOpResult:");
        stringBuffer.append(this.f58611f);
        stringBuffer.append("\r\nusername:");
        stringBuffer.append(this.f58612g);
        stringBuffer.append("\r\nSessionID:");
        stringBuffer.append(this.f58613h);
        stringBuffer.append("\r\nTextStatusID:");
        stringBuffer.append(this.f58614i);
        stringBuffer.append("\r\nSubSource:");
        stringBuffer.append(this.f58615j);
        stringBuffer.append("\r\nHasSns:");
        stringBuffer.append(this.f58616k);
        stringBuffer.append("\r\nHasFinder:");
        stringBuffer.append(this.f58617l);
        stringBuffer.append("\r\nHasSignature:");
        stringBuffer.append(this.f58618m);
        stringBuffer.append("\r\nToUserGender:");
        stringBuffer.append(this.f58619n);
        stringBuffer.append("\r\nExtraSourceInfo:");
        stringBuffer.append(this.f58620o);
        return stringBuffer.toString();
    }
}
