package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class AtUserSelectionStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f52634d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f52635e;

    /* renamed from: f, reason: collision with root package name */
    public long f52636f;

    /* renamed from: g, reason: collision with root package name */
    public long f52637g;

    /* renamed from: h, reason: collision with root package name */
    public long f52638h;

    /* renamed from: i, reason: collision with root package name */
    public long f52639i;

    /* renamed from: j, reason: collision with root package name */
    public long f52640j;

    /* renamed from: k, reason: collision with root package name */
    public long f52641k;

    /* renamed from: l, reason: collision with root package name */
    public long f52642l;

    /* renamed from: m, reason: collision with root package name */
    public long f52643m;

    @Override // ql3.a
    public int g() {
        return 22597;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52634d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52635e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52636f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52637g);
        stringBuffer.append(",");
        stringBuffer.append(this.f52638h);
        stringBuffer.append(",");
        stringBuffer.append(this.f52639i);
        stringBuffer.append(",");
        stringBuffer.append(this.f52640j);
        stringBuffer.append(",");
        stringBuffer.append(this.f52641k);
        stringBuffer.append(",");
        stringBuffer.append(this.f52642l);
        stringBuffer.append(",");
        stringBuffer.append(this.f52643m);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ChatName:");
        stringBuffer.append(this.f52634d);
        stringBuffer.append("\r\nRole:");
        stringBuffer.append(this.f52635e);
        stringBuffer.append("\r\nMemberCount:");
        stringBuffer.append(this.f52636f);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f52637g);
        stringBuffer.append("\r\nabcClickCount:");
        stringBuffer.append(this.f52638h);
        stringBuffer.append("\r\nhasSearch:");
        stringBuffer.append(this.f52639i);
        stringBuffer.append("\r\nIsInRefMode:");
        stringBuffer.append(this.f52640j);
        stringBuffer.append("\r\nMultiSelectedUV:");
        stringBuffer.append(this.f52641k);
        stringBuffer.append("\r\nMultiSelectedContainsRefUser:");
        stringBuffer.append(this.f52642l);
        stringBuffer.append("\r\nShowSource:");
        stringBuffer.append(this.f52643m);
        return stringBuffer.toString();
    }
}
